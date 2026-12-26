package com.qiuyue.goetyominous.client.render.model.animation;

import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;

public class HowlingBehemothAnimations2 {
    public static final AnimationDefinition ATTACK_COMBO = buildATTACK_COMBO();
    public static final AnimationDefinition ATTACK_COMBO_END = buildATTACK_COMBO_END();
    public static final AnimationDefinition ATTACK_SWIPE = buildATTACK_SWIPE();
    public static final AnimationDefinition CHARGE = buildCHARGE();
    public static final AnimationDefinition CHARGE_LOOP = buildCHARGE_LOOP();

    private static void addATTACK_COMBO_8(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0001F, -0.0002F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(-1.7551F, 9.145F, -0.7069F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-8.4315F, 33.0906F, -4.3758F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(-15.6917F, 41.3414F, -10.0781F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-24.5556F, 44.8016F, -16.9423F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-17.8894F, 44.2671F, -13.9708F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(12.5876F, 40.0054F, 7.3154F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(16.9759F, 36.6376F, 11.065F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(13.8359F, 19.2553F, -10.4215F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(7.3352F, 7.1159F, -8.3943F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3667F, KeyframeAnimations.degreeVec(-9.4101F, -19.8482F, 6.4857F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(-16.6224F, -30.4244F, 15.0046F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(-17.0837F, -31.0888F, 15.5876F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(-13.7483F, -27.0469F, 13.3687F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(-6.0794F, -18.7081F, 9.4275F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(4.5833F, -9.6042F, 6.9769F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9667F, KeyframeAnimations.degreeVec(12.4505F, 2.1418F, 2.4912F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(13.7193F, 6.0012F, 1.1188F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0003F, 0.0001F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.posVec(-5.5888F, 6.1474F, -4.3458F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.posVec(-5.5856F, 5.3057F, 12.2745F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.posVec(-4.4616F, 2.7029F, 12.0685F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.posVec(-0.2454F, 1.0704F, -0.1438F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.posVec(2.0803F, 7.8385F, -9.2325F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.posVec(3.5425F, 7.3493F, -6.4322F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(7.3805F, 2.8136F, 14.1473F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.posVec(2.9279F, -0.0687F, 15.5063F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.posVec(0.8314F, 0.3171F, 13.5373F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("spine", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(-0.1196F, 3.6866F, 1.5157F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-3.0268F, 22.691F, 0.18F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(-12.7167F, 28.9213F, -2.6201F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-15.6105F, 29.6393F, -3.0475F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-14.8288F, 26.0498F, 3.2672F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(-11.2263F, 18.4242F, 5.563F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-0.4803F, -7.5456F, 8.2495F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(0.4777F, -36.5394F, 7.7519F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(27.7093F, -60.0403F, -17.9667F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(53.0081F, -62.764F, -51.3244F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(54.3411F, -62.7859F, -53.3767F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(50.054F, -61.6136F, -51.4816F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(-2.856F, -45.9419F, -26.8096F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(-4.7072F, -43.0062F, -24.2181F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(-5.1149F, -36.1887F, -22.7531F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(-3.2186F, -19.3365F, -21.7634F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(9.2824F, 17.6656F, -19.7406F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(18.1071F, 35.0523F, -16.3149F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(41.0743F, 45.433F, 15.2042F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(38.27F, 45.259F, 14.6228F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(1.1782F, 0.1341F, -0.2273F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(12.7973F, 1.4569F, -2.4695F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(8.9637F, 1.1422F, -1.936F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0002F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(-0.105F, -0.0501F, -0.5114F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.posVec(-1.2197F, -1.1307F, -5.4602F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.posVec(-0.9398F, -0.6607F, -3.853F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0003F, -0.0002F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(3.9082F, 0.6748F, 0.7742F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(21.1274F, 3.7587F, 5.5125F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(25.0839F, 4.6218F, 8.5068F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(14.2004F, 2.58F, 15.7827F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-15.5524F, -3.3245F, 27.3404F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-20.1476F, -3.8886F, 29.9698F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(-23.5643F, 2.7345F, 34.205F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(-20.031F, 5.4242F, 35.2173F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-9.2506F, 13.6005F, 40.9185F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(5.6142F, 13.8913F, 46.4053F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(16.3305F, 14.2651F, 54.5362F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-1.2598F, 15.8332F, 92.1952F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(15.9374F, -1.3789F, 95.4421F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-33.8437F, 1.9352F, 102.0601F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-38.6062F, -0.0688F, 100.5727F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(-44.5878F, -15.4208F, 87.0585F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-42.5521F, -16.9947F, 72.866F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(-30.8439F, -15.3339F, 59.3075F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(1.4401F, -11.4072F, 31.0472F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(7.1192F, -10.2652F, 26.8282F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(13.9747F, -7.0159F, 24.2129F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(57.0119F, 22.3453F, 17.3983F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(61.7886F, 26.2568F, 15.7542F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(48.1356F, 28.0723F, 14.8377F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9667F, KeyframeAnimations.degreeVec(39.9244F, 20.8237F, 15.0009F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(35.3319F, 17.0119F, 12.9067F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -0.0006F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.posVec(-1.7516F, -6.1346F, 2.6426F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0406F, -0.2866F, -3.5654F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.posVec(3.3461F, 10.1994F, 0.1796F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.posVec(6.4844F, 17.0789F, -3.423F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.posVec(9.757F, 15.7518F, 3.8422F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.posVec(6.736F, 6.5936F, -15.6062F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.posVec(2.911F, -3.1901F, -16.4023F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.posVec(-3.6814F, -7.238F, -7.7027F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.posVec(3.1822F, -0.8646F, 10.2798F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(4.4723F, 0.3211F, 12.7825F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.posVec(4.509F, -1.155F, 14.4253F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.posVec(1.421F, -3.1953F, 8.0863F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0002F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(-6.9756F, -0.0003F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(-40.9778F, -0.0084F, -0.0032F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(-53.4701F, -0.0199F, -0.0075F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(-65.2172F, -0.6718F, -0.2548F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(-71.6214F, -1.8511F, -0.702F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-73.5606F, -2.483F, -0.9417F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(-67.8809F, -1.248F, -0.4733F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-67.2366F, -0.3481F, -0.132F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-71.3637F, -0.1305F, -0.0495F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-56.6545F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-68.3682F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(7.3906F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(-45.6736F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(-55.0357F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-66.3349F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(-75.706F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(-81.0308F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(-80.3509F, 0.0F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(-57.1087F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(-38.5116F, -0.0004F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9667F, KeyframeAnimations.degreeVec(-28.5496F, -0.0013F, -0.0005F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-23.8789F, -0.0021F, -0.0008F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(12.9312F, -8.2987F, -1.8974F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(9.3471F, -5.999F, -1.3713F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(12.9328F, -8.2997F, -1.8974F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(12.9599F, -8.3174F, -1.9015F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(9.0958F, -8.3174F, -1.9015F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(-7.8973F, -8.3174F, -1.9015F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(-11.759F, -8.3174F, -1.9015F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(-11.0666F, -8.3169F, -1.9014F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-6.4251F, -8.3134F, -1.9006F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0002F, 0.0001F), AnimationChannel.Interpolations.LINEAR)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.8333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.scaleVec(1.3396F, 0.7553F, 1.3396F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.scaleVec(0.851F, 1.4055F, 0.851F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.scaleVec(1.0702F, 0.8603F, 1.0702F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0036F, 0.0027F, -0.0003F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(0.9866F, 1.0662F, 9.0868F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(5.344F, 5.7236F, 49.2041F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(6.3226F, 6.7802F, 58.243F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(4.5767F, 4.8955F, 42.0959F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(6.1957F, 6.652F, 57.0016F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(6.3498F, 6.828F, 58.2824F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(136.1124F, 9.4796F, 42.1756F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(6.3498F, 6.828F, 58.2824F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(57.5295F, 4.0445F, 71.2588F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(19.1938F, 6.0016F, 62.7885F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-4.6778F, 7.956F, 52.0329F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(6.3498F, 6.828F, 58.2824F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(6.3404F, 6.794F, 58.2968F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(5.4243F, 5.8162F, 49.9219F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(1.4006F, 1.5018F, 12.8836F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(0.4883F, 0.5293F, 4.4749F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(5.3545F, 5.7339F, 49.2553F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(5.9872F, 6.4205F, 55.0928F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_thumb", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.scaleVec(0.9995F, 0.9999F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.scaleVec(0.7749F, 1.5192F, 0.9918F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.scaleVec(0.9995F, 0.9999F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.scaleVec(1.4185F, 0.7835F, 1.0204F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.scaleVec(1.1081F, 0.9104F, 1.0046F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.scaleVec(0.891F, 1.1557F, 0.9958F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.scaleVec(0.9995F, 0.9999F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.011F, -0.0003F, 0.0718F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(0.6396F, 0.2548F, -10.209F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(3.5317F, 1.3783F, -55.6478F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(4.167F, 1.629F, -65.8466F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(3.0153F, 1.1796F, -47.6273F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(4.0957F, 1.5981F, -64.5854F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(4.1801F, 1.6504F, -66.0384F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(2.1095F, -2.9022F, -49.7988F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(4.1801F, 1.6504F, -66.0384F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(3.2661F, 6.0528F, -78.4751F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(4.1106F, -0.2913F, -59.9941F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(4.1801F, 1.6504F, -66.0384F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(4.1937F, 1.6352F, -66.1294F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(3.5677F, 1.3967F, -56.4305F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(0.9229F, 0.362F, -14.5685F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(0.3421F, 0.123F, -5.2125F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(3.5238F, 1.38F, -55.6797F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(3.9675F, 1.5497F, -62.5144F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_front_finger", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.scaleVec(1.001F, 1.0011F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.scaleVec(0.7683F, 1.5344F, 0.9895F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.scaleVec(1.001F, 1.0011F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.scaleVec(1.4275F, 0.7747F, 1.0262F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.scaleVec(1.1121F, 0.9058F, 1.006F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.scaleVec(0.8873F, 1.159F, 0.9945F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.scaleVec(1.001F, 1.0011F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0039F, -0.0055F, 0.0112F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(1.3245F, 0.9573F, -7.1235F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(7.1668F, 5.1499F, -38.6807F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(8.4756F, 6.0967F, -45.8057F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(6.1519F, 4.4069F, -33.0587F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(8.0832F, 5.8086F, -43.6623F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(8.5088F, 6.1192F, -45.888F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(9.7892F, 8.226F, -30.4093F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(8.5088F, 6.1192F, -45.888F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(9.2681F, 4.48F, -56.3429F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(8.6732F, 5.5278F, -49.7257F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(9.0437F, 6.9293F, -40.2769F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(8.5088F, 6.1192F, -45.888F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(8.5117F, 6.1211F, -45.8205F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(7.2774F, 5.2341F, -39.2562F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(1.8915F, 1.3538F, -10.2559F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(0.6541F, 0.4697F, -3.5116F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(7.1994F, 5.1603F, -38.7314F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(8.0618F, 5.7845F, -43.3119F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_back_finger", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.scaleVec(0.9998F, 1.0004F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.scaleVec(0.694F, 1.6243F, 0.9988F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.scaleVec(0.9998F, 1.0004F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.scaleVec(1.5209F, 0.7185F, 1.0031F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.scaleVec(1.139F, 0.8869F, 1.0007F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.scaleVec(0.8558F, 1.19F, 0.9994F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.scaleVec(0.9998F, 1.0004F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0003F, 0.0F, -0.0006F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-9.4912F, 6.134F, -17.6686F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(-41.3813F, 32.2608F, -88.9293F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(-43.1245F, 35.3714F, -97.8963F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(-41.4573F, 36.25F, -101.5301F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-33.1262F, 36.625F, -103.0572F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-26.7597F, 36.5232F, -99.6566F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(-13.0389F, 35.9537F, -83.407F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(4.5539F, 33.4212F, -73.1573F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(4.6949F, 26.8617F, -69.6291F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(0.1745F, 21.0495F, -67.4839F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-13.0905F, 2.1016F, -59.4954F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(2.3715F, -8.0071F, -66.9287F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(32.923F, -9.5287F, -73.7692F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(45.2752F, -8.9841F, -70.8487F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(50.0652F, -6.5973F, -63.4163F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(49.5407F, 1.622F, -46.8495F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(79.143F, 6.7012F, -25.5609F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(75.5102F, 7.4256F, -27.2351F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(62.0693F, 7.8492F, -33.4866F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4333F, KeyframeAnimations.degreeVec(21.6519F, 7.4892F, -55.3189F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(11.113F, 7.1224F, -64.2312F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(9.6735F, 6.778F, -71.8554F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(9.9015F, 6.6224F, -76.1077F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(15.5166F, 7.7147F, -81.7799F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(39.1852F, 12.6613F, -93.1629F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(44.569F, 13.2418F, -95.1251F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(-55.2545F, -18.5089F, -72.6495F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(-44.547F, -7.2394F, -89.5973F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-41.588F, 0.548F, -93.873F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0002F, -0.0003F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.posVec(-2.3923F, 8.6883F, -8.7498F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.posVec(-1.7734F, 8.212F, -7.3142F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.posVec(0.124F, 3.4912F, -3.6257F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.posVec(0.0274F, 4.531F, -1.3235F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.posVec(-0.1418F, 6.6437F, 9.495F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.posVec(0.5772F, -2.8394F, 11.8479F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.posVec(-10.5286F, 13.3533F, 5.4827F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(-12.1335F, 17.6419F, 0.8487F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.posVec(-7.938F, 18.8613F, 4.7159F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.posVec(-5.4522F, 17.7833F, -11.5536F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0008F, 0.0F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(-3.0195F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(-17.2777F, -0.0001F, -0.0002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(-21.9247F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(-26.1016F, -0.0001F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-24.8624F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(-20.8591F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(-32.4523F, -0.0001F, -0.0003F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(-34.5773F, 0.0F, -0.0002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-37.8102F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(-72.8279F, 0.0F, -0.0002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-25.2621F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-35.7493F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-18.4318F, 0.0F, -0.0002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(-44.4375F, 0.0F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(-49.3823F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(-51.4487F, 2.4231F, -0.6068F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(-55.6571F, 13.0846F, -3.2766F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(-56.4379F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(17.0005F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(17.0005F, 15.4809F, -3.8767F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0001F, 0.0001F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(9.2441F, 0.8969F, 1.1258F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(13.8533F, 1.3439F, 1.6871F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(14.1416F, 1.3719F, 1.7223F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(10.5968F, 1.3719F, 1.7223F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(-8.5459F, 1.3719F, 1.7223F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(10.2994F, 1.3719F, 1.7223F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(12.8015F, 1.3712F, 1.7215F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_wrist", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(1.8333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.scaleVec(1.2281F, 0.8313F, 1.2281F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.scaleVec(0.851F, 1.4055F, 0.851F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.scaleVec(1.3846F, 0.8842F, 1.3846F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0314F, -0.0066F, -0.086F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(-0.0323F, 0.0029F, 1.1113F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-5.9748F, 2.9537F, 21.6952F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-11.1546F, 8.2614F, 43.8569F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-15.4702F, 21.2374F, 72.3434F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(0.0134F, -0.0285F, 0.0038F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-4.7279F, 5.027F, -23.2122F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(-16.6878F, 17.7162F, -29.6566F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(-17.5168F, 18.5712F, -29.7132F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(18.0502F, 18.1866F, -18.7613F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(15.8366F, 19.0807F, -41.7505F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(-79.1286F, 17.4842F, -16.1723F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9667F, KeyframeAnimations.degreeVec(-59.1452F, 16.1607F, -19.8337F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-13.7316F, 14.5474F, -23.07F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_thumb", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.scaleVec(0.9984F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.scaleVec(0.7983F, 1.3373F, 0.9998F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.scaleVec(1.4692F, 0.7583F, 1.0005F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.scaleVec(0.782F, 1.3977F, 0.9998F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9667F, KeyframeAnimations.scaleVec(0.8794F, 1.1711F, 0.9998F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.scaleVec(0.9984F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static void addATTACK_COMBO_9(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0028F, -0.0105F, -0.0482F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-1.0086F, 0.2537F, -3.1149F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-6.5633F, 4.0594F, -15.0256F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(-11.4737F, 6.5599F, -26.4895F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-12.842F, 6.8862F, -29.9016F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-19.7537F, 7.2915F, -47.8631F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(0.0084F, -0.0038F, -0.0012F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(10.1654F, 2.6692F, 38.7949F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(13.4376F, 5.7234F, 56.0033F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(14.7172F, 7.6876F, 64.4131F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(14.9314F, 8.0667F, 65.9703F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(14.7515F, 12.6507F, 55.7062F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(15.4266F, 2.7762F, 76.3176F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(12.0431F, 12.7376F, 51.7703F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(11.6168F, 6.3252F, 51.3022F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_front_finger", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.scaleVec(0.9995F, 1.0004F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.scaleVec(0.7831F, 1.3655F, 0.9956F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.scaleVec(1.4951F, 0.7327F, 1.0139F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.scaleVec(0.7689F, 1.4222F, 0.9959F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9667F, KeyframeAnimations.scaleVec(0.8771F, 1.1735F, 0.9984F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.scaleVec(0.9995F, 1.0004F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0182F, 0.0F, -0.0588F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(0.4008F, -0.0576F, -1.6307F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(11.5461F, -5.8151F, -21.0301F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(19.8274F, -9.8505F, -36.6784F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(20.6741F, -10.1177F, -38.5426F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(25.7495F, -11.6375F, -51.3915F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-0.0204F, 0.0F, -0.1163F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2333F, KeyframeAnimations.degreeVec(-6.2987F, -3.8766F, 40.9142F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3667F, KeyframeAnimations.degreeVec(-7.0098F, -6.3229F, 51.3759F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(-7.2252F, -9.304F, 61.0172F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(-7.2212F, -9.7924F, 62.3214F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(-6.2903F, -12.8152F, 52.3337F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(-2.4062F, -6.3951F, 72.5035F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(-9.6873F, -12.7431F, 48.4545F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-5.5911F, -7.6877F, 48.6054F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_back_finger", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.scaleVec(0.9996F, 1.0002F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.scaleVec(0.7656F, 1.3829F, 0.9978F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.scaleVec(1.522F, 0.7157F, 1.0071F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.scaleVec(0.7505F, 1.4427F, 0.998F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9667F, KeyframeAnimations.scaleVec(0.8652F, 1.1852F, 0.9993F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.scaleVec(0.9996F, 1.0002F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0002F, -0.0006F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(0.1544F, -10.6717F, -2.1697F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(1.9602F, -38.7895F, -7.3121F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(4.1655F, -48.1587F, -8.3682F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(13.2679F, -53.4105F, -7.653F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(24.7076F, -54.9292F, -6.4606F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(28.0525F, -55.4136F, -6.1063F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(28.1711F, -55.7452F, -7.2562F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(14.8496F, -53.0439F, -8.4385F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-9.8926F, -44.9539F, -10.631F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-23.2143F, -31.4976F, -11.8127F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-8.183F, 8.778F, -10.8444F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-0.4837F, 44.6517F, 11.1087F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(26.3532F, 49.5065F, 38.2283F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(26.0426F, 51.6023F, 36.1067F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(-2.1213F, 56.2744F, -8.4066F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(-5.8326F, 56.5504F, -12.269F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(-6.5842F, 49.677F, -7.1174F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(-7.0451F, 32.6595F, 4.2145F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(-8.1262F, 10.9201F, 15.5462F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(-10.7356F, -10.1275F, 20.6963F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(-34.2301F, -37.9404F, 18.2477F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9667F, KeyframeAnimations.degreeVec(-19.3302F, -44.4954F, -9.9459F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-11.4255F, -43.819F, -16.5906F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0001F, -0.0006F, -0.0002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.posVec(-3.4148F, 6.5862F, 0.6657F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(-4.5992F, 9.5192F, -3.368F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.posVec(-3.3578F, 14.1581F, -5.9604F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.posVec(-3.4169F, 14.2225F, -6.0239F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.posVec(0.2651F, 11.8792F, 1.0691F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.posVec(3.1477F, 0.3515F, -2.2196F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.posVec(1.9972F, 2.8247F, -4.5347F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.posVec(0.9176F, 8.5515F, -1.1721F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(0.0F, -0.0005F, 0.0002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.posVec(-0.4535F, -0.3791F, -1.7216F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.posVec(-2.8975F, 0.5439F, -1.661F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.012F, 0.0003F, 0.0005F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-6.2173F, 3.5502F, 4.5823F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-5.3436F, 4.9759F, 6.3441F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-6.9893F, 4.8775F, 6.3305F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-19.4406F, 3.7777F, 6.218F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-19.4367F, 2.7527F, 5.5501F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-1.5328F, 0.2051F, 0.4483F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(-1.8884F, 0.3429F, 0.978F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2333F, KeyframeAnimations.degreeVec(-9.101F, 1.5996F, 4.749F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.degreeVec(-8.4366F, 1.4539F, 4.4124F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(-0.0123F, 0.0045F, 0.0012F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(-18.5393F, 2.4353F, 5.3783F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(-19.0022F, 2.4289F, 6.0182F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-10.5727F, 2.1704F, 7.287F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -4.528F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.4667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.scaleVec(1.0F, 1.0155F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.scaleVec(1.0F, 1.1936F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.scaleVec(1.0F, 1.2091F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.scaleVec(1.0F, 1.1735F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.scaleVec(1.0F, 0.8747F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.scaleVec(1.0F, 0.7912F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.scaleVec(1.0F, 0.7912F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.scaleVec(1.0F, 0.357F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.scaleVec(1.0F, 0.7912F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.scaleVec(1.0F, 1.1617F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.scaleVec(1.0F, 1.2756F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.scaleVec(1.0F, 1.3176F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.scaleVec(1.0F, 1.0327F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.scaleVec(1.0F, 1.1764F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.scaleVec(1.0F, 1.2091F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.scaleVec(1.0F, 1.1735F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.scaleVec(1.0F, 0.8748F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.scaleVec(1.0F, 0.7912F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.scaleVec(1.0F, 0.7912F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9667F, KeyframeAnimations.scaleVec(1.0F, 0.7912F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.scaleVec(1.0F, 1.0135F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("center_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.4667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.scaleVec(1.0F, 1.0155F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.scaleVec(1.0F, 1.1936F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.scaleVec(1.0F, 1.2091F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.scaleVec(1.0F, 1.1735F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.scaleVec(1.0F, 0.8747F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.scaleVec(1.0F, 0.7912F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.scaleVec(1.0F, 0.7912F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.scaleVec(1.0F, 0.357F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.scaleVec(1.0F, 0.7912F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.scaleVec(1.0F, 1.1617F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.scaleVec(1.0F, 1.2756F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.scaleVec(1.0F, 1.3176F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.scaleVec(1.0F, 1.0327F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.scaleVec(1.0F, 1.1764F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.scaleVec(1.0F, 1.2091F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.scaleVec(1.0F, 1.1735F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.scaleVec(1.0F, 0.8748F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.scaleVec(1.0F, 0.7912F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.scaleVec(1.0F, 0.7912F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9667F, KeyframeAnimations.scaleVec(1.0F, 0.7912F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.scaleVec(1.0F, 1.0135F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.4667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.scaleVec(1.0F, 1.0155F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.scaleVec(1.0F, 1.1936F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.scaleVec(1.0F, 1.2091F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.scaleVec(1.0F, 1.1735F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.scaleVec(1.0F, 0.8747F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.scaleVec(1.0F, 0.7912F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.scaleVec(1.0F, 0.7912F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.scaleVec(1.0F, 0.357F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.scaleVec(1.0F, 0.7912F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.scaleVec(1.0F, 1.1617F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.scaleVec(1.0F, 1.2756F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.scaleVec(1.0F, 1.3176F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.scaleVec(1.0F, 1.0327F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.scaleVec(1.0F, 1.1764F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.scaleVec(1.0F, 1.2091F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.scaleVec(1.0F, 1.1735F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.scaleVec(1.0F, 0.8748F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.scaleVec(1.0F, 0.7912F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.scaleVec(1.0F, 0.7912F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9667F, KeyframeAnimations.scaleVec(1.0F, 0.7912F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.scaleVec(1.0F, 1.0135F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0141F, 0.0552F, -0.0003F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(0.0141F, 1.8937F, -0.0002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(0.0142F, 23.5056F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(0.0223F, 38.7842F, 0.0016F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(0.223F, 39.1092F, -0.0006F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(7.7822F, 39.7569F, -0.0011F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(33.199F, 40.247F, -0.0104F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(61.4332F, 18.3379F, 0.0159F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(59.1833F, 2.0198F, -0.0095F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(52.0264F, -13.6299F, 0.0547F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(48.7776F, -17.0497F, -0.0199F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(45.3235F, -17.0071F, 0.0815F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(35.8977F, -14.8524F, 2.0576F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(24.4358F, -9.7918F, 6.5807F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(15.9337F, -4.9319F, 10.8718F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(12.6295F, -2.7871F, 12.8974F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(19.4631F, -0.4591F, 2.2283F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(17.2579F, -0.1949F, 0.778F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0003F, 0.0F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.posVec(2.8214F, -0.0001F, 0.6698F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.posVec(1.0518F, -0.1934F, 19.8408F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.posVec(-4.5614F, -3.4332F, 24.1156F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.posVec(-2.9281F, -10.973F, 5.9025F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.posVec(2.1633F, -7.8947F, -5.3907F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.posVec(7.1156F, 3.6892F, -24.2193F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.posVec(5.585F, 5.0753F, -23.0963F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(4.7908F, -1.0702F, -5.4525F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.posVec(0.8126F, -1.1964F, -5.2644F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.posVec(0.2791F, -0.9375F, -4.8923F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(0.1024F, 0.0F, -0.0618F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(-2.1697F, -0.0685F, -1.6312F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-15.2327F, -3.2266F, -11.628F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(-22.3907F, -8.9053F, -20.5572F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-22.7003F, -7.6633F, -17.5145F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-13.6398F, -4.4442F, -16.3664F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-1.8561F, -1.0676F, -13.6958F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(3.5392F, 0.0031F, -2.6954F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(5.6053F, 0.0009F, -0.0183F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(20.4437F, 0.0033F, -0.0181F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(17.5224F, -3.7424F, -0.0246F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(7.8002F, -16.5549F, -0.0027F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(7.1721F, -17.3671F, -0.0099F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(15.8039F, -17.3575F, -0.006F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(32.4019F, -17.352F, 0.005F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(47.2992F, -17.3606F, -0.0087F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9667F, KeyframeAnimations.degreeVec(48.3334F, -14.4402F, -0.0069F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(48.6941F, -11.2894F, -0.0102F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0667F, KeyframeAnimations.posVec(0.0004F, 0.0001F, -0.0008F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.posVec(-1.9829F, 1.8895F, -4.4413F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.posVec(-7.3279F, 6.3118F, -17.1114F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.posVec(-16.4081F, 10.3954F, -23.7869F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.posVec(-17.6532F, 9.3005F, -25.158F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.posVec(-4.9847F, 0.85F, -1.863F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.posVec(-0.0004F, -0.099F, -5.7614F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.posVec(-0.0004F, -1.3126F, -9.7884F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.posVec(0.7773F, -0.1622F, -5.1025F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.posVec(1.0417F, -0.2923F, -1.8694F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(3.3569F, -3.2701F, 21.7949F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.posVec(4.6013F, -6.7501F, 20.3747F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.posVec(4.226F, -5.4982F, 15.355F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static AnimationDefinition buildATTACK_COMBO() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(2.0F);
        addATTACK_COMBO_8(builder);
        addATTACK_COMBO_9(builder);
        return builder.build();
    }

    private static void addATTACK_COMBO_END_10(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(13.7194F, 6.001F, 1.1187F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(12.766F, 11.0495F, -0.0407F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(18.363F, 22.4809F, 3.4968F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(17.041F, 21.5721F, 1.7551F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(9.226F, 14.4754F, -6.347F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(-0.2481F, 10.8633F, -5.8343F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-3.1853F, 9.8275F, 0.101F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-3.9545F, 8.0297F, 0.0746F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-6.0641F, 0.5623F, 0.0048F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-5.5654F, 0.0002F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(-0.0001F, 0.0002F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.8313F, 0.317F, 13.5372F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.posVec(-1.2021F, 1.3941F, 8.8015F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.posVec(-2.0342F, 5.2881F, 1.0565F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.posVec(-0.6552F, 0.007F, 0.7448F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.posVec(0.0003F, 0.0001F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("spine", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(38.27F, 45.2591F, 14.6229F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(36.7784F, 42.4553F, 14.6552F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(27.4454F, 41.417F, 9.9428F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(14.4953F, 40.1898F, 1.595F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(10.7571F, 39.5508F, -0.863F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(6.4817F, 32.8354F, 7.3578F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(7.1497F, 24.0217F, 6.6805F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(13.9558F, 3.2555F, -4.1684F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(17.0916F, -2.1234F, -1.8136F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(14.5083F, -4.8095F, 0.4192F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(6.9692F, -0.3459F, 2.271F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(-0.0002F, -0.0002F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(8.9636F, 1.1422F, -1.9361F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(3.9229F, 0.7284F, -1.2348F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-4.9915F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(-2.9802F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(-4.6738F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(-0.0001F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.9398F, -0.6608F, -3.8527F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.posVec(-0.4633F, -0.1061F, -0.9562F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, 0.0945F, 2.0139F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.posVec(0.0F, 0.0002F, 0.0003F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(35.3321F, 17.0115F, 12.9067F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(33.9575F, 12.5742F, 9.8457F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(25.1557F, 1.9474F, 3.0609F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(25.6122F, -1.4932F, -0.9259F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(24.1159F, -2.6636F, -13.5925F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(21.1495F, -2.5523F, -15.0418F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(2.4751F, -2.0812F, -8.7681F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(6.1658F, -1.2079F, 2.9175F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(0.0001F, 0.0F, 0.0002F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(1.4209F, -3.1953F, 8.0862F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.posVec(0.3704F, -3.8562F, 4.4192F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.posVec(-1.2337F, -4.0251F, 1.6435F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-23.8789F, -0.0021F, -0.0008F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(-19.2082F, -0.0025F, -0.0009F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-20.504F, -0.0025F, -0.0009F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(-41.8511F, -0.0015F, -0.0006F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-43.7801F, -0.0006F, -0.0002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(-32.2787F, 0.0006F, 0.0002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(-9.7378F, 0.0011F, 0.0004F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-3.8663F, 0.001F, 0.0004F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-6.8223F, 0.0009F, 0.0004F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-19.8303F, 0.0008F, 0.0003F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-22.7864F, 0.0007F, 0.0003F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-15.3065F, 0.0005F, 0.0002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(3.927F, 0.0002F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(6.0643F, 0.0001F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-6.4257F, -8.3134F, -1.9006F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(0.5858F, -8.3151F, -1.901F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(11.5875F, -8.317F, -1.9014F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(9.3576F, -7.383F, -1.6879F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(-5.6351F, -8.1561F, -1.8644F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-7.3668F, -8.3174F, -1.9015F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0002F, 0.0001F), AnimationChannel.Interpolations.LINEAR)
}));
        builder.addAnimation("right_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(5.9856F, 6.4153F, 55.0877F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(6.2091F, 6.6483F, 57.1668F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(6.3402F, 6.7973F, 58.3309F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(5.6179F, 6.0229F, 51.6626F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(6.3373F, 6.7929F, 58.2992F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(5.9361F, 6.366F, 54.5965F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(0.857F, 0.9144F, 7.86F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(0.0023F, -0.0015F, 0.0002F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(3.9685F, 1.5432F, -62.5098F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(4.1675F, 1.6278F, -65.7869F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(4.1048F, 1.6039F, -64.7735F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(3.7838F, 1.4719F, -59.5211F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(3.78F, 1.47F, -59.49F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(4.1851F, 1.6352F, -66.0145F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(3.922F, 1.5297F, -61.8386F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(0.2611F, 0.1072F, -4.1605F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(-0.0044F, 0.0008F, 0.0274F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(8.0592F, 5.7883F, -43.4465F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(8.511F, 6.1153F, -45.9018F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(8.3516F, 5.9958F, -45.0213F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(7.5784F, 5.4383F, -40.6746F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(8.5142F, 6.1169F, -45.8828F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(6.5808F, 4.7277F, -35.5865F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(1.1385F, 0.8248F, -6.2647F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(0.0007F, -0.0019F, -0.023F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-41.5881F, 0.5483F, -93.8733F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(-40.1909F, 15.9735F, -96.6974F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(-35.3807F, 31.4479F, -88.6392F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(-35.5786F, 38.473F, -86.35F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-45.0322F, 43.2575F, -85.7847F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-44.0993F, 41.7115F, -84.3644F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(-22.4557F, 28.9668F, -64.8058F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(7.6546F, 11.0859F, -35.524F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(16.528F, 2.9287F, -22.7968F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(17.0378F, -2.7429F, -13.6264F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(8.8641F, -7.7828F, -2.7893F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(3.1904F, -7.1603F, -0.0575F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(0.0002F, 0.0004F, 0.0003F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-5.4522F, 17.7833F, -11.5537F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.posVec(-4.9322F, 13.9485F, -14.787F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.posVec(-4.4141F, 10.3317F, -15.7247F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.posVec(-2.3291F, 4.9571F, -4.1202F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.posVec(0.4344F, -2.0772F, 0.4829F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.posVec(-3.1901F, 1.6656F, 0.5755F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.posVec(0.0002F, -0.0001F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(17.0005F, 15.4809F, -3.8767F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(-42.461F, 15.5017F, -3.8819F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-40.4462F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-45.8409F, 11.4872F, -2.8765F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(-44.9251F, 9.7893F, -2.4515F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(-53.6099F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-45.3287F, 14.7544F, -3.6948F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-14.7566F, 10.0491F, -2.5165F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(-5.1726F, 1.6125F, -0.404F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(0.0006F, 0.0F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(12.8021F, 1.3713F, 1.7214F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(13.8503F, 1.3435F, 1.6868F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(12.7228F, 1.2342F, 1.5494F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(13.9036F, 1.3488F, 1.6932F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(-0.0004F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-13.7068F, 14.5654F, -23.0661F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(-8.7501F, 9.2525F, -18.369F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(-0.2446F, 0.2468F, -2.4167F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-1.5431F, 0.7204F, 8.4954F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(-2.1474F, 1.0545F, 9.6663F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0231F, -0.023F, -0.0444F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(11.6219F, 6.3417F, 51.3248F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(8.9342F, 4.046F, 38.5209F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(1.0304F, 0.1193F, 4.0329F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-2.8949F, 1.043F, -8.3683F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(-3.5586F, 1.626F, -9.488F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0137F, -0.0105F, 0.0156F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-5.5985F, -7.6851F, 48.5154F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(-4.8881F, -4.912F, 36.8421F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-3.0255F, -1.9529F, 19.4624F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(1.6742F, -0.4335F, -5.1937F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(5.5895F, -2.3474F, -12.6207F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0148F, 0.0F, -0.0137F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-11.4256F, -43.8179F, -16.5905F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(3.9093F, -40.8458F, -24.8305F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(6.4318F, -41.0177F, -24.096F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(2.9592F, -43.6472F, -10.2467F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(-9.1861F, -18.9582F, -1.8876F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-10.4537F, -14.9952F, -1.0679F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -0.0002F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-2.8974F, 0.5432F, -1.6608F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.posVec(-4.0292F, 1.1584F, 0.0638F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.posVec(-2.8892F, 5.9329F, 1.201F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.posVec(-0.0522F, 0.166F, 0.0336F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.posVec(-0.0133F, -0.4879F, 1.5085F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.posVec(0.0F, 0.0F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-10.6023F, 2.1754F, 7.2999F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(-2.4636F, 1.952F, 9.2441F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(9.3378F, 1.6116F, 10.4015F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(9.5129F, 1.7174F, 10.0391F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(4.2666F, 2.2513F, 8.0558F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(0.1183F, 1.3918F, 3.4688F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-0.1265F, 0.1155F, 0.1346F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(0.4483F, 1.0246F, 3.5867F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(3.0723F, 0.9808F, 3.2986F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(0.3421F, 0.1046F, 0.3374F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(0.0048F, -0.0131F, -0.0024F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 1.0136F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.scaleVec(1.0F, 1.2681F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.scaleVec(1.0F, 1.2968F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.scaleVec(1.0F, 1.3176F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.scaleVec(1.0F, 1.2353F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.scaleVec(1.0F, 1.0824F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static void addATTACK_COMBO_END_11(AnimationDefinition.Builder builder) {
        builder.addAnimation("center_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 1.0136F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.scaleVec(1.0F, 1.2681F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.scaleVec(1.0F, 1.2968F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.scaleVec(1.0F, 1.3176F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.scaleVec(1.0F, 1.2353F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.scaleVec(1.0F, 1.0824F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 1.0136F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.scaleVec(1.0F, 1.2681F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.scaleVec(1.0F, 1.2968F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.scaleVec(1.0F, 1.3176F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.scaleVec(1.0F, 1.2353F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.scaleVec(1.0F, 1.0824F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(17.1809F, -0.1263F, 0.7495F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(9.9619F, -0.0124F, -0.0079F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(8.2201F, 1.9881F, 0.0045F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(6.2717F, 6.8213F, 0.0101F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(4.3206F, 10.4897F, -0.0058F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(3.7022F, 0.4394F, -0.0031F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-0.0548F, -0.0542F, -0.0012F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.2789F, -0.9378F, -4.8926F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.posVec(0.4428F, -0.0385F, -1.3554F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.posVec(0.0001F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(48.7596F, -11.288F, -0.0247F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(49.1237F, -3.3023F, -0.0236F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(50.4105F, 7.4686F, -0.0113F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(53.7726F, 10.8231F, -0.0041F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(49.9853F, 10.6059F, -1.5788F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(23.9336F, 7.8632F, -10.0765F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(5.3697F, 2.7715F, -5.0204F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(6.0853F, -0.0119F, -0.0185F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(0.0284F, -0.0129F, -0.0178F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(4.226F, -5.4983F, 15.3548F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.posVec(3.5585F, -3.4845F, 13.1056F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.posVec(2.5738F, -0.9281F, 6.3431F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(1.7255F, -0.1375F, -2.7246F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.posVec(-1.7698F, 3.6695F, -4.5469F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.posVec(-0.7675F, -0.0926F, -2.1107F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.posVec(-0.0001F, 0.0F, -0.0004F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static AnimationDefinition buildATTACK_COMBO_END() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(1.1333F);
        addATTACK_COMBO_END_10(builder);
        addATTACK_COMBO_END_11(builder);
        return builder.build();
    }

    private static void addATTACK_SWIPE_12(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(5.95F, 12.92F, -7.02F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(10.2083F, 11.1285F, -12.604F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.35F, KeyframeAnimations.degreeVec(4.4027F, 16.8088F, -15.8075F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.65F, KeyframeAnimations.degreeVec(-21.5224F, 30.3699F, -25.549F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-28.597F, 35.7471F, -28.6463F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.15F, KeyframeAnimations.degreeVec(-38.1525F, 39.9962F, -30.933F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(-24.739F, 16.884F, -16.3596F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(12.1186F, -3.988F, -11.7512F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.35F, KeyframeAnimations.degreeVec(33.2211F, -9.0805F, -11.8113F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(39.3816F, -12.6373F, -11.8709F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.degreeVec(32.7903F, -34.3239F, -19.5746F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(49.6702F, -46.6493F, -36.9765F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.55F, KeyframeAnimations.degreeVec(55.7595F, -61.2496F, -51.0486F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(55.7117F, -62.2392F, -51.6867F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(46.4831F, -51.6308F, -41.6454F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(24.138F, -25.7301F, -17.505F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.85F, KeyframeAnimations.degreeVec(18.7669F, -21.3265F, -11.8758F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(1.307F, -16.0797F, 4.7295F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.05F, KeyframeAnimations.degreeVec(-4.3483F, -11.0994F, 11.2583F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.degreeVec(-5.4724F, 1.1288F, 6.496F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.35F, KeyframeAnimations.degreeVec(-5.8381F, 0.0381F, 0.1718F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-2.0342F, 5.2881F, 1.0565F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.posVec(-1.7886F, 0.8268F, -3.1868F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.posVec(-10.4113F, 5.1179F, -20.1441F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.95F, KeyframeAnimations.posVec(-13.0177F, 6.4414F, -25.4801F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.15F, KeyframeAnimations.posVec(-11.1424F, 5.9513F, -23.507F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.posVec(-7.1429F, 1.8699F, -21.8653F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.25F, KeyframeAnimations.posVec(-4.5032F, 1.3437F, -17.8703F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.posVec(-3.0424F, 5.2398F, -6.1764F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.posVec(-3.4723F, 4.7543F, -0.3113F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.posVec(-12.6715F, 2.9565F, 7.8156F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.55F, KeyframeAnimations.posVec(-13.1727F, 1.4966F, 13.7362F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.posVec(-8.3379F, 1.1218F, 10.7063F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.85F, KeyframeAnimations.posVec(1.5911F, 4.5271F, 3.0126F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.posVec(6.5766F, 1.007F, 1.2092F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.05F, KeyframeAnimations.posVec(11.7766F, 2.1602F, 0.2389F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.posVec(10.4956F, 2.0607F, 0.156F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.posVec(0.4683F, -2.2704F, 0.1109F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("spine", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(6.29F, 27.92F, 7.99F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(21.5226F, -27.2925F, -1.4576F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.35F, KeyframeAnimations.degreeVec(28.095F, -9.5618F, 3.7406F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.65F, KeyframeAnimations.degreeVec(48.2799F, 45.2889F, 19.8218F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.75F, KeyframeAnimations.degreeVec(52.8354F, 58.0F, 23.5485F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(54.2387F, 62.4847F, 24.8634F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(55.9244F, 69.018F, 26.7786F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.15F, KeyframeAnimations.degreeVec(58.1175F, 71.7916F, 27.5576F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(62.2579F, 62.1873F, 20.335F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(57.6853F, 45.4501F, 13.1289F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.35F, KeyframeAnimations.degreeVec(31.3838F, 24.3203F, 7.3715F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(25.2757F, 15.1637F, 4.7657F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.degreeVec(36.6705F, -32.9692F, -11.51F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(38.3403F, -37.9016F, -13.119F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(27.3264F, -31.5474F, -7.1918F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(-1.8052F, -8.6149F, 8.4856F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.85F, KeyframeAnimations.degreeVec(-6.3496F, -0.1201F, 10.9311F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.95F, KeyframeAnimations.degreeVec(-3.5003F, 17.1177F, 6.0107F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-1.0175F, 26.5379F, 1.7472F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.05F, KeyframeAnimations.degreeVec(-0.1105F, 29.4003F, 0.1896F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(-0.0001F, 28.0803F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.degreeVec(-0.0001F, 18.4755F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(0.0F, 2.5236F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.35F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-3.18F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(-0.8583F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-4.7381F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.degreeVec(-0.6565F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.03F, 0.09F, 1.89F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.posVec(0.0F, 0.0002F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.posVec(0.0F, 0.03F, 0.3733F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.posVec(0.0F, 0.0948F, 2.0646F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.posVec(0.0F, 0.0002F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(23.36F, -2.66F, -15.55F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(-53.0848F, 22.3066F, 30.6202F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-39.1789F, 20.1384F, 30.629F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.55F, KeyframeAnimations.degreeVec(17.1772F, 10.9834F, 23.9163F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(27.7289F, 9.2057F, 22.4243F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(33.9886F, 8.1794F, 21.5547F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.85F, KeyframeAnimations.degreeVec(35.818F, 8.2035F, 23.4719F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(36.4386F, 8.8743F, 31.4706F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(37.0103F, 9.5027F, 39.4998F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.15F, KeyframeAnimations.degreeVec(37.7357F, 10.6975F, 49.8502F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(37.3206F, 18.3085F, 53.5448F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(32.4586F, 58.8351F, 58.2419F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(26.8516F, 84.7777F, 59.0673F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.35F, KeyframeAnimations.degreeVec(-157.1418F, 76.5871F, -106.9127F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-163.1119F, 63.3574F, -100.8101F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.degreeVec(-188.018F, 71.4936F, -60.3255F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(-138.3453F, 61.9673F, -18.4286F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(-38.5035F, 23.5453F, 16.0653F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(-7.264F, 17.3247F, 16.7102F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(9.0356F, 14.1182F, 17.009F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(17.7189F, 11.084F, 17.2633F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.15F, KeyframeAnimations.degreeVec(16.7091F, 6.3606F, 15.6752F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(1.2567F, 0.307F, 1.2096F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-1.2337F, -4.0251F, 1.6435F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.posVec(1.1287F, 4.7486F, -2.4525F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.posVec(9.3737F, 8.6176F, -0.1439F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.posVec(6.9263F, 12.6742F, 2.9372F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.posVec(3.5751F, 10.2718F, 2.3627F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.posVec(-2.3576F, -1.6256F, -1.7517F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.posVec(-0.1634F, 6.6476F, 6.3887F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.posVec(2.1296F, 7.2184F, -2.4821F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.posVec(6.5342F, 9.0772F, -2.6049F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-23.25F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(12.8736F, -4.4807F, -9.8873F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.85F, KeyframeAnimations.degreeVec(-5.4353F, -4.4806F, -9.8874F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.15F, KeyframeAnimations.degreeVec(-7.3489F, -4.4886F, -9.8243F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(17.0249F, -5.4914F, -1.8981F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(21.5124F, -5.3497F, -0.0896F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(13.5373F, -4.0716F, -1.3185F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.degreeVec(9.0169F, -2.7643F, 20.8685F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(9.162F, -4.4465F, 12.3508F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(9.9698F, -13.8172F, -35.0968F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.65F, KeyframeAnimations.degreeVec(10.2272F, -16.8083F, -50.238F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(10.0326F, -16.2623F, -46.4935F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(9.5854F, -14.9507F, -37.8597F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.95F, KeyframeAnimations.degreeVec(8.1611F, -10.0746F, -10.1768F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(7.7895F, -8.1852F, -2.7863F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(8.1969F, -5.9773F, -0.5363F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(12.4671F, -1.6704F, -0.0501F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.35F, KeyframeAnimations.degreeVec(11.7128F, -1.1156F, -0.0261F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.45F, KeyframeAnimations.degreeVec(1.4474F, -0.0782F, -0.0004F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(4.81F, -7.54F, -1.72F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(10.5164F, -6.7485F, -1.5431F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.65F, KeyframeAnimations.degreeVec(0.4456F, -0.2846F, -0.0654F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.75F, KeyframeAnimations.degreeVec(0.6802F, -0.4369F, -0.0999F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(12.0F, -7.7011F, -1.7606F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(12.0F, -7.7011F, -1.7606F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(1.4262F, -0.9151F, -0.2093F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.15F, KeyframeAnimations.degreeVec(0.1007F, -0.002F, -0.0005F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(12.763F, -0.4218F, -0.0965F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(13.1246F, -8.0847F, -1.8482F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(12.2389F, -8.3171F, -1.9015F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(-4.9182F, -8.3171F, -1.9015F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(-5.8204F, -8.3171F, -1.9016F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(-0.4483F, -8.3171F, -1.9015F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(13.8604F, -8.3174F, -1.9015F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(13.2147F, -8.3174F, -1.9015F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(8.4122F, -7.1429F, -1.633F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.45F, KeyframeAnimations.degreeVec(1.3446F, -1.3422F, -0.3069F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_hand", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(-34.2962F, -5.3674F, -26.5231F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(-2.7439F, -0.4294F, -2.122F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-0.3309F, -0.0515F, -0.2553F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(-0.2586F, 0.0F, 0.0002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.65F, KeyframeAnimations.degreeVec(-6.8512F, 0.0003F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.35F, KeyframeAnimations.degreeVec(-0.0002F, 0.0001F, -0.0004F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_hand", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.55F, KeyframeAnimations.posVec(1.394F, 1.2749F, -0.3909F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.posVec(0.0003F, 0.0002F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.75F, KeyframeAnimations.posVec(0.0001F, 0.0757F, -1.3469F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(5.72F, 6.13F, 52.63F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(17.578F, -15.4107F, 28.8976F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(16.0409F, -13.0035F, 38.9459F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(10.9446F, -5.2334F, 66.3672F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(9.1997F, -2.7782F, 71.6072F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(7.0755F, -0.7239F, 68.939F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(6.2332F, -0.4678F, 61.184F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.05F, KeyframeAnimations.degreeVec(5.5155F, -0.1926F, 51.4186F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(4.5453F, 0.0817F, 35.9943F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(3.0005F, 0.4084F, 0.0978F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(2.9932F, 0.4184F, -7.3356F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(16.9361F, 0.2364F, -23.8585F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.65F, KeyframeAnimations.degreeVec(18.5058F, 0.1908F, -24.4266F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(15.9071F, -0.4738F, -3.6681F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.75F, KeyframeAnimations.degreeVec(9.2569F, -2.2826F, 45.4138F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(8.4924F, -2.8515F, 43.1302F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.95F, KeyframeAnimations.degreeVec(7.7894F, -3.9298F, 27.9918F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.degreeVec(7.5379F, -5.3721F, -9.4138F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(7.0467F, -5.6732F, -19.9216F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.35F, KeyframeAnimations.degreeVec(6.3872F, -5.7435F, -22.4852F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(5.2343F, -4.9333F, -19.2305F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.45F, KeyframeAnimations.degreeVec(0.9446F, -0.9322F, -3.6718F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(3.78F, 1.47F, -59.49F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(18.0382F, 24.8412F, -38.4914F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(16.2625F, 14.3483F, -72.3512F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(15.4615F, 11.3325F, -77.7265F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(13.3489F, 7.8319F, -75.6683F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(11.1636F, 6.5562F, -68.3416F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.05F, KeyframeAnimations.degreeVec(8.8592F, 5.4649F, -58.7325F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(5.9139F, 4.038F, -43.9513F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(-4.8745F, 1.7998F, 1.5995F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.35F, KeyframeAnimations.degreeVec(-15.2808F, 16.7488F, 25.2315F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-20.0247F, 25.4458F, 34.6433F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.65F, KeyframeAnimations.degreeVec(-21.204F, 28.0388F, 36.8091F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(-8.7939F, 20.3497F, 9.2837F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.75F, KeyframeAnimations.degreeVec(20.6746F, 1.4984F, -56.1175F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(19.4133F, 0.3839F, -53.3533F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(16.0253F, -0.4893F, -45.776F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.95F, KeyframeAnimations.degreeVec(11.1622F, -1.1514F, -34.8479F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.degreeVec(-9.2984F, -2.2009F, 10.9732F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(-15.0138F, -2.3097F, 23.758F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.35F, KeyframeAnimations.degreeVec(-16.3785F, -2.292F, 26.895F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(-14.0442F, -1.9833F, 22.9798F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.45F, KeyframeAnimations.degreeVec(-2.6283F, -0.3845F, 4.2449F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(7.76F, 5.57F, -41.67F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(-4.9989F, 5.8058F, -13.7222F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(-5.6861F, 6.1566F, -27.6334F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.55F, KeyframeAnimations.degreeVec(-6.4613F, 6.5308F, -43.6077F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-6.8035F, 6.7001F, -50.8396F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-6.566F, 5.864F, -48.3065F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-5.9124F, 4.7147F, -41.5836F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(-4.3146F, 2.3266F, -27.2835F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(2.1004F, -0.8525F, 2.8615F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(4.9785F, -0.9885F, 11.8097F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.35F, KeyframeAnimations.degreeVec(20.1077F, -0.3709F, 44.5242F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(27.4342F, -0.0287F, 59.0956F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.65F, KeyframeAnimations.degreeVec(29.4503F, 0.1003F, 62.9662F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(19.1251F, 0.1588F, 38.542F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.75F, KeyframeAnimations.degreeVec(-5.3533F, 1.3444F, -19.3641F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(-4.3534F, 4.2358F, -16.7136F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(0.1905F, 9.9093F, -5.0711F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.15F, KeyframeAnimations.degreeVec(16.4385F, 24.637F, 37.217F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.25F, KeyframeAnimations.degreeVec(21.9432F, 29.0183F, 51.5427F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(23.8879F, 30.6309F, 56.5153F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.35F, KeyframeAnimations.degreeVec(24.2109F, 30.7791F, 57.3746F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(20.7582F, 26.4248F, 49.1245F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.45F, KeyframeAnimations.degreeVec(3.8788F, 5.0147F, 9.3317F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-22.4557F, 28.9668F, -64.8058F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(-14.6269F, 10.9822F, -21.7634F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.35F, KeyframeAnimations.degreeVec(-22.1843F, 9.7421F, -27.3352F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.55F, KeyframeAnimations.degreeVec(-39.8837F, 5.9513F, -41.3381F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.95F, KeyframeAnimations.degreeVec(-76.8883F, -3.0906F, -77.4617F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-81.8348F, -4.4984F, -83.1612F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.05F, KeyframeAnimations.degreeVec(-84.6899F, -5.1976F, -88.1062F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(-87.5706F, -7.0233F, -95.4628F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.15F, KeyframeAnimations.degreeVec(-81.265F, -25.2179F, -107.3681F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(-66.7609F, -42.4611F, -111.1257F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(-87.6804F, -37.2687F, -110.9308F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(-97.4999F, -33.4583F, -108.989F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.35F, KeyframeAnimations.degreeVec(-26.1413F, -40.8584F, -81.4914F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(1.5694F, -37.3059F, -53.9147F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.degreeVec(66.8857F, -12.7735F, -47.4408F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(70.4513F, -1.7898F, -49.6647F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(43.3874F, 29.6622F, -49.3874F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.65F, KeyframeAnimations.degreeVec(29.885F, 37.9051F, -47.2528F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(21.086F, 35.4471F, -39.5496F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.95F, KeyframeAnimations.degreeVec(12.3083F, 26.8847F, -27.435F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.degreeVec(3.9716F, 11.3131F, -10.6362F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.35F, KeyframeAnimations.degreeVec(0.7987F, 2.6327F, -2.3749F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.posVec(-1.6828F, 1.222F, -7.9761F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.posVec(-5.9907F, 14.8167F, -27.5064F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.15F, KeyframeAnimations.posVec(-7.7871F, 13.9531F, -24.479F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.posVec(-9.9874F, 12.1614F, -17.4909F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.25F, KeyframeAnimations.posVec(-2.2351F, 11.3174F, -11.2475F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.posVec(1.2548F, 11.0542F, -8.635F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.posVec(-2.6885F, 10.9974F, 5.0867F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.posVec(-6.1583F, 11.825F, 1.8415F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.65F, KeyframeAnimations.posVec(-9.2272F, 9.9757F, 0.9434F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.posVec(-1.3255F, 1.007F, 0.0889F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-47.74F, 11.39F, -2.85F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(-15.6096F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.65F, KeyframeAnimations.degreeVec(-20.2906F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.15F, KeyframeAnimations.degreeVec(-20.8967F, 15.5049F, -3.8826F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(-10.2997F, 14.9616F, -3.745F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(30.2876F, 12.8814F, -3.2179F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(37.4105F, 12.527F, -3.1272F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.35F, KeyframeAnimations.degreeVec(36.9132F, 14.1095F, -3.4092F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(18.0826F, 15.0724F, -3.6192F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.degreeVec(-24.7535F, 15.507F, -3.875F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(-22.1036F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.55F, KeyframeAnimations.degreeVec(6.2771F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(7.5903F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.65F, KeyframeAnimations.degreeVec(-2.2083F, 15.5063F, -3.883F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(-21.0508F, 11.6822F, -2.9254F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.05F, KeyframeAnimations.degreeVec(-25.4114F, 8.1508F, -2.0413F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.degreeVec(-23.591F, 4.5381F, -1.1365F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.35F, KeyframeAnimations.degreeVec(-14.8896F, 1.0524F, -0.2635F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.45F, KeyframeAnimations.degreeVec(-1.6299F, 0.0709F, -0.0178F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(12.7228F, 1.2342F, 1.5494F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0777F, 0.0123F, 0.0152F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.15F, KeyframeAnimations.degreeVec(0.0024F, 0.0001F, -0.0003F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(1.4161F, 0.2356F, 0.2958F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-12.1894F, 1.2711F, 1.5957F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.degreeVec(10.472F, 1.3719F, 1.7225F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(14.1416F, 1.3719F, 1.7225F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(14.1416F, 1.3719F, -0.0605F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.35F, KeyframeAnimations.degreeVec(14.1416F, 1.3719F, -5.0374F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(12.142F, 1.1779F, -4.3275F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.45F, KeyframeAnimations.degreeVec(2.2814F, 0.2215F, -0.8126F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-2.1474F, 1.0545F, 9.6663F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-11.7448F, 20.2185F, -5.5182F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(-1.8093F, 3.0591F, -1.1193F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-0.1077F, 0.1862F, -0.1853F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(-0.6371F, 1.0162F, 0.467F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(-2.3449F, 3.9547F, 0.5001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-13.0972F, 22.2368F, 0.1786F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.degreeVec(-1.8597F, 3.1574F, -0.0163F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(0.0371F, -0.0421F, -0.0257F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(-0.8697F, 0.7004F, 1.0705F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(-9.7019F, 8.0015F, 11.6231F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.95F, KeyframeAnimations.degreeVec(-29.828F, 24.6487F, 35.6526F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-33.9173F, 28.0788F, 40.5666F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.05F, KeyframeAnimations.degreeVec(-34.0714F, 28.222F, 40.6568F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(-32.5892F, 27.1301F, 37.4722F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.25F, KeyframeAnimations.degreeVec(-12.7613F, 11.4247F, -5.3255F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(-9.1545F, 7.9914F, -13.1369F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.35F, KeyframeAnimations.degreeVec(-5.6253F, 2.9855F, -20.7205F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(-6.2919F, 1.7341F, -19.1582F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.45F, KeyframeAnimations.degreeVec(-9.6439F, 0.8325F, -11.4367F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-3.24F, 1.49F, -8.61F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(10.6368F, -13.9154F, 29.0413F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(1.4322F, -1.8807F, 3.9113F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.01F, -0.0007F, -0.0374F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(0.455F, -0.6274F, 1.511F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(1.074F, -1.4784F, 3.5669F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(7.4275F, -9.9714F, 22.6581F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.degreeVec(1.0488F, -1.4363F, 3.2298F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(-0.0158F, -0.0022F, 0.022F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(-0.4697F, -0.1116F, -0.8743F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(-5.0239F, -1.1367F, -9.1348F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.95F, KeyframeAnimations.degreeVec(-15.4404F, -3.5018F, -28.1F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-17.5354F, -3.978F, -32.0111F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(-16.7285F, -3.7981F, -30.4406F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.15F, KeyframeAnimations.degreeVec(-12.5554F, -2.8518F, -22.9599F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(-2.166F, -0.4999F, -4.0265F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.35F, KeyframeAnimations.degreeVec(0.0085F, -0.0026F, -0.04F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(4.73F, -2.0F, -10.58F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(-15.3894F, 2.9223F, 26.6265F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(-2.2595F, 0.6196F, 3.8034F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-0.1871F, 0.1072F, 0.2284F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(-0.6491F, -0.3459F, 1.3271F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(-1.4852F, -0.4296F, 3.1121F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-10.8048F, -0.8211F, 20.4581F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.degreeVec(-1.5553F, -0.1118F, 2.9535F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(-0.015F, 0.0009F, -0.0026F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(0.196F, 0.0029F, -1.1842F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.75F, KeyframeAnimations.degreeVec(1.2235F, -0.0009F, -7.7877F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.95F, KeyframeAnimations.degreeVec(6.081F, -0.0035F, -38.8223F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(6.926F, 0.0028F, -44.1285F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.05F, KeyframeAnimations.degreeVec(6.9574F, 0.0042F, -44.3133F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(5.896F, -0.0011F, -37.5559F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(0.8655F, 0.0017F, -5.5138F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.35F, KeyframeAnimations.degreeVec(0.0028F, 0.0018F, -0.0634F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.85F, -36.67F, -6.77F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(-40.302F, 34.0354F, -0.7038F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(-31.7733F, 24.9538F, -1.9705F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(-22.5321F, 10.8128F, -3.4155F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-21.7484F, -1.8515F, -2.0701F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-28.1674F, -15.9612F, 6.5615F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(-37.9851F, -26.8474F, 15.6104F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.15F, KeyframeAnimations.degreeVec(-42.0867F, -28.1374F, 16.7883F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(-47.2751F, -26.4534F, 16.5324F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(-57.874F, -17.2039F, 13.5463F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(-59.193F, -11.364F, 9.8455F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.35F, KeyframeAnimations.degreeVec(-44.914F, 5.1853F, -4.5689F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-41.7897F, 9.1782F, -0.207F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(-35.6674F, 17.243F, 18.6248F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(-36.4103F, 12.339F, 12.0007F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(-21.9684F, 8.6241F, -1.0329F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.85F, KeyframeAnimations.degreeVec(-17.7954F, 6.6178F, -1.8013F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.95F, KeyframeAnimations.degreeVec(-13.7987F, 2.0654F, 1.5107F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-9.7285F, 0.2575F, 0.0737F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.15F, KeyframeAnimations.degreeVec(-0.4576F, -2.2297F, -6.4114F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.degreeVec(1.9793F, -2.6637F, -6.2284F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(10.9076F, -3.1708F, 6.4974F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.35F, KeyframeAnimations.degreeVec(11.6479F, -2.9877F, 8.8397F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.45F, KeyframeAnimations.degreeVec(1.4392F, -0.3692F, 1.0911F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -0.0002F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-1.59F, 3.81F, 0.7F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.posVec(-9.2331F, 13.7356F, -4.0147F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.15F, KeyframeAnimations.posVec(-9.2683F, 13.74F, -4.0307F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.25F, KeyframeAnimations.posVec(-0.4187F, 15.4132F, 5.5698F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.posVec(0.6299F, 15.6428F, 6.7983F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.posVec(-3.5867F, 13.0904F, 1.0475F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.posVec(-1.6145F, 7.6571F, -3.537F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.posVec(1.1097F, -0.454F, 0.5687F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.25F, KeyframeAnimations.posVec(0.984F, 0.338F, 1.5677F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.85F, 1.67F, 4.59F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.65F, KeyframeAnimations.degreeVec(-17.592F, 3.6267F, 6.6271F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.15F, KeyframeAnimations.degreeVec(-18.9575F, 5.9345F, 6.724F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(-15.8225F, 4.932F, 5.7122F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.25F, KeyframeAnimations.degreeVec(-3.6081F, 1.1726F, 1.808F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(-1.618F, 0.5124F, 1.1234F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-17.4979F, 2.743F, 5.936F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.degreeVec(12.5717F, 0.4471F, 0.9722F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(16.8539F, 0.0637F, 0.1387F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(1.7844F, 0.0647F, 0.1337F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-15.3725F, 1.3488F, 2.8878F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.25F, KeyframeAnimations.degreeVec(-21.1259F, 2.3845F, 5.0371F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(-19.327F, 2.1926F, 4.6184F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.35F, KeyframeAnimations.degreeVec(-0.308F, 0.0586F, 0.1195F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static void addATTACK_SWIPE_13(AnimationDefinition.Builder builder) {
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.posVec(0.0F, -4.5793F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.posVec(0.0F, -4.9926F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.posVec(0.0F, -6.8621F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.posVec(0.0F, -4.5793F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.15F, KeyframeAnimations.scaleVec(1.0F, 0.6703F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.scaleVec(1.0F, 0.6788F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.scaleVec(1.0F, 0.7301F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.scaleVec(1.0F, 0.8061F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.scaleVec(1.0F, 0.9138F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.scaleVec(1.0F, 0.958F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.65F, KeyframeAnimations.scaleVec(1.0F, 0.9886F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.scaleVec(1.0F, 0.9986F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.35F, KeyframeAnimations.scaleVec(1.0F, 0.7866F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.scaleVec(1.0F, 0.6634F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.scaleVec(1.0F, 0.8517F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.55F, KeyframeAnimations.scaleVec(1.0F, 0.9846F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.65F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.85F, KeyframeAnimations.scaleVec(1.0F, 0.9761F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.scaleVec(1.0F, 0.9996F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("center_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.15F, KeyframeAnimations.scaleVec(1.0F, 0.6703F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.scaleVec(1.0F, 0.6788F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.scaleVec(1.0F, 0.7301F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.scaleVec(1.0F, 0.8061F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.scaleVec(1.0F, 0.9138F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.scaleVec(1.0F, 0.958F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.65F, KeyframeAnimations.scaleVec(1.0F, 0.9886F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.scaleVec(1.0F, 0.9986F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.35F, KeyframeAnimations.scaleVec(1.0F, 0.7866F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.scaleVec(1.0F, 0.6634F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.scaleVec(1.0F, 0.8517F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.55F, KeyframeAnimations.scaleVec(1.0F, 0.9846F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.65F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.85F, KeyframeAnimations.scaleVec(1.0F, 0.9761F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.scaleVec(1.0F, 0.9996F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.15F, KeyframeAnimations.scaleVec(1.0F, 0.6703F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.scaleVec(1.0F, 0.6788F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.scaleVec(1.0F, 0.7301F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.scaleVec(1.0F, 0.8061F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.scaleVec(1.0F, 0.9138F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.scaleVec(1.0F, 0.958F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.65F, KeyframeAnimations.scaleVec(1.0F, 0.9886F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.scaleVec(1.0F, 0.9986F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.35F, KeyframeAnimations.scaleVec(1.0F, 0.7866F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.scaleVec(1.0F, 0.6635F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.scaleVec(1.0F, 0.8517F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.55F, KeyframeAnimations.scaleVec(1.0F, 0.9845F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.65F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.85F, KeyframeAnimations.scaleVec(1.0F, 0.9761F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.scaleVec(1.0F, 0.9996F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(4.14F, 8.34F, -0.01F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(12.9443F, -0.3086F, 4.8184F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(7.7596F, 12.6933F, 3.9719F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(2.3791F, 33.9694F, 2.5685F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.05F, KeyframeAnimations.degreeVec(0.8421F, 64.0381F, 0.5675F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(0.8524F, 71.4639F, 0.0761F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(3.6204F, 72.5193F, -0.0036F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.35F, KeyframeAnimations.degreeVec(5.8837F, 30.9228F, -0.0187F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(7.8566F, -40.7206F, -0.0433F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.degreeVec(8.539F, -68.989F, -0.0991F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(9.0476F, -82.2013F, -0.3381F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.55F, KeyframeAnimations.degreeVec(13.0289F, -82.4816F, -4.429F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(30.7274F, -81.8377F, -25.2053F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(33.9904F, -81.0028F, -33.8986F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(32.4689F, -81.1319F, -32.6668F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.95F, KeyframeAnimations.degreeVec(1.3736F, -59.4312F, -2.4539F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-7.55F, -39.8934F, 5.7647F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.05F, KeyframeAnimations.degreeVec(-17.5114F, -8.2437F, 14.9938F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(-17.3588F, -4.1061F, 15.0191F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.degreeVec(-2.6673F, -0.0924F, 1.3925F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(0.0159F, 0.015F, 0.0525F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.45F, -0.07F, -1.52F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.posVec(-0.7827F, -2.2895F, -9.5942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.posVec(-1.3063F, -0.0787F, -8.5617F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.posVec(2.1887F, -0.2279F, -9.8678F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.posVec(9.6108F, -0.2746F, -8.9067F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.posVec(6.342F, -0.1042F, -10.2002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.95F, KeyframeAnimations.posVec(7.0858F, 1.0432F, -5.0915F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.posVec(8.8305F, 2.9946F, 3.4006F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.05F, KeyframeAnimations.posVec(9.5437F, 3.5282F, 5.9214F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.posVec(7.1344F, 2.5948F, 4.6619F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.posVec(1.0961F, 0.5018F, 0.9265F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(12.98F, 5.32F, -8.39F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(71.6859F, 8.4358F, -3.3121F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(47.2546F, 36.6376F, -13.2782F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(40.0176F, 41.1684F, -14.8445F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(22.6027F, 41.5437F, -14.7782F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.15F, KeyframeAnimations.degreeVec(20.3402F, 41.5582F, -12.8925F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(20.6938F, 41.668F, -3.0646F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(20.6368F, 42.2932F, 0.0136F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.35F, KeyframeAnimations.degreeVec(2.6691F, 30.9527F, -2.4639F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-2.4825F, 13.8188F, -4.5932F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.degreeVec(14.3321F, -51.8259F, -25.1975F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(64.245F, -71.8773F, -84.8343F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.55F, KeyframeAnimations.degreeVec(50.8366F, -67.3187F, -70.992F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(43.191F, -62.3489F, -61.6616F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.65F, KeyframeAnimations.degreeVec(44.5172F, -57.9899F, -57.2422F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(48.4317F, -45.6709F, -45.091F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(49.9672F, -29.1439F, -28.8181F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(18.7483F, -7.2079F, -6.0615F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.95F, KeyframeAnimations.degreeVec(0.3973F, -0.1622F, 6.8703F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0457F, -0.025F, 14.1983F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.05F, KeyframeAnimations.degreeVec(0.0453F, -0.0254F, 16.0382F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(0.0454F, -0.0253F, 15.5121F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.degreeVec(0.0485F, -0.0219F, 0.3529F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(0.0486F, -0.0219F, 0.0923F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-1.68F, 2.52F, -3.86F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.posVec(-1.5574F, -0.8177F, -0.8179F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.posVec(-10.8577F, 3.0854F, -24.9412F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.posVec(-12.3785F, 3.7155F, -28.9678F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.15F, KeyframeAnimations.posVec(-10.961F, 3.1895F, -26.6959F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.posVec(-7.6136F, -0.7481F, -19.6571F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.posVec(-6.7084F, -1.3355F, -17.4301F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.35F, KeyframeAnimations.posVec(-3.152F, -0.0635F, -12.813F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.posVec(-3.8995F, -0.0824F, -10.3515F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.45F, KeyframeAnimations.posVec(-8.77F, 1.3249F, 2.2406F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.posVec(-18.3995F, 2.6982F, 20.0431F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.posVec(-20.8323F, 0.7491F, 27.4866F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.posVec(-15.6977F, 1.4658F, 19.8397F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.85F, KeyframeAnimations.posVec(-4.5405F, 2.8025F, 4.6273F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.95F, KeyframeAnimations.posVec(3.0378F, 0.0572F, 0.0353F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.05F, KeyframeAnimations.posVec(6.4384F, -0.1578F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.posVec(0.6262F, 0.5448F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static AnimationDefinition buildATTACK_SWIPE() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(2.5F);
        addATTACK_SWIPE_12(builder);
        addATTACK_SWIPE_13(builder);
        return builder.build();
    }

    private static void addCHARGE_14(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0002F, 0.0002F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-5.5063F, -4.8816F, 1.8691F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-5.9551F, -8.2255F, 0.1943F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-7.773F, -13.834F, 1.0789F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(-36.4241F, -41.0603F, 27.4931F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-40.1846F, -44.2031F, 29.5126F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-33.8649F, -41.2521F, 19.9414F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(-26.9158F, -36.1776F, 13.6405F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(-6.5546F, -18.4904F, -2.2744F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(7.4252F, -7.6807F, -8.8788F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(11.0145F, -0.5757F, -8.9193F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.degreeVec(10.146F, 14.8303F, -4.23F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4333F, KeyframeAnimations.degreeVec(10.3601F, 20.6976F, 2.3877F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(10.3135F, 20.6756F, 8.1039F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.degreeVec(9.8873F, 18.2946F, 10.7508F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(6.7756F, 14.2578F, 9.7103F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(7.7973F, -4.4665F, -2.7651F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(8.7201F, -11.5091F, -4.3763F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(11.0143F, -0.5754F, -8.9191F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0001F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.posVec(0.2313F, 1.0876F, 0.2606F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.posVec(0.6932F, 4.1449F, 0.5101F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.posVec(-0.1451F, 0.0971F, -0.188F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.posVec(-0.092F, 0.5285F, -0.1602F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.posVec(0.1096F, -1.3822F, -0.1097F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.posVec(0.0007F, 1.3932F, -0.1271F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(-0.1451F, 0.097F, -0.188F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("spine", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0002F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(3.4572F, -1.4274F, 0.1006F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(8.4025F, -2.5937F, 0.1448F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(34.956F, -8.7808F, 0.467F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(29.1892F, -19.2808F, 3.4981F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(-9.9718F, -36.744F, 11.9526F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-20.2107F, -47.7425F, 14.2872F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-24.0486F, -60.3713F, 15.1925F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-24.5446F, -63.8795F, 15.3131F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(-19.8727F, -55.1092F, 13.4991F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(-1.798F, -28.5184F, 6.4308F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(11.6076F, -19.9907F, 1.1118F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(17.1686F, -23.1554F, -1.1405F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.degreeVec(21.2523F, -47.3027F, -4.6352F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(27.4289F, -70.8653F, -4.306F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(30.051F, -78.1502F, -3.462F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(27.5815F, -68.7032F, -2.2939F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(14.9245F, -20.1525F, 1.0512F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(14.2454F, -17.4779F, 1.2092F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(15.3716F, -19.4283F, 0.4151F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(17.7223F, -24.6754F, -1.2818F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(19.756F, -32.0501F, -2.8526F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-4.9915F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0002F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, 0.095F, 2.1751F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-0.9037F, 4.6021F, 0.119F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(-3.5565F, 11.6725F, 0.7174F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-22.5418F, 8.5323F, 2.9653F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(-84.788F, -10.6889F, -2.8623F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-88.283F, -11.5597F, -3.2517F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-61.6467F, 0.7289F, 5.2364F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-59.9864F, 1.4941F, 7.9768F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(-65.7606F, 0.77F, 21.2907F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-67.7804F, 0.5165F, 25.0917F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(-34.1348F, 12.5869F, 24.9381F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(-34.9961F, 22.9563F, 26.1178F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(-37.0432F, 24.767F, 27.0068F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(-56.1681F, 22.7878F, 28.9088F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.degreeVec(-64.8215F, 18.1727F, 24.7025F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-79.5511F, 8.1015F, 4.2206F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(-83.3709F, 3.2194F, -3.2775F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(-83.412F, -1.4605F, -3.3691F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.degreeVec(-78.8033F, 2.1291F, 2.3105F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(-51.8924F, 18.5434F, 20.4286F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(-49.6816F, 23.1662F, 27.2679F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(-56.1681F, 22.7889F, 28.9094F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0001F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.posVec(0.1733F, -0.0798F, -2.4713F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.posVec(1.6196F, -1.9091F, -13.3335F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.posVec(1.1341F, -4.3904F, -15.3078F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.posVec(0.3126F, -7.8328F, -13.7933F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.posVec(-1.1082F, -13.1315F, -8.2851F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.posVec(-1.5502F, -8.7516F, -5.9104F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.posVec(-1.783F, 2.512F, -3.5357F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.posVec(-0.0615F, 0.1845F, -1.318F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.posVec(-1.1941F, -0.342F, -3.3764F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(-1.7923F, 3.764F, -3.0121F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0011F, 0.0F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(2.8952F, -1.3044F, -0.4948F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(18.7288F, -3.7062F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-17.6579F, -3.7061F, -1.4056F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-54.5494F, -3.7061F, -1.4056F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-50.0783F, -3.7061F, -1.4056F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(-38.4867F, -3.7061F, -1.4056F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-32.2449F, -3.7061F, -1.4056F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(-38.5637F, -5.2288F, -2.9511F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(-31.1233F, -11.9289F, -9.7522F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(-21.9927F, -13.4517F, -11.298F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-0.366F, -9.063F, -10.9018F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(15.8224F, -4.4807F, -9.8873F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(1.0708F, -3.706F, -1.4053F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(-3.1821F, -3.706F, -1.4053F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.degreeVec(11.6343F, -3.706F, -1.4053F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(-1.4778F, -3.9106F, -2.6838F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(2.8928F, -4.7655F, -8.6822F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(15.8234F, -4.4806F, -9.8871F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0003F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(12.5972F, -8.0835F, -1.8485F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(12.9599F, -8.3174F, -1.9015F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0002F, 0.0001F), AnimationChannel.Interpolations.LINEAR)
}));
        builder.addAnimation("right_hand", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0003F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-1.3363F, -0.1529F, -0.9818F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(-24.2918F, -3.6798F, -21.2174F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(-37.0414F, -5.7971F, -28.6444F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.degreeVec(-32.9052F, -6.7338F, -27.3627F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-14.7001F, -8.5173F, -19.7539F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(-10.5639F, -9.2488F, -15.1795F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(-24.915F, -9.5486F, -13.0837F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.degreeVec(-30.8006F, -9.7938F, -11.2641F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.degreeVec(-22.3166F, -10.1356F, -8.5479F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(-6.2443F, -7.7388F, -14.2172F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(-24.9996F, -5.3423F, -22.7599F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(-35.7052F, -5.6801F, -27.7575F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(-37.0398F, -5.7967F, -28.6445F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_hand", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0002F, -0.0005F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.posVec(1.2601F, 5.8231F, 5.5053F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.posVec(-0.0001F, 0.0001F, 0.0002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.posVec(1.9068F, 1.8214F, -0.5053F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.posVec(6.3706F, 9.3735F, -1.388F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.posVec(4.726F, 6.6987F, 3.4931F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.posVec(4.3346F, 8.0864F, -0.3901F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.posVec(4.3966F, 6.471F, 4.3714F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(6.5287F, 9.9351F, -1.5271F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0001F, -0.0016F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(1.8374F, -1.6442F, 2.875F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(17.8131F, -15.7194F, 27.3243F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(17.7975F, -15.7527F, 27.4204F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.012F, 0.0177F, 0.0279F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(1.3872F, 2.057F, -2.4658F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(15.7644F, 22.7812F, -28.4498F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2333F, KeyframeAnimations.degreeVec(18.2084F, 26.3042F, -32.7639F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0041F, -0.0278F, 0.0179F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(-4.7439F, 5.6556F, -10.6086F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(-4.8456F, 5.7269F, -10.7639F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0001F, -0.0002F, 0.0006F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-3.8267F, 1.3779F, -0.1942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-35.8318F, 12.954F, -3.852F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-36.0802F, 13.1165F, -8.274F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(-26.4482F, 10.5788F, -32.9631F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(-6.3424F, 6.3191F, -71.3866F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(5.7419F, 6.2856F, -78.7602F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(19.2514F, 16.8189F, -81.1069F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(21.7313F, 19.6161F, -81.7314F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(18.4638F, 17.9291F, -73.2593F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(0.647F, 10.5069F, -34.3738F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(-12.6923F, 11.2542F, -20.3767F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(-25.7962F, 29.8271F, -18.5869F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-23.1339F, 28.9495F, -16.9082F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(-0.8588F, 5.0956F, -17.2577F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.degreeVec(4.6423F, -2.7588F, -23.2963F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(5.3017F, -4.6863F, -26.7915F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(0.8906F, -0.8737F, -25.8472F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(-12.6923F, 11.2543F, -20.3775F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0001F, 0.0001F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.posVec(-0.6383F, -0.1569F, 3.5506F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.posVec(-5.7268F, 9.8792F, 2.2649F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.posVec(-4.9344F, 8.2096F, 1.4829F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.posVec(-1.3917F, 0.3989F, -4.4876F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.posVec(-0.6428F, -7.0061F, -1.844F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.posVec(-0.0949F, -6.0501F, 4.158F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.posVec(-0.5004F, -2.2072F, 2.071F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.posVec(-1.2755F, -0.3479F, -4.1976F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(-1.1382F, -1.3308F, -4.5107F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0004F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(-3.6699F, 10.0489F, -2.5164F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(-9.0653F, 11.7745F, -2.9485F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-27.5764F, 14.9459F, -3.7428F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-31.596F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(-24.0487F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-31.4103F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(-29.1413F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-17.3965F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-6.8859F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(11.8698F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(13.1871F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.degreeVec(0.6128F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-0.8839F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(7.5736F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(29.3229F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(27.0158F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(10.0803F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0007F, -0.0001F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(13.7466F, 1.3333F, 1.674F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(13.5517F, 1.3719F, 1.7222F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2333F, KeyframeAnimations.degreeVec(4.232F, 2.9431F, 1.3385F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3667F, KeyframeAnimations.degreeVec(-16.9354F, 21.006F, -3.0753F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-18.4498F, 22.5779F, -3.4599F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.degreeVec(-8.6569F, 16.2038F, -1.9025F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(11.3003F, 3.2208F, 1.2707F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(14.1416F, 1.3723F, 1.7222F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(8.7649F, 1.3723F, 1.7222F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0161F, -0.033F, -0.0088F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-1.4909F, 2.5153F, -0.7001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(-12.9446F, 22.3298F, -5.9909F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-14.4489F, 24.8869F, -6.6683F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(1.2363F, -1.5354F, 3.3192F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(10.3435F, -13.4589F, 28.1989F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(11.5072F, -15.039F, 31.3647F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0008F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-1.8373F, 0.3412F, 3.1845F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(-15.8015F, 2.9305F, 27.2367F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-17.6412F, 3.2752F, 30.4177F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0009F, -0.001F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-0.0088F, 2.7274F, -0.6717F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(-0.2403F, 14.1577F, -3.4886F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(-5.3771F, 16.3861F, -4.0383F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(-14.789F, 18.3005F, -4.5098F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-19.8461F, 19.1112F, -4.7099F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-24.6901F, 22.5014F, -5.1819F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(-11.7536F, 27.85F, -4.019F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(1.1944F, 30.5632F, -6.5092F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(7.2546F, 35.3905F, -7.9077F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(8.538F, 40.8877F, -5.0189F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(7.6733F, 46.9737F, 3.6456F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(11.8617F, 54.3723F, 14.2844F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(28.8311F, 64.102F, 42.6918F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(27.1599F, 63.477F, 41.8965F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(6.0579F, 51.2949F, 15.7253F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(-10.0744F, 40.0944F, 4.6963F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(-22.0305F, 36.5406F, 2.3033F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-37.6517F, 36.0096F, -0.3846F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(-43.8985F, 36.7788F, -0.2761F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.degreeVec(-37.1441F, 36.2034F, 3.7899F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(-29.4595F, 36.339F, 13.0192F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.degreeVec(-35.7715F, 40.9266F, 7.1137F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(-35.1994F, 41.8082F, 5.1233F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.degreeVec(-32.5169F, 41.8087F, 12.6235F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(-30.6935F, 35.3546F, 17.6715F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(-32.3904F, 34.7106F, 12.979F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(-35.6729F, 36.0054F, 4.7944F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(-39.5451F, 36.0798F, -0.2163F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(-42.7615F, 36.2797F, -1.5885F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(-43.8974F, 36.7785F, -0.2749F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, 0.0002F, -0.0003F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.posVec(2.7931F, 2.8205F, 1.0694F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.posVec(3.8951F, 9.3148F, -3.9679F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.posVec(3.7783F, 9.4606F, -7.8036F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.posVec(4.4451F, 5.2324F, -10.5622F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.posVec(4.6085F, 5.2912F, -2.2864F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.posVec(1.4332F, 4.2397F, 1.465F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(2.1863F, 3.3444F, 2.5047F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static void addCHARGE_15(AnimationDefinition.Builder builder) {
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0108F, -0.0153F, -0.0022F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(-2.4749F, 0.3065F, 0.69F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-21.8756F, 2.687F, 5.8139F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(-23.9412F, 2.9989F, 6.4729F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.degreeVec(-19.4978F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(-24.4638F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.degreeVec(-19.4978F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(-23.967F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(0.0F, -2.4562F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_eye", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -0.0008F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(-0.0444F, 1.1408F, -0.1864F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.1667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.scaleVec(0.9961F, 0.9762F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.scaleVec(0.9683F, 0.8522F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.scaleVec(0.9471F, 0.7957F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.scaleVec(0.9227F, 0.772F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.scaleVec(0.8963F, 0.797F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.scaleVec(0.843F, 0.9558F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.scaleVec(0.7807F, 1.2619F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.scaleVec(0.7697F, 1.3277F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.scaleVec(0.7658F, 1.3526F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.scaleVec(0.7747F, 1.3265F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.scaleVec(0.7986F, 1.2567F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.scaleVec(0.8146F, 1.2097F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.scaleVec(0.8327F, 1.1568F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.scaleVec(0.9331F, 0.8632F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.scaleVec(0.991F, 0.6936F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.scaleVec(1.0F, 0.6674F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("center_eye", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -0.0008F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(-0.0444F, 1.1408F, -0.1864F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("center_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.1667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.scaleVec(0.9961F, 0.9762F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.scaleVec(0.9683F, 0.8522F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.scaleVec(0.9471F, 0.7957F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.scaleVec(0.9227F, 0.772F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.scaleVec(0.8963F, 0.797F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.scaleVec(0.843F, 0.9558F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.scaleVec(0.7807F, 1.2619F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.scaleVec(0.7697F, 1.3277F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.scaleVec(0.7658F, 1.3526F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.scaleVec(0.7765F, 1.3265F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.scaleVec(0.8027F, 1.2567F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.scaleVec(0.8194F, 1.2097F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.scaleVec(0.8377F, 1.1568F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.scaleVec(0.9361F, 0.8632F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.scaleVec(0.9915F, 0.6936F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.scaleVec(1.0F, 0.6674F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_eye", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -0.0008F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(-0.0444F, 1.1408F, -0.1864F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.1667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.scaleVec(0.9966F, 0.9762F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.scaleVec(0.954F, 0.7957F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.scaleVec(0.9323F, 0.772F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.scaleVec(0.9087F, 0.797F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.scaleVec(0.8593F, 0.9558F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.scaleVec(0.7954F, 1.2619F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.scaleVec(0.7808F, 1.3277F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.scaleVec(0.7714F, 1.3526F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.scaleVec(0.7706F, 1.3265F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.scaleVec(0.7894F, 1.2567F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.scaleVec(0.8043F, 1.2097F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.scaleVec(0.8218F, 1.1568F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.scaleVec(0.9266F, 0.8632F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.scaleVec(0.99F, 0.6936F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.scaleVec(1.0F, 0.6674F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(-0.0683F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(2.2731F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(11.8343F, -4.2907F, 0.0117F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(12.4377F, -15.2081F, 0.0216F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(-3.105F, -17.9963F, 6.3124F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-10.2928F, -17.1108F, 8.7928F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-13.0179F, -14.2225F, 12.1205F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(-9.6322F, -10.7726F, 10.2421F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(9.4669F, -4.4156F, 5.3195F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(14.7631F, -4.2991F, 5.0778F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(47.695F, -4.2505F, 5.0875F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(69.0564F, -4.2511F, 5.0901F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(62.9544F, -4.2604F, 5.0818F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(33.5076F, -4.2529F, 5.0856F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(13.0162F, -4.261F, 5.0847F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(14.8704F, -4.2634F, 5.0838F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.2F, KeyframeAnimations.posVec(-0.0001F, 0.0003F, 0.0002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(0.7226F, -0.6196F, -5.0101F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.posVec(1.1888F, -0.4974F, -4.3866F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.posVec(8.7836F, 4.927F, -13.9441F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.posVec(11.0344F, 11.009F, -18.4077F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.posVec(9.133F, 15.8413F, -19.7457F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.posVec(8.1309F, 13.36F, -19.6961F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.posVec(5.1896F, 2.2874F, -19.6852F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.posVec(3.9236F, -0.4932F, -19.9598F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.posVec(1.0127F, -0.8499F, -19.226F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.posVec(-0.2321F, -3.0249F, -3.0544F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3667F, KeyframeAnimations.posVec(-0.8467F, -3.204F, 5.4325F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4333F, KeyframeAnimations.posVec(-0.9904F, -3.4489F, 6.0909F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.posVec(-0.5323F, -3.5438F, -0.1239F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.posVec(2.7845F, 3.0343F, -36.0778F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.posVec(2.5446F, 2.8407F, -33.8475F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(0.4895F, -1.375F, -14.5497F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0239F, 0.0062F, 0.0043F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(0.8813F, 0.0062F, 0.0044F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(1.5417F, -3.2829F, -0.0041F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(12.4961F, -22.9906F, 0.0184F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(12.634F, -27.934F, -0.5952F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(-1.5145F, -41.801F, -6.4576F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-1.8683F, -42.2886F, -6.7077F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(7.1931F, -36.0093F, -7.3859F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(27.1479F, -22.0484F, -6.2657F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(50.8938F, -8.1647F, -2.4897F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(71.299F, 0.927F, -0.1553F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.degreeVec(76.5878F, 6.4486F, -5.6253F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(72.6572F, 6.319F, -5.4747F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(36.0498F, 4.8196F, -3.8565F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(0.3068F, 3.2736F, -2.159F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(-8.3885F, 2.4428F, -1.2396F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(-6.1716F, 0.9068F, 0.4734F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.degreeVec(3.1688F, -0.2122F, 1.7965F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(18.1886F, -0.606F, 2.3759F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(39.7872F, 0.0445F, 1.8866F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(68.5488F, 2.0687F, -0.0246F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(75.0756F, 3.6627F, -1.5875F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0002F, 0.0001F, -0.0004F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.posVec(0.0343F, 0.622F, 0.4483F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.posVec(0.9053F, 2.208F, 2.3218F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(2.335F, -0.6555F, 3.3872F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.posVec(-2.6991F, 1.1055F, 8.4513F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.posVec(-0.9703F, 0.8639F, 7.8774F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.posVec(-0.0044F, -1.3885F, 6.9099F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.posVec(0.0118F, -1.4957F, 3.3173F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.posVec(0.0937F, -1.5361F, -10.3032F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.posVec(-0.0457F, 1.2246F, -22.7377F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.posVec(-0.0663F, -0.1698F, -27.2509F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.posVec(0.005F, -0.9617F, -2.0434F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.posVec(-0.0022F, -2.1518F, 2.881F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.posVec(-0.0205F, -1.7428F, 6.809F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(0.0116F, -1.4956F, 3.3176F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static AnimationDefinition buildCHARGE() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(1.8667F);
        addCHARGE_14(builder);
        addCHARGE_15(builder);
        return builder.build();
    }

    private static void addCHARGE_LOOP_16(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(11.0145F, -0.5757F, -8.9193F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(10.146F, 14.8303F, -4.23F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(10.3601F, 20.6976F, 2.3877F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(10.3135F, 20.6756F, 8.1039F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(9.8873F, 18.2946F, 10.7508F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(6.7756F, 14.2578F, 9.7103F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(7.7973F, -4.4665F, -2.7651F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(8.7201F, -11.5091F, -4.3763F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(11.0143F, -0.5754F, -8.9191F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.1451F, 0.0971F, -0.188F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.posVec(-0.092F, 0.5285F, -0.1602F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.posVec(0.1096F, -1.3822F, -0.1097F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.posVec(0.0007F, 1.3932F, -0.1271F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.posVec(-0.1451F, 0.097F, -0.188F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("spine", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(19.756F, -32.0501F, -2.8525F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(21.2523F, -47.3027F, -4.6352F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(27.4289F, -70.8653F, -4.306F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(30.051F, -78.1502F, -3.462F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(27.5815F, -68.7032F, -2.2939F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(14.9245F, -20.1525F, 1.0512F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(14.2454F, -17.4779F, 1.2092F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(15.3716F, -19.4283F, 0.4151F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(17.7223F, -24.6754F, -1.2818F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(19.756F, -32.0501F, -2.8526F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-4.9915F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.095F, 2.1751F), AnimationChannel.Interpolations.LINEAR)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-56.1681F, 22.7878F, 28.9088F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-64.8215F, 18.1727F, 24.7025F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(-79.5511F, 8.1015F, 4.2206F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(-83.3709F, 3.2194F, -3.2775F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-83.412F, -1.4605F, -3.3691F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(-78.8033F, 2.1291F, 2.3105F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(-51.8924F, 18.5434F, 20.4286F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(-49.6816F, 23.1662F, 27.2679F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-56.1681F, 22.7889F, 28.9094F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-1.7923F, 3.764F, -3.0119F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.posVec(-0.0615F, 0.1845F, -1.318F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.posVec(-1.1941F, -0.342F, -3.3764F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.posVec(-1.7923F, 3.764F, -3.0121F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(15.8224F, -4.4807F, -9.8873F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(13.0551F, -3.9354F, -6.5887F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(1.0708F, -3.706F, -1.4053F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(-3.1821F, -3.706F, -1.4053F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(11.6343F, -3.706F, -1.4053F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(-1.4778F, -3.9106F, -2.6838F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(2.8928F, -4.7655F, -8.6822F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(15.8234F, -4.4806F, -9.8871F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(12.9599F, -8.3174F, -1.9015F), AnimationChannel.Interpolations.LINEAR)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0002F, 0.0001F), AnimationChannel.Interpolations.LINEAR)
}));
        builder.addAnimation("right_hand", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-37.0414F, -5.7971F, -28.6444F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-32.9052F, -6.7338F, -27.3627F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(-14.7001F, -8.5173F, -19.7539F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(-10.5639F, -9.2488F, -15.1795F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-24.915F, -9.5486F, -13.0837F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-30.8006F, -9.7938F, -11.2641F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(-22.3166F, -10.1356F, -8.5479F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(-6.2443F, -7.7388F, -14.2172F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(-24.9996F, -5.3423F, -22.7599F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(-35.7052F, -5.6801F, -27.7575F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-37.0398F, -5.7967F, -28.6445F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_hand", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(6.5287F, 9.9351F, -1.5273F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.posVec(4.726F, 6.6987F, 3.4931F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(4.3346F, 8.0864F, -0.3901F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.posVec(4.3966F, 6.471F, 4.3714F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.posVec(6.5287F, 9.9351F, -1.5271F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(17.8156F, -15.7263F, 27.3344F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(17.7975F, -15.7527F, 27.4204F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(18.1622F, 26.2439F, -32.677F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(18.2084F, 26.3042F, -32.7639F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-4.7646F, 5.6722F, -10.6384F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-4.8456F, 5.7269F, -10.7639F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-12.6923F, 11.2542F, -20.3767F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(-25.7962F, 29.8271F, -18.5869F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(-23.1339F, 28.9495F, -16.9082F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-0.8588F, 5.0956F, -17.2577F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(4.6423F, -2.7588F, -23.2963F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(5.3017F, -4.6863F, -26.7915F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(0.8906F, -0.8737F, -25.8472F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-12.6923F, 11.2543F, -20.3775F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-1.1382F, -1.3309F, -4.5106F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.posVec(-0.6428F, -7.0061F, -1.844F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(-0.0949F, -6.0501F, 4.158F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.posVec(-0.5004F, -2.2072F, 2.071F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.posVec(-1.2755F, -0.3479F, -4.1976F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.posVec(-1.1382F, -1.3308F, -4.5107F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(10.1792F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(0.6128F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(-0.8839F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(7.5736F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(29.3229F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(27.0158F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(10.0803F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(8.7627F, 1.3719F, 1.7222F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(4.232F, 2.9431F, 1.3385F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-16.9354F, 21.006F, -3.0753F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(-18.4498F, 22.5779F, -3.4599F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-8.6569F, 16.2038F, -1.9025F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(11.3003F, 3.2208F, 1.2707F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(14.1416F, 1.3723F, 1.7222F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(8.7649F, 1.3723F, 1.7222F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-14.4466F, 24.887F, -6.6732F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-14.4489F, 24.8869F, -6.6683F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(11.5094F, -15.0414F, 31.3619F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(11.5072F, -15.039F, 31.3647F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-17.64F, 3.28F, 30.42F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-17.6412F, 3.2752F, 30.4177F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-43.8985F, 36.7788F, -0.2761F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-37.1441F, 36.2034F, 3.7899F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(-29.4595F, 36.339F, 13.0192F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-35.7715F, 40.9266F, 7.1137F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-35.1994F, 41.8082F, 5.1233F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(-32.5169F, 41.8087F, 12.6235F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(-30.6935F, 35.3546F, 17.6715F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(-32.3904F, 34.7106F, 12.979F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(-35.6729F, 36.0054F, 4.7944F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(-39.5451F, 36.0798F, -0.2163F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(-42.7615F, 36.2797F, -1.5885F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-43.8974F, 36.7785F, -0.2749F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(2.1858F, 3.3442F, 2.5043F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.posVec(1.18F, 3.8343F, 2.4784F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.posVec(2.1863F, 3.3444F, 2.5047F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static void addCHARGE_LOOP_17(AnimationDefinition.Builder builder) {
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-23.9412F, 2.9989F, 6.4729F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(-19.4978F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(-24.4638F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(-19.4978F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-23.967F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -2.4562F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.posVec(0.0F, -2.4562F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_eye", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.04F, 1.14F, -0.19F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.posVec(-0.0444F, 1.1408F, -0.1864F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 0.6674F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("center_eye", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.04F, 1.14F, -0.19F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.posVec(-0.0444F, 1.1408F, -0.1864F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("center_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 0.6674F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_eye", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.04F, 1.14F, -0.19F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.posVec(-0.0444F, 1.1408F, -0.1864F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 0.6674F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(14.7631F, -4.2991F, 5.0778F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(47.695F, -4.2505F, 5.0875F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(69.0564F, -4.2511F, 5.0901F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(62.9544F, -4.2604F, 5.0818F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(33.5076F, -4.2529F, 5.0856F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(13.0162F, -4.261F, 5.0847F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(14.8704F, -4.2634F, 5.0838F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.4896F, -1.3744F, -14.5504F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.posVec(-0.2321F, -3.0249F, -3.0544F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.posVec(-0.8467F, -3.204F, 5.4325F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.posVec(-0.9904F, -3.4489F, 6.0909F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.posVec(-0.5323F, -3.5438F, -0.1239F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.posVec(2.7845F, 3.0343F, -36.0778F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.posVec(2.5446F, 2.8407F, -33.8475F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.posVec(0.4895F, -1.375F, -14.5497F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(74.9723F, 3.6682F, -1.5993F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(76.5878F, 6.4486F, -5.6253F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(72.6572F, 6.319F, -5.4747F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(36.0498F, 4.8196F, -3.8565F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(0.3068F, 3.2736F, -2.159F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-8.3885F, 2.4428F, -1.2396F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-6.1716F, 0.9068F, 0.4734F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(3.1688F, -0.2122F, 1.7965F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(18.1886F, -0.606F, 2.3759F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(39.7872F, 0.0445F, 1.8866F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(68.5488F, 2.0687F, -0.0246F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(75.0756F, 3.6627F, -1.5875F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0118F, -1.4957F, 3.3173F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.posVec(0.0937F, -1.5361F, -10.3032F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.posVec(-0.0457F, 1.2246F, -22.7377F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.posVec(-0.0663F, -0.1698F, -27.2509F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.posVec(0.005F, -0.9617F, -2.0434F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.posVec(-0.0022F, -2.1518F, 2.881F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.posVec(-0.0205F, -1.7428F, 6.809F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.posVec(0.0116F, -1.4956F, 3.3176F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static AnimationDefinition buildCHARGE_LOOP() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(0.6667F).looping();
        addCHARGE_LOOP_16(builder);
        addCHARGE_LOOP_17(builder);
        return builder.build();
    }
}
