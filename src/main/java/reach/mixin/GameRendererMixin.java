package reach.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import reach.ReachMod;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Inject(method = "updateTargetedEntity", at = @At("TAIL"))
    private void reach(float delta, CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        Entity cam = mc.getCameraEntity();
        if (!ReachMod.enabled || cam == null || mc.world == null) return;

        double r = ReachMod.reach;
        Vec3d start = cam.getCameraPosVec(delta);
        Vec3d look = cam.getRotationVec(delta);
        Vec3d end = start.add(look.multiply(r));

        // no pegar a traves de bloques
        HitResult block = cam.raycast(r, delta, false);
        double max = block.getType() == HitResult.Type.MISS ? r * r : start.squaredDistanceTo(block.getPos());

        Box box = cam.getBoundingBox().stretch(look.multiply(r)).expand(1.0);
        EntityHitResult hit = ProjectileUtil.raycast(cam, start, end, box,
            e -> !e.isSpectator() && e.canHit(), max);

        if (hit != null) {
            mc.crosshairTarget = hit;
            mc.targetedEntity = hit.getEntity();
        }
    }
}
