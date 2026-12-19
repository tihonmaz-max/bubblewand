package com.example.bubblewand;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.UseAction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class BubbleWandItem extends Item {

    public BubbleWandItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        user.setCurrentHand(hand);
        return TypedActionResult.consume(stack);
    }

    @Override
    public int getMaxUseTime(ItemStack stack, LivingEntity user) {
        return 72000;
    }

    @Override
    public UseAction getUseAction(ItemStack stack) {
        return UseAction.NONE;
    }

    @Override
    public void usageTick(World world, LivingEntity user, ItemStack stack, int remainingUseTicks) {
        if (!(world instanceof ServerWorld serverWorld)) {
            return;
        }

        Vec3d look = user.getRotationVec(1.0F);
        Vec3d origin = user.getEyePos().add(look.multiply(0.7)).add(0, -0.2, 0);

        // 2 пузыря за тик
        for (int i = 0; i < 2; i++) {
            double rx = (world.random.nextDouble() - 0.5) * 0.05;
            double ry = (world.random.nextDouble() - 0.5) * 0.05;
            double rz = (world.random.nextDouble() - 0.5) * 0.05;

            double vx = look.x * 0.12 + rx;
            double vy = look.y * 0.12 + ry;
            double vz = look.z * 0.12 + rz;

            // count = 0 -> offset-параметры трактуются как скорость
            serverWorld.spawnParticles(BubbleWandMod.SOAP_BUBBLE,
                    origin.x + rx, origin.y + ry, origin.z + rz,
                    0, vx, vy, vz, 1.0);
        }

        if (remainingUseTicks % 4 == 0) {
            world.playSound(null, user.getX(), user.getY(), user.getZ(),
                    SoundEvents.BLOCK_BUBBLE_COLUMN_UPWARDS_AMBIENT,
                    SoundCategory.PLAYERS, 0.4F, 1.2F + world.random.nextFloat() * 0.4F);
        }
    }
}
