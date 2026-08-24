package at.woodexplosive.battelfield_totem.mixin;

import at.woodexplosive.battelfield_totem.client.animation.TotemGeoModel;
import com.google.common.base.Suppliers;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animatable.manager.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.object.PlayState;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.function.Consumer;
import java.util.function.Supplier;

@Mixin(Item.class)
public class TotemItemMixin implements GeoItem {

    @Unique
    private AnimatableInstanceCache battelfield_totem$geoCache;

    @Unique
    private boolean battelfield_totem$isTotem() {
        return (Object) this == Items.TOTEM_OF_UNDYING;
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    @Override
    public void createGeoRenderer(@NonNull Consumer<GeoRenderProvider> consumer) {
        if (!battelfield_totem$isTotem()) return;
        consumer.accept(new GeoRenderProvider() {
            private final Supplier<GeoItemRenderer> renderer =
                    Suppliers.memoize(() -> new GeoItemRenderer(new TotemGeoModel()));

            @Override
            public @Nullable GeoItemRenderer<?> getGeoItemRenderer() {
                return renderer.get();
            }
        });
    }

    @Override
    public void registerControllers(AnimatableManager.@NonNull ControllerRegistrar controllerRegistrar) {
        if (!battelfield_totem$isTotem()) return;
        controllerRegistrar.add(new AnimationController<>("totem_controller", 0, test -> PlayState.STOP).triggerableAnim("totem.use", TotemGeoModel.USE_ANIM));
    }

    @Override
    public @NonNull AnimatableInstanceCache getAnimatableInstanceCache() {
        if (battelfield_totem$geoCache == null)
            battelfield_totem$geoCache = GeckoLibUtil.createInstanceCache(this);
        return battelfield_totem$geoCache;
    }
}
