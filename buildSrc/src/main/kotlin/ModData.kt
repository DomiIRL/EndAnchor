import org.gradle.language.jvm.tasks.ProcessResources

// The resources are written for the newest Minecraft; this rewrites them for what an older node reads.
// `before` compares the node's Minecraft version, e.g. before("1.21").
fun ProcessResources.modData(before: (String) -> Boolean) {
    // A data file whose format changed has twins `<name>.pre<version>.json` (1_20 for 1.20) next to it. A node
    // ships, under the plain name, the twin of the lowest version it is older than, else the file itself.
    // Twins: loot conditions became `type` objects with all_of in 26.3; before 1.20 an advancement trigger takes
    // location and item predicates instead of loot conditions.
    // Registered first: `file` is unavailable once a filter below has touched the file.
    eachFile {
        if (!path.startsWith("data/")) return@eachFile
        val twin = Regex("""(.+)\.pre([\d_]+)\.json""").matchEntire(name)
        val stem = twin?.groupValues?.get(1) ?: name.removeSuffix(".json")
        val twins = file.parentFile.list().orEmpty()
            .mapNotNull { Regex("""${Regex.escape(stem)}\.pre([\d_]+)\.json""").matchEntire(it)?.groupValues?.get(1) }
        if (twins.isEmpty()) return@eachFile
        val chosen = twins.map { it.replace('_', '.') }
            .sortedWith(::compareVersions)
            .firstOrNull { before(it) }
        val mine = twin?.groupValues?.get(2)?.replace('_', '.')
        if (mine == chosen) name = "$stem.json" else exclude()
    }
    // Item model definitions only exist from 1.21.4; older nodes use models/item
    if (before("1.21.4")) {
        exclude("assets/*/items/**")
    }
    if (before("1.21.2")) {
        // Ingredients are plain ids from 1.21.2, objects before
        filesMatching("data/*/recipe/*.json") {
            filter { line -> line.replace(Regex("""^(\s*"\w": )"([^"]+)""""), """$1{"item": "$2"}""") }
        }
    }
    if (before("1.20.5")) {
        // Item stacks in recipe results and advancement icons name their item "id" from 1.20.5
        filesMatching(listOf("data/*/recipe/*.json", "data/*/advancement/**/*.json")) {
            filter { line -> line.replace("\"id\": ", "\"item\": ") }
        }
    }
    // Forge and NeoForge take a block's render layer from its model from 1.19; 26.1 picks it from the textures.
    // Fabric ignores the key and sets the layer in EndAnchorFabricClient.
    if (!before("1.19") && before("26.1")) {
        filesMatching("assets/just_end_anchor/models/block/end_anchor_*.json") {
            filter { line -> if (line.trimStart().startsWith("\"parent\"")) "  \"render_type\": \"minecraft:cutout\",\n$line" else line }
        }
    }
    if (before("1.21")) {
        // 1.21 renamed the plural datapack folders
        eachFile {
            path = path.replace("/tags/block/", "/tags/blocks/").replace("/recipe/", "/recipes/")
                .replace("/advancement/", "/advancements/").replace("/loot_table/", "/loot_tables/")
        }
        includeEmptyDirs = false
    }
}

private fun compareVersions(a: String, b: String): Int {
    val x = a.split('.').map(String::toInt)
    val y = b.split('.').map(String::toInt)
    for (i in 0 until maxOf(x.size, y.size)) {
        val c = x.getOrElse(i) { 0 }.compareTo(y.getOrElse(i) { 0 })
        if (c != 0) return c
    }
    return 0
}
