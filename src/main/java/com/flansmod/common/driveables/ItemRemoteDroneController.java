/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.IChatComponent
 *  net.minecraft.world.World
 */
package com.flansmod.common.driveables;

import com.flansmod.common.FlansMod;
import com.flansmod.common.driveables.EntityPlane;
import com.flansmod.common.network.PacketRemoteDroneControl;
import com.flansmod.common.tools.ItemTool;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.World;

public final class ItemRemoteDroneController {
    public static final String UUID_MOST = "RemoteDroneUUIDMost";
    public static final String UUID_LEAST = "RemoteDroneUUIDLeast";
    public static final String ENTITY_ID = "RemoteDroneEntityId";
    public static final String ACTIVE = "RemoteDroneActive";

    private ItemRemoteDroneController() {
    }

    public static ItemStack useController(ItemStack stack, World world, EntityPlayer player) {
        if (!ItemRemoteDroneController.isLinked(stack)) {
            if (world.field_72995_K) {
                player.func_145747_a((IChatComponent)new ChatComponentText("Right-click a RemoteDrone helicopter first to link it."));
            }
            return stack;
        }
        if (world.field_72995_K) {
            if (ItemRemoteDroneController.getTag(stack).func_74767_n(ACTIVE)) {
                return stack;
            }
            ItemRemoteDroneController.getTag(stack).func_74757_a(ACTIVE, true);
            FlansMod.getPacketHandler().sendToServer(new PacketRemoteDroneControl(ItemRemoteDroneController.getLinkedEntityId(stack), ItemRemoteDroneController.getLinkedId(stack), true));
            player.func_145747_a((IChatComponent)new ChatComponentText("Remote drone view enabled"));
        }
        return stack;
    }

    public static boolean isController(ItemStack stack) {
        return stack != null && stack.func_77973_b() instanceof ItemTool && ((ItemTool)stack.func_77973_b()).type != null && ((ItemTool)stack.func_77973_b()).type.remoteDroneController;
    }

    public static void linkTo(ItemStack stack, EntityPlane plane) {
        NBTTagCompound tag = ItemRemoteDroneController.getTag(stack);
        UUID id = plane.getPersistentID();
        tag.func_74772_a(UUID_MOST, id.getMostSignificantBits());
        tag.func_74772_a(UUID_LEAST, id.getLeastSignificantBits());
        tag.func_74768_a(ENTITY_ID, plane.func_145782_y());
        tag.func_74757_a(ACTIVE, false);
    }

    public static boolean isLinked(ItemStack stack) {
        return stack != null && stack.field_77990_d != null && stack.field_77990_d.func_74764_b(ENTITY_ID);
    }

    public static int getLinkedEntityId(ItemStack stack) {
        return ItemRemoteDroneController.isLinked(stack) ? stack.field_77990_d.func_74762_e(ENTITY_ID) : -1;
    }

    public static UUID getLinkedId(ItemStack stack) {
        if (!ItemRemoteDroneController.isLinked(stack)) {
            return null;
        }
        return new UUID(stack.field_77990_d.func_74763_f(UUID_MOST), stack.field_77990_d.func_74763_f(UUID_LEAST));
    }

    public static boolean isLinkedTo(ItemStack stack, UUID id) {
        return id != null && id.equals(ItemRemoteDroneController.getLinkedId(stack));
    }

    public static boolean isLinkedTo(ItemStack stack, int entityId) {
        return ItemRemoteDroneController.isLinked(stack) && ItemRemoteDroneController.getLinkedEntityId(stack) == entityId;
    }

    private static NBTTagCompound getTag(ItemStack stack) {
        if (stack.field_77990_d == null) {
            stack.field_77990_d = new NBTTagCompound();
        }
        return stack.field_77990_d;
    }
}

