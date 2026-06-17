package com.example.fasttoolview.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemInHandRenderer.class)
public abstract class ItemInHandRendererMixin {

    @Shadow(aliases = {"field_4052"}) // minecraft
    @Final
    private Minecraft minecraft;

    @Shadow(aliases = {"field_4048"}) // mainHandHeight
    private float mainHandHeight;

    @Shadow(aliases = {"field_4050"}) // offHandHeight
    private float offHandHeight;

    @Shadow(aliases = {"field_4047"}) // mainHandItem
    private ItemStack mainHandItem;

    @Shadow(aliases = {"field_4053"}) // offHandItem
    private ItemStack offHandItem;

    /**
     * Injects at the HEAD of tick to force the hand height and current item
     * to update instantly when a switch is detected.
     */
    @Inject(method = "tick()V", at = @At("HEAD"))
    private void onTick(CallbackInfo ci) {
        LocalPlayer player = this.minecraft.player;
        if (player == null) return;

        ItemStack currentMainHand = player.getMainHandItem();
        ItemStack currentOffhand = player.getOffhandItem();

        // If the item in main hand has changed, update it immediately and set height to full
        if (!ItemStack.matches(this.mainHandItem, currentMainHand)) {
            this.mainHandItem = currentMainHand;
            this.mainHandHeight = 1.0f;
        }

        // If the item in off hand has changed, update it immediately and set height to full
        if (!ItemStack.matches(this.offHandItem, currentOffhand)) {
            this.offHandItem = currentOffhand;
            this.offHandHeight = 1.0f;
        }
    }
}
