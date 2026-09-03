plugins {
    id("net.frozenblock.triangle.fabric")
}

fun modEnabled(key: String): Boolean = (findProperty("mod.$key") as String?)?.toBoolean() ?: true

dependencies {
    if (modEnabled("frozenlib")) modRuntimeOnly("net.frozenblock:frozenlib-fabric:+")
    if (modEnabled("chaoshypercubed")) modRuntimeOnly("net.frozenblock:chaoshypercubed-fabric:+")
    if (modEnabled("configurable-everything")) modRuntimeOnly("net.frozenblock:configurable-everything-fabric:+")
    if (modEnabled("freezeframe")) modRuntimeOnly("net.frozenblock:freezeframe-fabric:+")
    if (modEnabled("glowtone")) modRuntimeOnly("net.frozenblock:glowtone-fabric:+")
    if (modEnabled("lunaslimes")) modRuntimeOnly("net.lunade:lunaslimes-fabric:+")
    if (modEnabled("netheriernether")) modRuntimeOnly("net.frozenblock:netheriernether-fabric:+")
    if (modEnabled("particletweaks")) modRuntimeOnly("net.lunade:particletweaks-fabric:+")
    if (modEnabled("pushierpistons")) modRuntimeOnly("net.frozenblock:pushierpistons-fabric:+")
    if (modEnabled("simplecopperpipesmc")) modRuntimeOnly("net.lunade:simplecopperpipesmc-fabric:+")
    if (modEnabled("the-copperier-age")) modRuntimeOnly("net.frozenblock:the-copperier-age-fabric:+")
    if (modEnabled("trailiertales")) modRuntimeOnly("net.frozenblock:trailiertales-fabric:+")
    if (modEnabled("wilderwild")) modRuntimeOnly("net.frozenblock:wilderwild-fabric:+")
    if (modEnabled("fabric-kotlin-extensions")) modRuntimeOnly("net.frozenblock:kotlinlibraryextensions:+")
}

val collectMods: Configuration by configurations.creating {
    isCanBeConsumed = false
    isCanBeResolved = true
    isTransitive = false
}

dependencies {
    if (modEnabled("frozenlib")) add("collectMods", "net.frozenblock:frozenlib-fabric:+")
    if (modEnabled("chaoshypercubed")) add("collectMods", "net.frozenblock:chaoshypercubed-fabric:+")
    if (modEnabled("configurable-everything")) add("collectMods", "net.frozenblock:configurable-everything-fabric:+")
    if (modEnabled("freezeframe")) add("collectMods", "net.frozenblock:freezeframe-fabric:+")
    if (modEnabled("glowtone")) add("collectMods", "net.frozenblock:glowtone-fabric:+")
    if (modEnabled("lunaslimes")) add("collectMods", "net.lunade:lunaslimes-fabric:+")
    if (modEnabled("netheriernether")) add("collectMods", "net.frozenblock:netheriernether-fabric:+")
    if (modEnabled("particletweaks")) add("collectMods", "net.lunade:particletweaks-fabric:+")
    if (modEnabled("pushierpistons")) add("collectMods", "net.frozenblock:pushierpistons-fabric:+")
    if (modEnabled("simplecopperpipesmc")) add("collectMods", "net.lunade:simplecopperpipesmc-fabric:+")
    if (modEnabled("the-copperier-age")) add("collectMods", "net.frozenblock:the-copperier-age-fabric:+")
    if (modEnabled("trailiertales")) add("collectMods", "net.frozenblock:trailiertales-fabric:+")
    if (modEnabled("wilderwild")) add("collectMods", "net.frozenblock:wilderwild-fabric:+")
    if (modEnabled("fabric-kotlin-extensions")) add("collectMods", "net.frozenblock:kotlinlibraryextensions:+")
}

tasks.register<Copy>("collectModJars") {
    group = "mods"
    description = "Builds every enabled Fabric mod and copies the resulting jars into build/modJars"
    from(collectMods)
    into(rootProject.layout.buildDirectory.dir("modJars/fabric"))
}
