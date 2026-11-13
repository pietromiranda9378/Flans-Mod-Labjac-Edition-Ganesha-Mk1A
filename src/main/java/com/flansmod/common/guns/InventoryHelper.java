/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.world.World
 */
package com.flansmod.common.guns;

import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class InventoryHelper {
    public static boolean addItemStackToInventory(IInventory inventory, ItemStack stack, boolean creative) {
        return InventoryHelper.addItemStackToInventory(inventory, stack, creative, false, false);
    }

    public static boolean addItemStackToInventory(IInventory inventory, ItemStack stack, boolean creative, boolean combineAmmo, boolean putInUpperInventory) {
        if (stack == null) {
            return false;
        }
        if (stack.field_77994_a == 0) {
            return false;
        }
        try {
            int invSlot;
            if (combineAmmo) {
                int numberBulletsLeft = stack.func_77958_k() - stack.func_77960_j();
                for (int i = 0; i < inventory.func_70302_i_() - 4; ++i) {
                    ItemStack is = inventory.func_70301_a(i);
                    if (is == null || !is.func_77951_h() || is.func_77973_b() != stack.func_77973_b()) continue;
                    int itemDamageDiff = is.func_77960_j() - numberBulletsLeft;
                    if (itemDamageDiff >= 0) {
                        is.func_77964_b(itemDamageDiff);
                        return true;
                    }
                    is.func_77964_b(0);
                    for (int j = 0; j < inventory.func_70302_i_() - 4; ++j) {
                        ItemStack possibleStackToCombineWith = inventory.func_70301_a(j);
                        if (possibleStackToCombineWith == null || j == i || possibleStackToCombineWith.func_77951_h() || possibleStackToCombineWith.func_77973_b() != is.func_77973_b() || possibleStackToCombineWith.func_77976_d() - possibleStackToCombineWith.field_77994_a < is.field_77994_a) continue;
                        possibleStackToCombineWith.field_77994_a += is.field_77994_a;
                        inventory.func_70299_a(i, null);
                        break;
                    }
                    numberBulletsLeft = -itemDamageDiff;
                    stack.func_77964_b(stack.func_77958_k() - numberBulletsLeft);
                }
            }
            if (stack.func_77951_h()) {
                int invSlot2 = InventoryHelper.getFirstEmptyStack(inventory, putInUpperInventory);
                if (invSlot2 >= 0) {
                    ItemStack stackToAdd = ItemStack.func_77944_b((ItemStack)stack);
                    stackToAdd.field_77992_b = 5;
                    inventory.func_70299_a(invSlot2, stackToAdd);
                    stack.field_77994_a = 0;
                    return true;
                }
                if (creative) {
                    stack.field_77994_a = 0;
                    return true;
                }
                return false;
            }
            do {
                invSlot = stack.field_77994_a;
                stack.field_77994_a = InventoryHelper.storePartialItemStack(inventory, stack, putInUpperInventory);
            } while (stack.field_77994_a > 0 && stack.field_77994_a < invSlot);
            if (stack.field_77994_a == invSlot && creative) {
                stack.field_77994_a = 0;
                return true;
            }
            return stack.field_77994_a < invSlot;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return false;
        }
    }

    public static int storeItemStack(IInventory inventory, ItemStack stack) {
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            ItemStack oldStack = inventory.func_70301_a(i);
            if (oldStack == null || oldStack.func_77973_b() != stack.func_77973_b() || !oldStack.func_77985_e() || oldStack.field_77994_a >= oldStack.func_77976_d() || oldStack.field_77994_a >= inventory.func_70297_j_() || oldStack.func_77981_g() && oldStack.func_77960_j() != stack.func_77960_j() || !ItemStack.func_77970_a((ItemStack)oldStack, (ItemStack)stack)) continue;
            return i;
        }
        return -1;
    }

    public static int storePartialItemStack(IInventory inventory, ItemStack stack, boolean putInUpperInventory) {
        Item item = stack.func_77973_b();
        int j = stack.field_77994_a;
        if (stack.func_77976_d() == 1) {
            int k = InventoryHelper.getFirstEmptyStack(inventory, putInUpperInventory);
            if (k < 0) {
                return j;
            }
            if (inventory.func_70301_a(k) == null) {
                inventory.func_70299_a(k, ItemStack.func_77944_b((ItemStack)stack));
            }
            return 0;
        }
        int k = InventoryHelper.storeItemStack(inventory, stack);
        if (k < 0) {
            k = InventoryHelper.getFirstEmptyStack(inventory, putInUpperInventory);
        }
        if (k >= 0) {
            ItemStack oldStack = inventory.func_70301_a(k);
            if (oldStack == null) {
                oldStack = new ItemStack(item, 0, stack.func_77960_j());
                if (stack.func_77942_o()) {
                    oldStack.func_77982_d((NBTTagCompound)stack.func_77978_p().func_74737_b());
                }
                inventory.func_70299_a(k, oldStack);
            }
            int l = j;
            if (j > oldStack.func_77976_d() - oldStack.field_77994_a) {
                l = oldStack.func_77976_d() - oldStack.field_77994_a;
            }
            if (l > inventory.func_70297_j_() - oldStack.field_77994_a) {
                l = inventory.func_70297_j_() - oldStack.field_77994_a;
            }
            if (l != 0) {
                j -= l;
                oldStack.field_77994_a += l;
                oldStack.field_77992_b = 5;
            }
        }
        return j;
    }

    public static int getFirstEmptyStack(IInventory inventory, boolean putInUpperInventory) {
        int firstEmpty = -1;
        for (int i = 0; i < inventory.func_70302_i_() - 4; ++i) {
            if (inventory.func_70301_a(i) != null) continue;
            if (putInUpperInventory && i < 9) {
                if (firstEmpty != -1) continue;
                firstEmpty = i;
                continue;
            }
            return i;
        }
        return firstEmpty;
    }

    public static void dropInventoryItems(World worldIn, int x, int y, int z, IInventory tileentity) {
    }
}

