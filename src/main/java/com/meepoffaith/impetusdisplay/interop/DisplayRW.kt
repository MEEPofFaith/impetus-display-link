package com.meepoffaith.impetusdisplay.interop

import at.petrak.hexcasting.api.addldata.ADIotaHolder
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.IotaType
import at.petrak.hexcasting.api.casting.iota.ListIota
import at.petrak.hexcasting.api.casting.iota.NullIota
import com.meepoffaith.impetusdisplay.ImpetusDisplay
import com.simibubi.create.Create
import com.simibubi.create.content.trains.display.FlapDisplayBlockEntity
import gay.`object`.ioticblocks.api.IotaHolderProvider
import gay.`object`.ioticblocks.api.IoticBlocksAPI
import net.minecraft.nbt.CompoundTag
import net.minecraft.network.chat.Component
import net.minecraft.server.level.ServerLevel
import ram.talia.moreiotas.api.casting.iota.StringIota

object DisplayRW {
    fun register(){
        ImpetusDisplay.LOGGER.info("Making the Displays Iotic...")

        // https://github.com/jackdavidson1/IoticBlocks/blob/main/common/src/main/kotlin/gay/object/ioticblocks/IoticBlocks.kt#L62
        registerCreateHolderProvider("display_board") { level, pos ->
            val tile = (level.getBlockEntity(pos) as? FlapDisplayBlockEntity)
                ?: return@registerCreateHolderProvider null

            object : ADIotaHolder {
                override fun readIotaTag(): CompoundTag? {
                    if(!Mods.MOREIOTAS.isLoaded)
                        return null

                    val lines = tile.lines.map { line ->
                        val text = line.sections[0].text
                        if(text != null) StringIota.make(text.string) else NullIota()
                    }
                    return IotaType.serialize(ListIota(lines))
                }

                override fun readIota(world: ServerLevel?): Iota? {
                    if(!Mods.MOREIOTAS.isLoaded)
                        return null

                    val lines = tile.lines.map { line ->
                        val text = line.sections[0].text
                        if(text != null) StringIota.make(text.string) else NullIota()
                    }

                    return ListIota(lines)
                }

                override fun writeIota(iota: Iota?, simulate: Boolean): Boolean {
                    val list = (iota as? ListIota ?: return false).list

                    if(!simulate){
                        for ((i, iota) in list.withIndex()){
                            tile.applyTextManually(
                                i,
                                if(iota is NullIota) null else Component.Serializer.toJson(iota.display())
                            )
                        }
                    }

                    return true
                }

                override fun writeable(): Boolean = true
            }
        }
    }

    private fun registerCreateHolderProvider(name: String, provider: IotaHolderProvider) =
        IoticBlocksAPI.INSTANCE.registerIotaHolderProvider(Create.asResource(name), provider)
}
