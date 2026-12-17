package com.example.examplemod;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "com.rieno.gadgetsandgizmos.lib.client.render.HologramProjectionRenderer", remap = false)
public class HologramColorMixin {
    @WrapOperation(
        method = "blockColor",
        at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/color/block/BlockColors;getColor(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/BlockAndTintGetter;Lnet/minecraft/core/BlockPos;I)I")
    )
    private int safeColor(BlockColors colors, BlockState state, BlockAndTintGetter level,
                          BlockPos pos, int tint, Operation<Integer> original) {
        try {
            return original.call(colors, state, level, pos, tint);
        } catch (NullPointerException e) {
            return -1; // no tint
        }
    }
}
