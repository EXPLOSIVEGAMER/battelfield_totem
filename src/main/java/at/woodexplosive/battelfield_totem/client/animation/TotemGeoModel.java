package at.woodexplosive.battelfield_totem.client.animation;

import at.woodexplosive.battelfield_totem.BattelfieldTotem;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.NonNull;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.base.GeoRenderState;

public class TotemGeoModel extends GeoModel<GeoAnimatable> {
    private final Identifier model = BattelfieldTotem.id("totem");
    private final Identifier animations = BattelfieldTotem.id("totem");
    private final Identifier texture = BattelfieldTotem.id("textures/item/totem.png");

    public static final RawAnimation USE_ANIM = RawAnimation.begin().thenPlay("animation.totem.use");

    @Override
    public @NonNull Identifier getModelResource(@NonNull GeoRenderState geoRenderState) {
        return model;
    }

    @Override
    public @NonNull Identifier getTextureResource(@NonNull GeoRenderState geoRenderState) {
        return texture;
    }

    @Override
    public @NonNull Identifier getAnimationResource(@NonNull GeoAnimatable totemItem) {
        return animations;
    }
}