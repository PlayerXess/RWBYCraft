package net.playerxess.rwbycraft.items.weapons.crescentrose;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.playerxess.rwbycraft.components.RWBYComponents;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.SingletonGeoAnimatable;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.Objects;
import java.util.function.Consumer;

public class CrescentRose extends Item implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    private static final RawAnimation SCYTHE_TO_RIFLE_ANIM = RawAnimation.begin().thenPlay("scythetorifle");
    private static final RawAnimation RIFLE_TO_WARSCYTHE_ANIM = RawAnimation.begin().thenPlay("rifletowarscythe");
    private static final RawAnimation WARSCYTHE_TO_SCYTHE_ANIM = RawAnimation.begin().thenPlay("warscythetoscythe");

    public CrescentRose(Properties properties) {
        super(properties);

        SingletonGeoAnimatable.registerSyncedAnimatable(this);
    }

    @Override
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        consumer.accept(new GeoRenderProvider() {
            private CrescentRoseRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getGeoItemRenderer() {
                if (this.renderer == null)
                    this.renderer = new CrescentRoseRenderer();

                return this.renderer;
            }
        });
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "transitions", state -> PlayState.STOP)
                .triggerableAnim("scythetorifle", SCYTHE_TO_RIFLE_ANIM)
                .triggerableAnim("rifletowarscythe", RIFLE_TO_WARSCYTHE_ANIM)
                .triggerableAnim("warscythetoscythe", WARSCYTHE_TO_SCYTHE_ANIM)
        );
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            CrescentRoseModes current =
                    stack.get(RWBYComponents.CRESCENT_ROSE_MODE);

            if (current == null) {
                current = CrescentRoseModes.SCYTHE; // safety fallback
            }
            CrescentRoseModes next = CrescentRoseModes.next(current);
            CrescentRoseModes finalCurrent = current;

            switch (level) {
                case ServerLevel serverLevel when finalCurrent == CrescentRoseModes.SCYTHE ->
                        triggerAnim(player, GeoItem.getOrAssignId(player.getItemInHand(hand), serverLevel), "transitions", "scythetorifle");
                case ServerLevel serverLevel when finalCurrent == CrescentRoseModes.RIFLE ->
                        triggerAnim(player, GeoItem.getOrAssignId(player.getItemInHand(hand), serverLevel), "transitions", "rifletowarscythe");
                case ServerLevel serverLevel when finalCurrent == CrescentRoseModes.WARSCYTHE ->
                        triggerAnim(player, GeoItem.getOrAssignId(player.getItemInHand(hand), serverLevel), "transitions", "warscythetoscythe");
                default -> {
                }
            }


            stack.set(RWBYComponents.CRESCENT_ROSE_MODE, next);

            player.setNoActionTime(5);
        }

        return InteractionResultHolder.success(stack);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}
