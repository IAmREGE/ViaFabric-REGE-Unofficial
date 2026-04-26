dependencies {
    minecraft("com.mojang:minecraft:1.20.4")
    mappings(loom.layered {
        officialMojangMappings()
        parchment("org.parchmentmc.data:parchment-1.20.4:2024.04.14@zip")
    })

    modImplementation(fabricApi.module("fabric-api-base", "0.97.3+1.20.4"))
    modImplementation(fabricApi.module("fabric-resource-loader-v0", "0.97.3+1.20.4"))
    modImplementation(fabricApi.module("fabric-command-api-v1", "0.97.3+1.20.4"))
    modImplementation(fabricApi.module("fabric-lifecycle-events-v1", "0.97.3+1.20.4"))
    modImplementation(fabricApi.module("fabric-screen-api-v1", "0.97.3+1.20.4"))
    modImplementation(fabricApi.module("fabric-registry-sync-v0", "0.97.3+1.20.4"))
    modImplementation(fabricApi.module("fabric-key-binding-api-v1", "0.97.3+1.20.4"))
    modImplementation("com.terraformersmc:modmenu:9.2.0")
}

tasks.compileJava {
    options.release.set(17)
}
