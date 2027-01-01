package com.qiuyue.goetyominous.common.mixin.lm;

import com.Polarice3.Goety.common.entities.ally.Summoned;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Summoned.class)
public interface SummonedFlagInvoker {
    @Invoker(value = "getFlag", remap = false)
    boolean goetyominous$getFlag(int mask);
}
