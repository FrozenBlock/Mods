plugins {
    id("net.frozenblock.triangle.neoforge")
}

fun modEnabled(key: String): Boolean = (findProperty("mod.$key") as String?)?.toBoolean() ?: true

dependencies {
    if (modEnabled("frozenlib")) runtimeOnly("net.frozenblock:frozenlib-neoforge:+")
    if (modEnabled("chaoshypercubed")) runtimeOnly("net.frozenblock:chaoshypercubed-neoforge:+")
    if (modEnabled("configurable-everything")) runtimeOnly("net.frozenblock:configurable-everything-neoforge:+")
    if (modEnabled("freezeframe")) runtimeOnly("net.frozenblock:freezeframe-neoforge:+")
    if (modEnabled("glowtone")) runtimeOnly("net.frozenblock:glowtone-neoforge:+")
    if (modEnabled("lunaslimes")) runtimeOnly("net.lunade:lunaslimes-neoforge:+")
    if (modEnabled("netheriernether")) runtimeOnly("net.frozenblock:netheriernether-neoforge:+")
    if (modEnabled("particletweaks")) runtimeOnly("net.lunade:particletweaks-neoforge:+")
    if (modEnabled("pushierpistons")) runtimeOnly("net.frozenblock:pushierpistons-neoforge:+")
    if (modEnabled("simplecopperpipesmc")) runtimeOnly("net.lunade:simplecopperpipesmc-neoforge:+")
    if (modEnabled("the-copperier-age")) runtimeOnly("net.frozenblock:the-copperier-age-neoforge:+")
    if (modEnabled("trailiertales")) runtimeOnly("net.frozenblock:trailiertales-neoforge:+")
    if (modEnabled("wilderwild")) runtimeOnly("net.frozenblock:wilderwild-neoforge:+")
}

val collectMods: Configuration by configurations.creating {
    isCanBeConsumed = false
    isCanBeResolved = true
    isTransitive = false
}

dependencies {
    if (modEnabled("frozenlib")) add("collectMods", "net.frozenblock:frozenlib-neoforge:+")
    if (modEnabled("chaoshypercubed")) add("collectMods", "net.frozenblock:chaoshypercubed-neoforge:+")
    if (modEnabled("configurable-everything")) add("collectMods", "net.frozenblock:configurable-everything-neoforge:+")
    if (modEnabled("freezeframe")) add("collectMods", "net.frozenblock:freezeframe-neoforge:+")
    if (modEnabled("glowtone")) add("collectMods", "net.frozenblock:glowtone-neoforge:+")
    if (modEnabled("lunaslimes")) add("collectMods", "net.lunade:lunaslimes-neoforge:+")
    if (modEnabled("netheriernether")) add("collectMods", "net.frozenblock:netheriernether-neoforge:+")
    if (modEnabled("particletweaks")) add("collectMods", "net.lunade:particletweaks-neoforge:+")
    if (modEnabled("pushierpistons")) add("collectMods", "net.frozenblock:pushierpistons-neoforge:+")
    if (modEnabled("simplecopperpipesmc")) add("collectMods", "net.lunade:simplecopperpipesmc-neoforge:+")
    if (modEnabled("the-copperier-age")) add("collectMods", "net.frozenblock:the-copperier-age-neoforge:+")
    if (modEnabled("trailiertales")) add("collectMods", "net.frozenblock:trailiertales-neoforge:+")
    if (modEnabled("wilderwild")) add("collectMods", "net.frozenblock:wilderwild-neoforge:+")
}

tasks.register<Copy>("collectModJars") {
    group = "mods"
    description = "Builds every enabled NeoForge mod and copies the resulting jars into build/modJars"
    from(collectMods)
    into(rootProject.layout.buildDirectory.dir("modJars/neoforge"))
}
