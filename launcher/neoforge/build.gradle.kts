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
