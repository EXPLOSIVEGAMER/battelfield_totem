package at.woodexplosive.battelfield_totem.mixin;

import at.woodexplosive.battelfield_totem.client.render.HealShader;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import software.bernie.geckolib.animatable.GeoItem;

@Mixin(ClientPlayNetworkHandler.class)
public class ClientPlayNetworkHandlerMixin {

    @Inject(method = "onEntityStatus", at = @At("HEAD"), cancellable = true)
    private void onEntityStatus(EntityStatusS2CPacket packet, CallbackInfo ci) {
        ClientPlayNetworkHandler handler = (ClientPlayNetworkHandler) (Object) this;
        ci.cancel();

        ClientWorld world = handler.getWorld();
        if (world == null) return;

        Entity entity = packet.getEntity(world);
        if (!(entity instanceof ClientPlayerEntity player)) return;

        if (packet.getStatus() == 35) {
            ItemStack mainHand = player.getMainHandStack();
            ItemStack offHand = player.getOffHandStack();
            ItemStack stack = mainHand.getItem() instanceof GeoItem ? mainHand : offHand;
            if (stack.getItem() instanceof GeoItem item) {
                item.triggerAnim(player, GeoItem.getId(stack), "totem_controller", "totem.use");
            }

            HealShader.triggerBlur();
        }
    }
}