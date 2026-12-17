/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.TooltipFlag
 *  net.minecraft.world.item.context.BlockPlaceContext
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.HorizontalDirectionalBlock
 *  net.minecraft.world.level.block.Mirror
 *  net.minecraft.world.level.block.Rotation
 *  net.minecraft.world.level.block.SoundType
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.StateDefinition$Builder
 *  net.minecraft.world.level.block.state.properties.DirectionProperty
 *  net.minecraft.world.level.block.state.properties.NoteBlockInstrument
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.level.storage.loot.LootParams$Builder
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  net.minecraft.world.phys.shapes.Shapes
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package net.mcreator.primepunch.block;

import java.util.Collections;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CratesBlock
extends Block {
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.f_54117_;

    public CratesBlock() {
        super(BlockBehaviour.Properties.m_284310_().m_278183_().m_280658_(NoteBlockInstrument.BASS).m_60918_(SoundType.f_56736_).m_60913_(1.0f, 10.0f).m_60955_().m_60924_((bs, br, bp) -> false));
        this.m_49959_((BlockState)((BlockState)this.f_49792_.m_61090_()).m_61124_((Property)FACING, (Comparable)Direction.NORTH));
    }

    public void m_5871_(ItemStack itemstack, BlockGetter world, List<Component> list, TooltipFlag flag) {
        super.m_5871_(itemstack, world, list, flag);
    }

    public boolean m_7420_(BlockState state, BlockGetter reader, BlockPos pos) {
        return true;
    }

    public int m_7753_(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 0;
    }

    public VoxelShape m_5909_(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return Shapes.m_83040_();
    }

    public VoxelShape m_5940_(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return switch ((Direction)state.m_61143_((Property)FACING)) {
            default -> Shapes.m_83124_((VoxelShape)CratesBlock.m_49796_((double)-6.0, (double)0.0, (double)-7.0, (double)8.0, (double)14.0, (double)7.0), (VoxelShape[])new VoxelShape[]{CratesBlock.m_49796_((double)0.0, (double)14.0, (double)1.0, (double)14.0, (double)28.0, (double)15.0), CratesBlock.m_49796_((double)10.0, (double)0.0, (double)1.0, (double)24.0, (double)14.0, (double)15.0), CratesBlock.m_49796_((double)-4.0, (double)0.0, (double)8.0, (double)10.0, (double)14.0, (double)22.0)});
            case Direction.NORTH -> Shapes.m_83124_((VoxelShape)CratesBlock.m_49796_((double)8.0, (double)0.0, (double)9.0, (double)22.0, (double)14.0, (double)23.0), (VoxelShape[])new VoxelShape[]{CratesBlock.m_49796_((double)2.0, (double)14.0, (double)1.0, (double)16.0, (double)28.0, (double)15.0), CratesBlock.m_49796_((double)-8.0, (double)0.0, (double)1.0, (double)6.0, (double)14.0, (double)15.0), CratesBlock.m_49796_((double)6.0, (double)0.0, (double)-6.0, (double)20.0, (double)14.0, (double)8.0)});
            case Direction.EAST -> Shapes.m_83124_((VoxelShape)CratesBlock.m_49796_((double)-7.0, (double)0.0, (double)8.0, (double)7.0, (double)14.0, (double)22.0), (VoxelShape[])new VoxelShape[]{CratesBlock.m_49796_((double)1.0, (double)14.0, (double)2.0, (double)15.0, (double)28.0, (double)16.0), CratesBlock.m_49796_((double)1.0, (double)0.0, (double)-8.0, (double)15.0, (double)14.0, (double)6.0), CratesBlock.m_49796_((double)8.0, (double)0.0, (double)6.0, (double)22.0, (double)14.0, (double)20.0)});
            case Direction.WEST -> Shapes.m_83124_((VoxelShape)CratesBlock.m_49796_((double)9.0, (double)0.0, (double)-6.0, (double)23.0, (double)14.0, (double)8.0), (VoxelShape[])new VoxelShape[]{CratesBlock.m_49796_((double)1.0, (double)14.0, (double)0.0, (double)15.0, (double)28.0, (double)14.0), CratesBlock.m_49796_((double)1.0, (double)0.0, (double)10.0, (double)15.0, (double)14.0, (double)24.0), CratesBlock.m_49796_((double)-6.0, (double)0.0, (double)-4.0, (double)8.0, (double)14.0, (double)10.0)});
        };
    }

    protected void m_7926_(StateDefinition.Builder<Block, BlockState> builder) {
        builder.m_61104_(new Property[]{FACING});
    }

    public BlockState m_5573_(BlockPlaceContext context) {
        return (BlockState)this.m_49966_().m_61124_((Property)FACING, (Comparable)context.m_8125_().m_122424_());
    }

    public BlockState m_6843_(BlockState state, Rotation rot) {
        return (BlockState)state.m_61124_((Property)FACING, (Comparable)rot.m_55954_((Direction)state.m_61143_((Property)FACING)));
    }

    public BlockState m_6943_(BlockState state, Mirror mirrorIn) {
        return state.m_60717_(mirrorIn.m_54846_((Direction)state.m_61143_((Property)FACING)));
    }

    public List<ItemStack> m_49635_(BlockState state, LootParams.Builder builder) {
        List dropsOriginal = super.m_49635_(state, builder);
        if (!dropsOriginal.isEmpty()) {
            return dropsOriginal;
        }
        return Collections.singletonList(new ItemStack((ItemLike)this, 1));
    }
}

