package com.meepoffaith.scroggling.interop

import at.petrak.hexcasting.api.addldata.ADIotaHolder
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.IotaType
import at.petrak.hexcasting.api.casting.iota.ListIota
import at.petrak.hexcasting.api.casting.iota.NullIota
import com.simibubi.create.Create
import com.simibubi.create.content.redstone.nixieTube.NixieTubeBlock
import com.simibubi.create.content.redstone.nixieTube.NixieTubeBlockEntity
import com.simibubi.create.content.trains.display.FlapDisplayBlockEntity
import gay.`object`.ioticblocks.api.IotaHolderProvider
import gay.`object`.ioticblocks.api.IoticBlocksAPI
import net.minecraft.nbt.CompoundTag
import net.minecraft.network.chat.Component
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.level.block.entity.BlockEntity
import ram.talia.moreiotas.api.casting.iota.StringIota


object ScrogglingIoticBlocksInterop {
    fun register(){
        // https://github.com/jackdavidson1/IoticBlocks/blob/main/common/src/main/kotlin/gay/object/ioticblocks/IoticBlocks.kt#L62
        registerCreateHolderProvider("nixie_tube") { level, pos ->
            val tile = (level.getBlockEntity(pos) as? NixieTubeBlockEntity)
                ?: return@registerCreateHolderProvider null

            object : ADIotaHolder {
                override fun readIotaTag(): CompoundTag? {
                    val text = getNixieTubeText(tile) ?: return null
                    return IotaType.serialize(text)
                }

                override fun readIota(world: ServerLevel?): Iota? {
                    return getNixieTubeText(tile)
                }

                override fun writeIota(iota: Iota?, simulate: Boolean): Boolean {
                    if(iota == null) return false

                    if(!simulate){
                        val text = Component.Serializer.toJson(
                            if(iota is NullIota) Component.literal("") else
                            if(Mods.MOREIOTAS.isLoaded && iota is StringIota) Component.literal(iota.string)
                            else iota.display()
                        )

                        NixieTubeBlock.walkNixies(level, pos, false) { currentPos, rawPosition ->
                            val blockEntity: BlockEntity? = level
                                .getBlockEntity(currentPos)
                            if (blockEntity is NixieTubeBlockEntity) blockEntity.displayCustomText(
                                text,
                                rawPosition
                            )
                        }
                    }

                    return true
                }

                override fun writeable(): Boolean = true
            }
        }

        registerCreateHolderProvider("display_board") { level, pos ->
            val tile = (level.getBlockEntity(pos) as? FlapDisplayBlockEntity)
                ?: return@registerCreateHolderProvider null
            val controller = tile.controller

            object : ADIotaHolder {
                override fun readIotaTag(): CompoundTag? {
                    val lines = getDisplayBoardText(controller) ?: return null
                    return IotaType.serialize(lines)
                }

                override fun readIota(world: ServerLevel?): Iota? {
                    return getDisplayBoardText(controller)
                }

                override fun writeIota(iota: Iota?, simulate: Boolean): Boolean {
                    val list = (iota as? ListIota ?: return false).list

                    if(!simulate){
                        for ((i, iota) in list.withIndex()){
                            val line = if(iota is NullIota) null else
                                Component.Serializer.toJson(
                                    if(Mods.MOREIOTAS.isLoaded && iota is StringIota) Component.literal(iota.string)
                                    else iota.display()
                                )

                            controller.applyTextManually(i, line)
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

    private fun getNixieTubeText(tube: NixieTubeBlockEntity): Iota? {
        if(!Mods.MOREIOTAS.isLoaded)
            return null

        return StringIota.make(tube.fullText.string)
    }

    private fun getDisplayBoardText(controller: FlapDisplayBlockEntity): ListIota? {
        if(!Mods.MOREIOTAS.isLoaded)
            return null

        val lines = controller.lines.map { line ->
            val text = line.sections[0].text
            if(text != null) StringIota.make(text.string) else StringIota.make("")
        }
        return ListIota(lines)
    }
}
