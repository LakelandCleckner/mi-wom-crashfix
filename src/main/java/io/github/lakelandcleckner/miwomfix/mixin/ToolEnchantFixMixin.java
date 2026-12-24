package io.github.lakelandcleckner.miwomfix.mixin;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * The drills and chainsaws look up their built-in enchantments through the registry the enchantment came from.
 * An enchantment that isn't tied to a registry has none, which crashed the game. Those now simply count as level 0.
 */
@Pseudo
@Mixin(targets = {
        "aztech.modern_industrialization.items.SteamDrillItem",
        "aztech.modern_industrialization.items.diesel_tools.DieselToolItem",
        "net.swedz.extended_industrialization.item.ElectricToolItem",
        "net.swedz.extended_industrialization.item.SteamChainsawItem"
}, remap = false)
public abstract class ToolEnchantFixMixin {
    @Inject(method = "getEnchantmentLevel(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/core/Holder;)I",
            at = @At("HEAD"), cancellable = true, require = 0, remap = false)
    private void miwomfix$safeLevel(ItemStack stack, Holder<Enchantment> enchantment, CallbackInfoReturnable<Integer> cir) {
        if (enchantment == null || enchantment.unwrapLookup() == null) cir.setReturnValue(0);
    }

    @Inject(method = "getAllEnchantments(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/core/HolderLookup$RegistryLookup;)Lnet/minecraft/world/item/enchantment/ItemEnchantments;",
            at = @At("HEAD"), cancellable = true, require = 0, remap = false)
    private void miwomfix$safeAll(ItemStack stack, HolderLookup.RegistryLookup<Enchantment> lookup, CallbackInfoReturnable<ItemEnchantments> cir) {
        if (lookup == null) cir.setReturnValue(ItemEnchantments.EMPTY);
    }
}
