plugins {
    id("net.frozenblock.triangle.core") version("+")
}

subprojects {
    repositories {
        maven("https://maven.frozenblock.net/release") {
            name = "FrozenBlock"
        }
        maven("https://maven.frozenblock.net/snapshot") {
            name = "FrozenBlock Snapshot"
        }

        exclusiveContent {
            forRepository {
                maven("https://repo.spongepowered.org/repository/maven-public") {
                    name = "Sponge"
                }
            }
            filter { includeGroupAndSubgroups("org.spongepowered") }
        }
        maven("https://maven.minecraftforge.net/") {
            name = "Forge"
        }
        maven("https://thedarkcolour.github.io/KotlinForForge/") {
            name = "KotlinForForge"
            content {
                includeGroup("thedarkcolour")
            }
        }
        maven("https://registry.somethingcatchy.net/repository/maven-releases/") {
            name = "SomethingCatchy (MehVahdJukaar)"
        }

        maven("https://maven.quiltmc.org/repository/release") {
            name = "Quilt"
        }
        maven("https://maven.blamejared.com") {
            name = "BlameJared"
        }
        maven("https://maven.jamieswhiteshirt.com/libs-release") {
            name = "JamiesWhiteShirt"
            content {
                includeGroup("com.jamieswhiteshirt")
            }
        }
        maven("https://maven.shedaniel.me/") {
            name = "Shedaniel"
        }
        maven("https://maven.frozenblock.net/caffeinemc") {
            name = "CaffeineMC"
        }
        maven("https://maven.gegy.dev/releases/") {
            name = "Gegy"
        }
        maven("https://repo.nyon.dev/releases") {
            name = "Nyon"
        }
        maven("https://maven.terraformersmc.com") {
            name = "TerraformersMC"
            content {
                includeGroup("com.terraformersmc")
            }
        }

        exclusiveContent {
            forRepository {
                maven("https://api.modrinth.com/maven") {
                    name = "Modrinth"
                }
            }
            filter { includeGroup("maven.modrinth") }
        }
        maven("https://jitpack.io") {
            name = "Jitpack"
        }
        mavenCentral()
    }
}

tasks.register("collectModJars") {
    group = "mods"
    description = "Builds every enabled mod for Fabric and NeoForge and copies the resulting jars into build/modJars"
    dependsOn(":launcher-fabric:collectModJars", ":launcher-neoforge:collectModJars")
}