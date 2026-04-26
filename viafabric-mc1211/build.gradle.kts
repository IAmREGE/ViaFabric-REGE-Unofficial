dependencies {
    minecraft("com.mojang:minecraft:1.21.1")
    mappings(loom.layered {
        officialMojangMappings()
        parchment("org.parchmentmc.data:parchment-1.21.1:2024.11.17@zip")
    })

    modImplementation(fabricApi.module("fabric-api-base", "0.116.11+1.21.1"))
    modImplementation(fabricApi.module("fabric-resource-loader-v0", "0.116.11+1.21.1"))
    modImplementation(fabricApi.module("fabric-command-api-v2", "0.116.11+1.21.1"))
    modImplementation(fabricApi.module("fabric-lifecycle-events-v1", "0.116.11+1.21.1"))
    modImplementation(fabricApi.module("fabric-screen-api-v1", "0.116.11+1.21.1"))
    modImplementation(fabricApi.module("fabric-registry-sync-v0", "0.116.11+1.21.1"))
    modImplementation(fabricApi.module("fabric-key-binding-api-v1", "0.116.11+1.21.1"))
    modCompileOnly("com.terraformersmc:modmenu:11.0.4")
}

tasks.compileJava {
    options.release.set(21)
}
