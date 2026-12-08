package com.qiuyue.goetyominous.common.entities.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;

public class DarkLlamaMoveControl extends MoveControl {
    public DarkLlamaMoveControl(Mob mob) {
        super(mob);
    }

    @Override
    public void tick() {
        if (this.operation == Operation.STRAFE) {
            float speed = (float) this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED)
                    * (float) this.speedModifier;
            float forward = this.strafeForwards;
            float right = this.strafeRight;
            float length = Mth.sqrt(forward * forward + right * right);
            if (length < 1.0F) {
                length = 1.0F;
            }
            float scale = speed / length;
            float moveForward = forward * scale;
            float moveRight = right * scale;
            float sin = Mth.sin(this.mob.getYRot() * ((float) Math.PI / 180));
            float cos = Mth.cos(this.mob.getYRot() * ((float) Math.PI / 180));
            float dx = moveForward * cos - moveRight * sin;
            float dz = moveRight * cos + moveForward * sin;
            if (this.isDrop(dx, dz)) {
                this.mob.setSpeed(0.0F);
                this.mob.setZza(0.0F);
                this.mob.setXxa(0.0F);
            } else {
                this.mob.setSpeed(speed);
                this.mob.setZza(this.strafeForwards);
                this.mob.setXxa(this.strafeRight);
            }
            this.operation = Operation.WAIT;
        } else {
            super.tick();
        }
    }

    private boolean isDrop(float dx, float dz) {
        int x = Mth.floor(this.mob.getX() + dx);
        int y = this.mob.getBlockY();
        int z = Mth.floor(this.mob.getZ() + dz);
        BlockPos pos = new BlockPos(x, y, z);
        if (!this.mob.level().isEmptyBlock(pos)) {
            return false;
        }
        return this.mob.level().isEmptyBlock(pos.below());
    }
}
