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
