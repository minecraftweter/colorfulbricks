package net.minecraftweter.colorfulbricks.Item.Custom.Dyer;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftweter.colorfulbricks.Blocks.ModBlocks;
import net.minecraftweter.colorfulbricks.Colors;
import net.minecraftweter.colorfulbricks.ModLists;

public class Dyer extends Item {

    private Colors color;

    public Dyer(Settings settings, Colors color) {
        super(settings);
        this.color = color;
    }




    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        Block clickedBlock = world.getBlockState(context.getBlockPos()).getBlock();


        if((ModLists.BricksList.contains(clickedBlock)) && clickedBlock != ModBlocks.RED_BRICKS)  {
            if(!world.isClient) {
                BlockPos blockPos = context.getBlockPos();
                BlockState oldState = world.getBlockState(blockPos);
                NbtCompound oldNbt = null;
                BlockEntity BEntity = world.getBlockEntity(blockPos);
                if(BEntity != null) {
                    oldNbt = BEntity.createNbtWithId(world.getRegistryManager());
                }

                world.setBlockState(context.getBlockPos(), ModBlocks.RED_BRICKS.getStateWithProperties(oldState));
                context.getStack().damage(1, ((ServerWorld) world), ((ServerPlayerEntity)context.getPlayer()),
                        item -> context.getPlayer().sendEquipmentBreakStatus(item, EquipmentSlot.MAINHAND));

                BlockEntity newBEntity = world.getBlockEntity(blockPos);
                if(newBEntity != null && oldNbt != null) {
                    newBEntity.readComponentlessNbt(oldNbt, world.getRegistryManager());
                    newBEntity.markDirty();
                }

                world.playSound(null, context.getBlockPos(), SoundEvents.ITEM_DYE_USE, SoundCategory.BLOCKS);
            }

        }
        if((ModLists.ShulkerBoxList.contains(clickedBlock)) && clickedBlock != Blocks.RED_SHULKER_BOX)  {
            if(!world.isClient) {
                BlockPos blockPos = context.getBlockPos();
                BlockState oldState = world.getBlockState(blockPos);
                NbtCompound oldNbt = null;
                BlockEntity BEntity = world.getBlockEntity(blockPos);
                if(BEntity != null) {
                    oldNbt = BEntity.createNbtWithId(world.getRegistryManager());
                }

                world.setBlockState(context.getBlockPos(), Blocks.RED_SHULKER_BOX.getStateWithProperties(oldState));
                context.getStack().damage(1, ((ServerWorld) world), ((ServerPlayerEntity)context.getPlayer()),
                        item -> context.getPlayer().sendEquipmentBreakStatus(item, EquipmentSlot.MAINHAND));

                BlockEntity newBEntity = world.getBlockEntity(blockPos);
                if(newBEntity != null && oldNbt != null) {
                    newBEntity.readComponentlessNbt(oldNbt, world.getRegistryManager());
                    newBEntity.markDirty();
                }

                world.playSound(null, context.getBlockPos(), SoundEvents.ITEM_DYE_USE, SoundCategory.BLOCKS);
            }

        }
        if((ModLists.Woollist.contains(clickedBlock)) && clickedBlock != Blocks.RED_WOOL)  {
            if(!world.isClient) {
                BlockPos blockPos = context.getBlockPos();
                BlockState oldState = world.getBlockState(blockPos);
                NbtCompound oldNbt = null;
                BlockEntity BEntity = world.getBlockEntity(blockPos);
                if(BEntity != null) {
                    oldNbt = BEntity.createNbtWithId(world.getRegistryManager());
                }

                world.setBlockState(context.getBlockPos(), Blocks.RED_WOOL.getStateWithProperties(oldState));
                context.getStack().damage(1, ((ServerWorld) world), ((ServerPlayerEntity)context.getPlayer()),
                        item -> context.getPlayer().sendEquipmentBreakStatus(item, EquipmentSlot.MAINHAND));

                BlockEntity newBEntity = world.getBlockEntity(blockPos);
                if(newBEntity != null && oldNbt != null) {
                    newBEntity.readComponentlessNbt(oldNbt, world.getRegistryManager());
                    newBEntity.markDirty();
                }

                world.playSound(null, context.getBlockPos(), SoundEvents.ITEM_DYE_USE, SoundCategory.BLOCKS);
            }

        }
        if((ModLists.CarpetList.contains(clickedBlock)) && clickedBlock != Blocks.RED_CARPET)  {
            if(!world.isClient) {
                BlockPos blockPos = context.getBlockPos();
                BlockState oldState = world.getBlockState(blockPos);
                NbtCompound oldNbt = null;
                BlockEntity BEntity = world.getBlockEntity(blockPos);
                if(BEntity != null) {
                    oldNbt = BEntity.createNbtWithId(world.getRegistryManager());
                }

                world.setBlockState(context.getBlockPos(), Blocks.RED_CARPET.getStateWithProperties(oldState));
                context.getStack().damage(1, ((ServerWorld) world), ((ServerPlayerEntity)context.getPlayer()),
                        item -> context.getPlayer().sendEquipmentBreakStatus(item, EquipmentSlot.MAINHAND));

                BlockEntity newBEntity = world.getBlockEntity(blockPos);
                if(newBEntity != null && oldNbt != null) {
                    newBEntity.readComponentlessNbt(oldNbt, world.getRegistryManager());
                    newBEntity.markDirty();
                }

                world.playSound(null, context.getBlockPos(), SoundEvents.ITEM_DYE_USE, SoundCategory.BLOCKS);
            }

        }
        if((ModLists.TerracottaList.contains(clickedBlock)) && clickedBlock != Blocks.RED_TERRACOTTA)  {
            if(!world.isClient) {
                BlockPos blockPos = context.getBlockPos();
                BlockState oldState = world.getBlockState(blockPos);
                NbtCompound oldNbt = null;
                BlockEntity BEntity = world.getBlockEntity(blockPos);
                if(BEntity != null) {
                    oldNbt = BEntity.createNbtWithId(world.getRegistryManager());
                }

                world.setBlockState(context.getBlockPos(), Blocks.RED_TERRACOTTA.getStateWithProperties(oldState));
                context.getStack().damage(1, ((ServerWorld) world), ((ServerPlayerEntity)context.getPlayer()),
                        item -> context.getPlayer().sendEquipmentBreakStatus(item, EquipmentSlot.MAINHAND));

                BlockEntity newBEntity = world.getBlockEntity(blockPos);
                if(newBEntity != null && oldNbt != null) {
                    newBEntity.readComponentlessNbt(oldNbt, world.getRegistryManager());
                    newBEntity.markDirty();
                }

                world.playSound(null, context.getBlockPos(), SoundEvents.ITEM_DYE_USE, SoundCategory.BLOCKS);
            }

        }
        if((ModLists.ConcreteList.contains(clickedBlock)) && clickedBlock != Blocks.RED_CONCRETE)  {
            if(!world.isClient) {
                BlockPos blockPos = context.getBlockPos();
                BlockState oldState = world.getBlockState(blockPos);
                NbtCompound oldNbt = null;
                BlockEntity BEntity = world.getBlockEntity(blockPos);
                if(BEntity != null) {
                    oldNbt = BEntity.createNbtWithId(world.getRegistryManager());
                }

                world.setBlockState(context.getBlockPos(), Blocks.RED_CONCRETE.getStateWithProperties(oldState));
                context.getStack().damage(1, ((ServerWorld) world), ((ServerPlayerEntity)context.getPlayer()),
                        item -> context.getPlayer().sendEquipmentBreakStatus(item, EquipmentSlot.MAINHAND));

                BlockEntity newBEntity = world.getBlockEntity(blockPos);
                if(newBEntity != null && oldNbt != null) {
                    newBEntity.readComponentlessNbt(oldNbt, world.getRegistryManager());
                    newBEntity.markDirty();
                }

                world.playSound(null, context.getBlockPos(), SoundEvents.ITEM_DYE_USE, SoundCategory.BLOCKS);
            }

        }
        if((ModLists.ConcretePowderList.contains(clickedBlock)) && clickedBlock != Blocks.RED_CONCRETE_POWDER)  {
            if(!world.isClient) {
                BlockPos blockPos = context.getBlockPos();
                BlockState oldState = world.getBlockState(blockPos);
                NbtCompound oldNbt = null;
                BlockEntity BEntity = world.getBlockEntity(blockPos);
                if(BEntity != null) {
                    oldNbt = BEntity.createNbtWithId(world.getRegistryManager());
                }

                world.setBlockState(context.getBlockPos(), Blocks.RED_CONCRETE_POWDER.getStateWithProperties(oldState));
                context.getStack().damage(1, ((ServerWorld) world), ((ServerPlayerEntity)context.getPlayer()),
                        item -> context.getPlayer().sendEquipmentBreakStatus(item, EquipmentSlot.MAINHAND));

                BlockEntity newBEntity = world.getBlockEntity(blockPos);
                if(newBEntity != null && oldNbt != null) {
                    newBEntity.readComponentlessNbt(oldNbt, world.getRegistryManager());
                    newBEntity.markDirty();
                }

                world.playSound(null, context.getBlockPos(), SoundEvents.ITEM_DYE_USE, SoundCategory.BLOCKS);
            }

        }
        if((ModLists.GlazedTerracottaList.contains(clickedBlock)) && clickedBlock != Blocks.RED_GLAZED_TERRACOTTA)  {
            if(!world.isClient) {
                BlockPos blockPos = context.getBlockPos();
                BlockState oldState = world.getBlockState(blockPos);
                NbtCompound oldNbt = null;
                BlockEntity BEntity = world.getBlockEntity(blockPos);
                if(BEntity != null) {
                    oldNbt = BEntity.createNbtWithId(world.getRegistryManager());
                }

                world.setBlockState(context.getBlockPos(), Blocks.RED_GLAZED_TERRACOTTA.getStateWithProperties(oldState));
                context.getStack().damage(1, ((ServerWorld) world), ((ServerPlayerEntity)context.getPlayer()),
                        item -> context.getPlayer().sendEquipmentBreakStatus(item, EquipmentSlot.MAINHAND));

                BlockEntity newBEntity = world.getBlockEntity(blockPos);
                if(newBEntity != null && oldNbt != null) {
                    newBEntity.readComponentlessNbt(oldNbt, world.getRegistryManager());
                    newBEntity.markDirty();
                }

                world.playSound(null, context.getBlockPos(), SoundEvents.ITEM_DYE_USE, SoundCategory.BLOCKS);
            }

        }
        if((ModLists.GlassList.contains(clickedBlock)) && clickedBlock != Blocks.RED_STAINED_GLASS)  {
            if(!world.isClient) {
                BlockPos blockPos = context.getBlockPos();
                BlockState oldState = world.getBlockState(blockPos);
                NbtCompound oldNbt = null;
                BlockEntity BEntity = world.getBlockEntity(blockPos);
                if(BEntity != null) {
                    oldNbt = BEntity.createNbtWithId(world.getRegistryManager());
                }

                world.setBlockState(context.getBlockPos(), Blocks.RED_STAINED_GLASS.getStateWithProperties(oldState));
                context.getStack().damage(1, ((ServerWorld) world), ((ServerPlayerEntity)context.getPlayer()),
                        item -> context.getPlayer().sendEquipmentBreakStatus(item, EquipmentSlot.MAINHAND));

                BlockEntity newBEntity = world.getBlockEntity(blockPos);
                if(newBEntity != null && oldNbt != null) {
                    newBEntity.readComponentlessNbt(oldNbt, world.getRegistryManager());
                    newBEntity.markDirty();
                }

                world.playSound(null, context.getBlockPos(), SoundEvents.ITEM_DYE_USE, SoundCategory.BLOCKS);
            }

        }
        if((ModLists.GlassPaneList.contains(clickedBlock)) && clickedBlock != Blocks.RED_STAINED_GLASS_PANE)  {
            if(!world.isClient) {
                BlockPos blockPos = context.getBlockPos();
                BlockState oldState = world.getBlockState(blockPos);
                NbtCompound oldNbt = null;
                BlockEntity BEntity = world.getBlockEntity(blockPos);
                if(BEntity != null) {
                    oldNbt = BEntity.createNbtWithId(world.getRegistryManager());
                }

                world.setBlockState(context.getBlockPos(), Blocks.RED_STAINED_GLASS_PANE.getStateWithProperties(oldState));
                context.getStack().damage(1, ((ServerWorld) world), ((ServerPlayerEntity)context.getPlayer()),
                        item -> context.getPlayer().sendEquipmentBreakStatus(item, EquipmentSlot.MAINHAND));

                BlockEntity newBEntity = world.getBlockEntity(blockPos);
                if(newBEntity != null && oldNbt != null) {
                    newBEntity.readComponentlessNbt(oldNbt, world.getRegistryManager());
                    newBEntity.markDirty();
                }

                world.playSound(null, context.getBlockPos(), SoundEvents.ITEM_DYE_USE, SoundCategory.BLOCKS);
            }

        }
        if((ModLists.CandleList.contains(clickedBlock)) && clickedBlock != Blocks.RED_CANDLE)  {
            if(!world.isClient) {
                BlockPos blockPos = context.getBlockPos();
                BlockState oldState = world.getBlockState(blockPos);
                NbtCompound oldNbt = null;
                BlockEntity BEntity = world.getBlockEntity(blockPos);
                if(BEntity != null) {
                    oldNbt = BEntity.createNbtWithId(world.getRegistryManager());
                }

                world.setBlockState(context.getBlockPos(), Blocks.RED_CANDLE.getStateWithProperties(oldState));
                context.getStack().damage(1, ((ServerWorld) world), ((ServerPlayerEntity)context.getPlayer()),
                        item -> context.getPlayer().sendEquipmentBreakStatus(item, EquipmentSlot.MAINHAND));

                BlockEntity newBEntity = world.getBlockEntity(blockPos);
                if(newBEntity != null && oldNbt != null) {
                    newBEntity.readComponentlessNbt(oldNbt, world.getRegistryManager());
                    newBEntity.markDirty();
                }

                world.playSound(null, context.getBlockPos(), SoundEvents.ITEM_DYE_USE, SoundCategory.BLOCKS);
            }

        }
        if((ModLists.BannerList.contains(clickedBlock)) && clickedBlock != Blocks.RED_BANNER)  {
            if(!world.isClient) {
                BlockPos blockPos = context.getBlockPos();
                BlockState oldState = world.getBlockState(blockPos);
                NbtCompound oldNbt = null;
                BlockEntity BEntity = world.getBlockEntity(blockPos);
                if(BEntity != null) {
                    oldNbt = BEntity.createNbtWithId(world.getRegistryManager());
                }

                world.setBlockState(context.getBlockPos(), Blocks.RED_BANNER.getStateWithProperties(oldState));
                context.getStack().damage(1, ((ServerWorld) world), ((ServerPlayerEntity)context.getPlayer()),
                        item -> context.getPlayer().sendEquipmentBreakStatus(item, EquipmentSlot.MAINHAND));

                BlockEntity newBEntity = world.getBlockEntity(blockPos);
                if(newBEntity != null && oldNbt != null) {
                    newBEntity.readComponentlessNbt(oldNbt, world.getRegistryManager());
                    newBEntity.markDirty();
                }

                world.playSound(null, context.getBlockPos(), SoundEvents.ITEM_DYE_USE, SoundCategory.BLOCKS);
            }

        }
        if((ModLists.WallBannerList.contains(clickedBlock)) && clickedBlock != Blocks.RED_WALL_BANNER)  {
            if(!world.isClient) {
                BlockPos blockPos = context.getBlockPos();
                BlockState oldState = world.getBlockState(blockPos);
                NbtCompound oldNbt = null;
                BlockEntity BEntity = world.getBlockEntity(blockPos);
                if(BEntity != null) {
                    oldNbt = BEntity.createNbtWithId(world.getRegistryManager());
                }

                world.setBlockState(context.getBlockPos(), Blocks.RED_WALL_BANNER.getStateWithProperties(oldState));
                context.getStack().damage(1, ((ServerWorld) world), ((ServerPlayerEntity)context.getPlayer()),
                        item -> context.getPlayer().sendEquipmentBreakStatus(item, EquipmentSlot.MAINHAND));

                BlockEntity newBEntity = world.getBlockEntity(blockPos);
                if(newBEntity != null && oldNbt != null) {
                    newBEntity.readComponentlessNbt(oldNbt, world.getRegistryManager());
                    newBEntity.markDirty();
                }

                world.playSound(null, context.getBlockPos(), SoundEvents.ITEM_DYE_USE, SoundCategory.BLOCKS);
            }

        }

        return ActionResult.SUCCESS;
    }
}
