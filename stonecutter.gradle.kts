plugins {
    id("dev.kikugie.stonecutter")
}

stonecutter active "26.3-fabric"

stonecutter parameters {
    val loader = current.project.substringAfterLast('-')

    properties {
        tags(current.version, loader)
    }

    constants {
        match(loader, "fabric", "neoforge", "forge")
    }

    // Classes Mojang only renamed or moved. The sources use the newest name; older nodes get theirs here
    // instead of an //? if at every use. Each spec covers import paths and mixin descriptors alike.
    replacements {
        regex(current.parsed < "1.21.11") {
            replace("\\bIdentifier\\b", "ResourceLocation", "\\bResourceLocation\\b", "Identifier")
        }
        // The static registries lived on Registry until 1.19.3
        regex(current.parsed < "1.19.3") {
            replace("\\bBuiltInRegistries\\.(BLOCK|ITEM|BLOCK_ENTITY_TYPE)\\b", "Registry.$1", "\\bRegistry\\.(BLOCK|ITEM|BLOCK_ENTITY_TYPE)\\b", "BuiltInRegistries.$1")
        }
        regex(current.parsed < "1.19.3") {
            replace("\\bRegistries\\.(BLOCK|ITEM|BLOCK_ENTITY_TYPE)\\b", "Registry.$1_REGISTRY", "\\bRegistry\\.(BLOCK|ITEM|BLOCK_ENTITY_TYPE)_REGISTRY\\b", "Registries.$1")
        }
    }
}
