package net.minecraftweter.colorfulbricks.Blocks.Custom.DyeBlocks;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftweter.colorfulbricks.Item.ModItems;
import net.minecraftweter.colorfulbricks.ModLists;

public class RedDyeBlock extends Block {
    public RedDyeBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player,
                                 BlockHitResult hit) {
        world.playSound(player, pos, SoundEvents.ENTITY_WIND_CHARGE_THROW, SoundCategory.BLOCKS, 1f, 1.5f);
        return ActionResult.SUCCESS;
    }

    @Override
    public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) {
        if(entity instanceof ItemEntity item) {
            if(ModLists.BrickList.contains(item.getStack().getItem())) {
                item.setStack(new ItemStack(ModItems.RED_BRICK, item.getStack().getCount()));
            }
        }

        super.onSteppedOn(world, pos, state, entity);
    }
}
