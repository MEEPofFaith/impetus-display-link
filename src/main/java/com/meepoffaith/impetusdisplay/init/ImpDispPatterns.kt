package com.meepoffaith.impetusdisplay.init

import at.petrak.hexcasting.api.casting.ActionRegistryEntry
import at.petrak.hexcasting.api.casting.castables.Action
import at.petrak.hexcasting.api.casting.castables.OperationAction
import at.petrak.hexcasting.api.casting.math.HexDir
import at.petrak.hexcasting.api.casting.math.HexPattern
import at.petrak.hexcasting.common.lib.hex.HexActions
import com.meepoffaith.impetusdisplay.ImpetusDisplay
import com.meepoffaith.impetusdisplay.casting.actions.spells.OpConjureRelay
import net.minecraft.core.Registry

object ImpDispPatterns {
    fun init(){
        register("conjure_relay", "qqadwewdwe", HexDir.NORTH_EAST, OpConjureRelay)
    }

    private fun register(name: String, signature: String, startDir: HexDir, action: Action){
        Registry.register(
            HexActions.REGISTRY, ImpetusDisplay.id(name),
            ActionRegistryEntry(HexPattern.fromAngles(signature, startDir), action)
        )
    }

    private fun register(name: String, signature: String, startDir: HexDir): HexPattern {
        val pattern = HexPattern.fromAngles(signature, startDir)
        Registry.register(HexActions.REGISTRY, ImpetusDisplay.id(name),
            ActionRegistryEntry(pattern, OperationAction(pattern))
        )
        return pattern
    }
}
