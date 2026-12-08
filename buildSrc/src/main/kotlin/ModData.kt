import org.gradle.language.jvm.tasks.ProcessResources

// The resources are written for the newest Minecraft; this rewrites them for what an older node reads.
// `before` compares the node's Minecraft version, e.g. before("1.21").
fun ProcessResources.modData(before: (String) -> Boolean) {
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
    // Trigger conditions are loot predicates from 1.20; before, the trigger takes a location and an item predicate,
    // so those nodes ship the .pre1_20.json twin under the advancement's name
    if (before("1.20")) {
        exclude("data/just_end_anchor/advancement/end/charge_end_anchor.json")
        filesMatching("data/*/advancement/**/*.pre1_20.json") { name = name.removeSuffix(".pre1_20.json") + ".json" }
    } else {
        exclude("data/*/advancement/**/*.pre1_20.json")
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
