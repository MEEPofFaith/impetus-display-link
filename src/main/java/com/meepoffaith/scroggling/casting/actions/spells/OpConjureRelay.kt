package com.meepoffaith.scroggling.casting.actions.spells

import at.petrak.hexcasting.api.casting.ParticleSpray
import at.petrak.hexcasting.api.casting.RenderedSpell
import at.petrak.hexcasting.api.casting.castables.SpellAction
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.getBlockPos
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.mishaps.MishapBadBlock
import at.petrak.hexcasting.api.misc.MediaConstants
import at.petrak.hexcasting.xplat.IXplatAbstractions
import com.meepoffaith.scroggling.blocks.BlockDisplayRelay
import com.meepoffaith.scroggling.blocks.BlockEntityDisplayRelay
import com.meepoffaith.scroggling.init.ScrogglingBlockEntityTypes
import com.meepoffaith.scroggling.init.ScrogglingBlocks
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.context.DirectionalPlaceContext
import net.minecraft.world.phys.Vec3

object OpConjureRelay : SpellAction {
    override val argc = 2
    override fun execute(args: List<Iota>, env: CastingEnvironment): SpellAction.Result {
        val pos = args.getBlockPos(0)
        env.assertPosInRangeForEditing(pos)
        val target = args.getBlockPos(1)
        env.assertPosInRange(target)

        val placeContext = DirectionalPlaceContext(env.world, pos, Direction.DOWN, ItemStack.EMPTY, Direction.UP)

        val worldState = env.world.getBlockState(pos)
        val existingRelay = worldState.block is BlockDisplayRelay
        if(!existingRelay && !worldState.canBeReplaced(placeContext))
            throw MishapBadBlock.of(pos, "replaceable")

        return SpellAction.Result(
            Spell(pos, target),
            if(existingRelay) MediaConstants.DUST_UNIT / 100 else MediaConstants.SHARD_UNIT,
            listOf(ParticleSpray.cloud(Vec3.atCenterOf(pos), 1.0))
        )
    }

    // Based on OpConjureBlock
    private data class Spell(val pos : BlockPos, val target : BlockPos) : RenderedSpell {
        override fun cast(env: CastingEnvironment) {
            if (!env.canEditBlockAt(pos))
                return

            val existingRelay = env.world.getBlockEntity(pos, ScrogglingBlockEntityTypes.DISPLAY_RELAY.get())
            if(existingRelay.isPresent){
                existingRelay.get().targetBlock = target
                return
            }

            val placeContext = DirectionalPlaceContext(env.world, pos, Direction.DOWN, ItemStack.EMPTY, Direction.UP)

            val worldState = env.world.getBlockState(pos)
            if (worldState.canBeReplaced(placeContext)) {
                val block = ScrogglingBlocks.DISPLAY_RELAY.get()

                if (!IXplatAbstractions.INSTANCE.isPlacingAllowed(env.world, pos, ItemStack(block), env.castingEntity as? ServerPlayer))
                    return

                val state = block.getStateForPlacement(placeContext)
                if (state != null) {
                    // 1 = block updated + 2 = send to clients
                    env.world.setBlock(pos, state, 3)

                    if (env.world.getBlockState(pos).block is BlockDisplayRelay) {
                        BlockDisplayRelay.setTargetBlock(env.world, pos, target)
                    }
                }
            }
        }
    }
}
