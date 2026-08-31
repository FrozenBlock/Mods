#!/usr/bin/env bash
set -euo pipefail

target_dir="$(pwd)/.."

declare -A repos=(
	["candlelight"]="https://github.com/FrozenBlock/candlelight.git"
	["ChaosHypercubed"]="https://github.com/FrozenBlock/ChaosHypercubed.git"
	["Configurable-Everything"]="https://github.com/FrozenBlock/Configurable-Everything.git"
	["Fabric-Kotlin-Extensions"]="https://github.com/FrozenBlock/Fabric-Kotlin-Extensions.git"
	["FreezeFrame"]="https://github.com/FrozenBlock/FreezeFrame.git"
	["FrozenLib"]="https://github.com/FrozenBlock/FrozenLib.git"
	["Glowtone"]="https://github.com/FrozenBlock/Glowtone.git"
	["GradleHelper"]="https://github.com/FrozenBlock/GradleHelper.git"
	["LunaSlimes"]="https://github.com/AViewFromTheTop/LunaSlimes.git"
	["NetherierNether"]="https://github.com/FrozenBlock/NetherierNether.git"
	["ParticleTweaks"]="https://github.com/AViewFromTheTop/ParticleTweaks.git"
	["PushierPistons"]="https://github.com/FrozenBlock/PushierPistons.git"
	["SimpleCopperPipesMC"]="https://github.com/AViewFromTheTop/SimpleCopperPipesMC.git"
	["SpringierLife"]="https://github.com/FrozenBlock/SpringierLife.git"
	["The-Copperier-Age"]="https://github.com/FrozenBlock/The-Copperier-Age.git"
	["TrailierTales"]="https://github.com/FrozenBlock/TrailierTales.git"
	["WilderWild"]="https://github.com/FrozenBlock/WilderWild.git"
)

for name in "${!repos[@]}"; do
	dest="$target_dir/$name"
	if [ -d "$dest" ]; then
		echo "Skipping $name (already exists at $dest)"
		continue
	fi
	echo "Cloning $name..."
	git clone "${repos[$name]}" "$dest"
done
