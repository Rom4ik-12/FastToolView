package com.example.fasttoolview.mixin;

import com.example.fasttoolview.config.ModConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererMixin {

    @Shadow(aliases = "field_4050")
    @Final
    private MinecraftClient client;

    @Shadow(aliases = "field_4043")
    private float equipProgressMainHand;

    @Shadow(aliases = "field_4053")
    private float prevEquipProgressMainHand;

    @Shadow(aliases = "field_4052")
    private float equipProgressOffHand;

    @Shadow(aliases = "field_4051")
    private float prevEquipProgressOffHand;

    @Shadow(aliases = "field_4047")
    private ItemStack mainHand;

    @Shadow(aliases = "field_4048")
    private ItemStack offHand;

    @Inject(method = "updateHeldItems", at = @At("HEAD"), cancellable = true)
    private void onUpdateHeldItems(CallbackInfo ci) {
        ClientPlayerEntity player = this.client.player;
        if (player == null) return;

        ModConfig config = ModConfig.get();

        if (config.instant) {
            ItemStack currentMain = player.getMainHandStack();
            ItemStack currentOff = player.getOffHandStack();

            if (!ItemStack.areEqual(this.mainHand, currentMain)) {
                this.mainHand = currentMain;
                this.equipProgressMainHand = 1.0f;
                this.prevEquipProgressMainHand = 1.0f;
            }

            if (!ItemStack.areEqual(this.offHand, currentOff)) {
                this.offHand = currentOff;
                this.equipProgressOffHand = 1.0f;
                this.prevEquipProgressOffHand = 1.0f;
            }
            ci.cancel();
            return;
        }

        float speed = config.speed;
        if (speed != 1.0f) {
            this.prevEquipProgressMainHand = this.equipProgressMainHand;
            this.prevEquipProgressOffHand = this.equipProgressOffHand;

            ItemStack currentMain = player.getMainHandStack();
            ItemStack currentOff = player.getOffHandStack();

            // Main hand logic
            if (!ItemStack.areEqual(this.mainHand, currentMain)) {
                float delta = 0.4f * speed;
                this.equipProgressMainHand -= delta;

                if (this.equipProgressMainHand <= 0.0f) {
                    this.mainHand = currentMain;
                    this.equipProgressMainHand = 0.0f;
                }
            } else {
                float delta = 0.4f * speed;
                this.equipProgressMainHand = MathHelper.clamp(this.equipProgressMainHand + delta, 0.0f, 1.0f);
            }

            // Off hand logic
            if (!ItemStack.areEqual(this.offHand, currentOff)) {
                float delta = 0.4f * speed;
                this.equipProgressOffHand -= delta;

                if (this.equipProgressOffHand <= 0.0f) {
                    this.offHand = currentOff;
                    this.equipProgressOffHand = 0.0f;
                }
            } else {
                float delta = 0.4f * speed;
                this.equipProgressOffHand = MathHelper.clamp(this.equipProgressOffHand + delta, 0.0f, 1.0f);
            }

            ci.cancel();
        }
    }
}
