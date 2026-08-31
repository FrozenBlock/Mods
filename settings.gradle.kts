import com.possible_triangle.gradle.settings.localRepository
import com.possible_triangle.gradle.settings.ResolutionStrategy

pluginManagement {
    repositories {
        mavenLocal()
        maven("https://maven.quiltmc.org/repository/release") {
            name = "Quilt"
        }
        maven("https://maven.fabricmc.net") {
            name = "Fabric"
        }
        maven("https://maven.neoforged.net/releases") {
            name = "NeoForged"
        }
        maven("https://jitpack.io") {
            name = "Jitpack"
        }
        maven("https://maven.frozenblock.net/snapshot") {
            name = "FrozenBlock Snapshot"
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    id("net.frozenblock.triangle.helper") version("+")
}

helper {
    versionStrategy = ResolutionStrategy.SNAPSHOT
}

rootProject.name = "Mods"

data class ModRepo(val name: String, val url: String)

val modRepos =
    listOf(
        ModRepo("candlelight", "https://github.com/FrozenBlock/candlelight.git"),
        ModRepo("ChaosHypercubed", "https://github.com/FrozenBlock/ChaosHypercubed.git"),
        ModRepo("Configurable-Everything", "https://github.com/FrozenBlock/Configurable-Everything.git"),
        ModRepo("Fabric-Kotlin-Extensions", "https://github.com/FrozenBlock/Fabric-Kotlin-Extensions.git"),
        ModRepo("FreezeFrame", "https://github.com/FrozenBlock/FreezeFrame.git"),
        ModRepo("FrozenLib", "https://github.com/FrozenBlock/FrozenLib.git"),
        ModRepo("Glowtone", "https://github.com/FrozenBlock/Glowtone.git"),
        ModRepo("GradleHelper", "https://github.com/FrozenBlock/GradleHelper.git"),
        ModRepo("LunaSlimes", "https://github.com/AViewFromTheTop/LunaSlimes.git"),
        ModRepo("NetherierNether", "https://github.com/FrozenBlock/NetherierNether.git"),
        ModRepo("ParticleTweaks", "https://github.com/AViewFromTheTop/ParticleTweaks.git"),
        ModRepo("PushierPistons", "https://github.com/FrozenBlock/PushierPistons.git"),
        ModRepo("SimpleCopperPipesMC", "https://github.com/AViewFromTheTop/SimpleCopperPipesMC.git"),
        ModRepo("SpringierLife", "https://github.com/FrozenBlock/SpringierLife.git"),
        ModRepo("The-Copperier-Age", "https://github.com/FrozenBlock/The-Copperier-Age.git"),
        ModRepo("TrailierTales", "https://github.com/FrozenBlock/TrailierTales.git"),
        ModRepo("WilderWild", "https://github.com/FrozenBlock/WilderWild.git"),
    )

fun cloneMissingMods() {
    for (repo in modRepos) {
        val dest = File("../${repo.name}")
        if (dest.exists()) continue

        println("Cloning ${repo.name} (missing at ${dest.path})...")
        val process =
            ProcessBuilder("git", "clone", repo.url, dest.path)
                .redirectOutput(ProcessBuilder.Redirect.INHERIT)
                .redirectError(ProcessBuilder.Redirect.INHERIT)
                .start()
        val exitCode = process.waitFor()
        if (exitCode != 0) {
            println("Warning: failed to clone ${repo.name} (git exited $exitCode)")
        }
    }
}

cloneMissingMods()

gradle.rootProject {
    tasks.register("cloneMods") {
        group = "mods"
        description = "Clones any of our mods that are missing as siblings of this directory"
        doLast { cloneMissingMods() }
    }
}

include("launcher-fabric")
project(":launcher-fabric").projectDir = file("launcher/fabric")
include("launcher-neoforge")
project(":launcher-neoforge").projectDir = file("launcher/neoforge")

localPluginRepository("GradleHelper")
localPluginRepository("candlelight")

fun modEnabled(key: String): Boolean = settings.providers.gradleProperty("mod.$key").getOrElse("true").toBoolean()

// mods that aren't fully multiloader yet
localBuild("Fabric-Kotlin-Extensions", enabled = modEnabled("fabric-kotlin-extensions"))
localBuild("SpringierLife", enabled = modEnabled("springierlife"))

localRepository("ChaosHypercubed", "net.frozenblock:chaoshypercubed", prefix = "ch", enabled = modEnabled("chaoshypercubed"))
localRepository("Configurable-Everything", "net.frozenblock:configurable-everything", prefix = "ce", enabled = modEnabled("configurable-everything"))
localRepository("FreezeFrame", "net.frozenblock:freezeframe", prefix = "ff", enabled = modEnabled("freezeframe"))
localRepository("FrozenLib", "net.frozenblock:frozenlib", prefix = "flib", enabled = modEnabled("frozenlib"))
localRepository("Glowtone", "net.frozenblock:glowtone", prefix = "gt", enabled = modEnabled("glowtone"))
localRepository("LunaSlimes", "net.lunade:lunaslimes", prefix = "ls", enabled = modEnabled("lunaslimes"))
localRepository("NetherierNether", "net.frozenblock:netheriernether", prefix = "nn", enabled = modEnabled("netheriernether"))
localRepository("ParticleTweaks", "net.lunade:particletweaks", prefix = "pt", enabled = modEnabled("particletweaks"))
localRepository("PushierPistons", "net.frozenblock:pushierpistons", prefix = "pp", enabled = modEnabled("pushierpistons"))
localRepository("SimpleCopperPipesMC", "net.lunade:simplecopperpipesmc", prefix = "scp", enabled = modEnabled("simplecopperpipesmc"))
localRepository("The-Copperier-Age", "net.frozenblock:the-copperier-age", prefix = "tca", enabled = modEnabled("the-copperier-age"))
localRepository("TrailierTales", "net.frozenblock:trailiertales", prefix = "tt", enabled = modEnabled("trailiertales"))
localRepository("WilderWild", "net.frozenblock:wilderwild", prefix = "ww", enabled = modEnabled("wilderwild"))

fun localPluginRepository(repo: String, enabled: Boolean = true) {
    if (!enabled) return
    println("Attempting to include local plugin build $repo")

    val github = System.getenv("GITHUB_ACTIONS") == "true"

    var path = "../$repo"
    var file = File(path)

    if (github) {
        path = repo
        file = File(path)
        println("Running on GitHub")
    }

    if (file.exists()) {
        pluginManagement {
            includeBuild(path)
        }
        println("Included local plugin build $repo")
    } else {
        println("Local plugin build $repo not found")
    }
}

fun localBuild(repo: String, enabled: Boolean = true) {
    if (!enabled) return
    val path = "../$repo"
    val file = File(path)
    if (file.exists()) {
        includeBuild(path)
        println("Included local build $repo")
    } else {
        println("Local build $repo not found")
    }
}
