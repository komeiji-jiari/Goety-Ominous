package com.qiuyue.goetyominous.client.render.model.animation;

import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;

public class HowlingBehemothAnimations3 {
    public static final AnimationDefinition CHARGE_PUNCH = buildCHARGE_PUNCH();
    public static final AnimationDefinition CHARGE_END = buildCHARGE_END();
    public static final AnimationDefinition BELCH = buildBELCH();
    public static final AnimationDefinition SHOCKWAVE = buildSHOCKWAVE();
    public static final AnimationDefinition STAGGERED = buildSTAGGERED();

    private static void addCHARGE_PUNCH_18(AnimationDefinition.Builder builder) {
        builder.addAnimation("hips", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(2.1F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.posVec(0.0F, 0.0F, 1.3558F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.posVec(0.0F, 0.0F, 4.2255F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.posVec(0.0F, 0.0F, 16.2488F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.posVec(0.0F, 0.0F, 24.4837F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.posVec(0.0F, 0.0F, 37.2258F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.posVec(0.0F, 0.0F, 64.8242F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(11.0142F, -0.5751F, -8.9189F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(14.4309F, 1.5612F, -12.1801F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(19.9623F, -4.8289F, -18.1042F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(32.4897F, -28.4764F, -32.135F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(38.8344F, -50.1692F, -39.3932F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(38.1984F, -69.9699F, -35.7121F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(34.862F, -72.0276F, -28.3144F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(14.6539F, -69.8589F, -6.7311F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(10.7101F, -66.1826F, -3.3542F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(7.8035F, -44.1996F, -1.1271F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-5.2559F, 19.0374F, -0.7649F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(-11.7702F, 36.3703F, -1.8942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(-18.5087F, 44.9242F, -3.6995F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(-38.9977F, 53.2927F, -17.7711F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(-63.0137F, 57.8047F, -39.8373F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3667F, KeyframeAnimations.degreeVec(-74.3553F, 60.3642F, -50.2968F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(-85.0922F, 65.8051F, -59.5022F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(-88.8665F, 70.0992F, -62.9753F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(-83.315F, 70.0114F, -57.7594F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(-69.5012F, 69.3976F, -45.1937F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(-42.5954F, 66.3385F, -22.6644F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-26.7436F, 62.1067F, -11.9285F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0667F, KeyframeAnimations.degreeVec(-17.0527F, 55.3993F, -8.6477F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.degreeVec(-10.9823F, 39.3317F, -7.1126F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(-4.3094F, 8.963F, -6.7604F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.degreeVec(-0.6015F, -4.2592F, -6.9562F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.degreeVec(4.7315F, -21.5691F, -8.3264F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(12.0216F, -35.1472F, -12.0464F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4333F, KeyframeAnimations.degreeVec(21.9086F, -43.9618F, -19.7372F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(45.532F, -58.1314F, -42.0929F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5667F, KeyframeAnimations.degreeVec(62.7166F, -63.8727F, -57.1795F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.7F, KeyframeAnimations.degreeVec(72.7459F, -61.3367F, -62.36F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8333F, KeyframeAnimations.degreeVec(72.1334F, -56.6742F, -61.8902F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9333F, KeyframeAnimations.degreeVec(54.1004F, -53.1877F, -50.6928F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1F, KeyframeAnimations.degreeVec(8.8203F, -46.6811F, -22.6046F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1667F, KeyframeAnimations.degreeVec(-2.8841F, -43.6068F, -15.3673F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2333F, KeyframeAnimations.degreeVec(-6.1873F, -39.8024F, -13.4175F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(-7.4799F, -26.0052F, -12.0972F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7F, KeyframeAnimations.degreeVec(-9.8421F, -5.9568F, -5.2826F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9333F, KeyframeAnimations.degreeVec(-4.8315F, -0.5565F, -9.4392F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.1333F, KeyframeAnimations.degreeVec(-0.1306F, -2.0741F, 4.8683F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.degreeVec(0.0001F, 0.0001F, 0.0004F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.1449F, 0.0969F, -0.1878F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.posVec(0.2639F, 0.3079F, -0.4145F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.posVec(0.6505F, 2.3721F, -3.2775F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.posVec(0.9217F, 0.1435F, 9.9593F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2333F, KeyframeAnimations.posVec(-0.6848F, 3.1513F, 16.9813F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4333F, KeyframeAnimations.posVec(-2.4525F, 8.2143F, 18.7679F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.posVec(-2.4174F, 10.7148F, 13.968F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.posVec(-2.6372F, 3.3734F, 6.2222F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.posVec(-5.783F, 6.1203F, -3.0224F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.posVec(-10.0198F, 9.0692F, -15.7808F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.posVec(-10.3107F, 7.9671F, -23.4613F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.posVec(-10.2935F, 5.7401F, -34.1436F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.posVec(-10.5428F, 3.9988F, -42.0942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4667F, KeyframeAnimations.posVec(-9.6493F, 2.3974F, -48.8603F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5667F, KeyframeAnimations.posVec(-6.7397F, 1.4474F, -52.933F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.posVec(-4.8764F, 7.2172F, -64.1023F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3667F, KeyframeAnimations.posVec(-7.0224F, 1.9406F, -65.2639F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5333F, KeyframeAnimations.posVec(-10.5974F, 0.7275F, -64.7291F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7333F, KeyframeAnimations.posVec(-8.0557F, 3.3378F, -64.9617F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0F, KeyframeAnimations.posVec(0.3934F, 0.9096F, -65.0584F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.posVec(-0.0004F, -0.0001F, -65.1312F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("spine", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(19.756F, -32.0501F, -2.8524F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(19.1809F, -39.8786F, -3.0676F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(15.3203F, -43.5373F, -1.542F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-0.2043F, -16.5666F, 10.8491F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-0.2041F, -14.8579F, 15.381F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(9.1013F, -14.7365F, 27.2508F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(14.89F, -14.0928F, 27.8569F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(29.7046F, -8.3956F, 23.6088F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(32.8093F, -5.1621F, 21.0285F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(30.2174F, -3.2416F, 18.8819F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(29.7738F, -0.4408F, 5.4569F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(22.1294F, 1.0785F, 7.9046F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(17.6985F, 7.2059F, 9.2841F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.degreeVec(1.3026F, 39.6241F, 18.5783F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(0.6061F, 57.9743F, 13.8527F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(-0.5394F, 63.2964F, 10.3073F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-10.2726F, 65.5044F, 7.9207F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0667F, KeyframeAnimations.degreeVec(-10.1757F, 64.4538F, 8.7272F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1333F, KeyframeAnimations.degreeVec(-7.1895F, 56.8235F, 14.1667F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(4.6233F, 27.8633F, 26.911F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(8.2061F, 19.4977F, 27.7652F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.degreeVec(14.394F, 5.5482F, 21.6867F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.degreeVec(22.8512F, -13.0061F, 9.3717F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(29.2924F, -26.2537F, -0.2983F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4333F, KeyframeAnimations.degreeVec(32.7214F, -32.0741F, -4.9741F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(37.0842F, -37.2098F, -11.1177F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9F, KeyframeAnimations.degreeVec(58.8086F, -44.1026F, -36.8322F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0667F, KeyframeAnimations.degreeVec(61.3229F, -43.1069F, -39.6394F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3333F, KeyframeAnimations.degreeVec(45.5226F, 3.4074F, -21.6513F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6333F, KeyframeAnimations.degreeVec(28.7044F, 7.9948F, 2.6605F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7667F, KeyframeAnimations.degreeVec(19.8585F, 7.1819F, 4.2196F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0333F, KeyframeAnimations.degreeVec(-0.0002F, -0.0001F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.1333F, KeyframeAnimations.degreeVec(-2.0575F, 2.0014F, -6.3879F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.degreeVec(-0.0002F, -0.0001F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-4.9915F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(-4.1483F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.095F, 2.1751F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.posVec(0.0F, 0.0923F, 1.8075F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.posVec(0.0F, 0.0002F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-56.168F, 22.7887F, 28.9092F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-59.8008F, 20.5929F, 30.0943F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-66.4888F, 12.7209F, 22.5962F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(-64.3897F, 9.4204F, 17.0858F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-48.4061F, -2.3895F, -5.2249F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-47.9964F, -7.32F, -6.902F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(-60.8589F, -10.3013F, 0.3028F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(-62.5238F, -6.6053F, 1.9642F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-59.5656F, 38.0475F, 2.2656F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-51.6703F, 42.2441F, 5.327F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-32.2135F, 42.3193F, 16.6711F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-9.9569F, 42.362F, 30.7093F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-4.8081F, 42.373F, 34.0457F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-4.7254F, 41.8412F, 33.9297F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(-3.4951F, 32.8095F, 32.048F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(1.4859F, -3.4464F, 28.8125F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(3.2106F, -12.6865F, 31.4373F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(5.8719F, -14.2039F, 35.0242F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(12.5404F, -10.8028F, 32.9135F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(30.9135F, 4.3217F, 23.587F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3667F, KeyframeAnimations.degreeVec(35.0642F, 8.0382F, 21.4338F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(35.7452F, 8.7285F, 25.9209F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(37.715F, 10.6125F, 49.5272F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(39.4003F, 14.5062F, 54.1851F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9667F, KeyframeAnimations.degreeVec(47.0304F, 40.532F, 66.4131F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0667F, KeyframeAnimations.degreeVec(46.7895F, 43.232F, 72.4941F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.degreeVec(28.3022F, 35.3695F, 79.0734F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(-7.2954F, 26.7014F, 83.6275F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.degreeVec(-16.8192F, 32.7369F, 75.0891F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.degreeVec(-28.1039F, 43.658F, 58.7743F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(-37.8154F, 49.3863F, 49.7239F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4333F, KeyframeAnimations.degreeVec(-45.44F, 44.56F, 51.4451F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.degreeVec(-65.7891F, 7.7306F, 64.8116F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5667F, KeyframeAnimations.degreeVec(-69.8475F, 2.9126F, 67.8471F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.7667F, KeyframeAnimations.degreeVec(-84.6486F, 3.1726F, 80.3202F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0333F, KeyframeAnimations.degreeVec(-92.882F, 3.2622F, 89.7139F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1F, KeyframeAnimations.degreeVec(-87.3123F, 0.8951F, 88.4121F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3F, KeyframeAnimations.degreeVec(-39.2273F, -17.2421F, 76.2032F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.degreeVec(-21.5579F, -17.1258F, 69.0574F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6333F, KeyframeAnimations.degreeVec(-16.2632F, 2.5553F, 58.8235F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7667F, KeyframeAnimations.degreeVec(-10.1456F, 2.2783F, 42.1002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9333F, KeyframeAnimations.degreeVec(2.0048F, -13.9493F, 7.9369F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0333F, KeyframeAnimations.degreeVec(5.3209F, -19.0973F, -1.2682F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.1667F, KeyframeAnimations.degreeVec(3.3949F, -4.2661F, 6.5797F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.2333F, KeyframeAnimations.degreeVec(2.0732F, -0.5759F, 6.576F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.degreeVec(-0.0002F, -0.0004F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-1.7924F, 3.7637F, -3.0122F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.posVec(-0.0028F, 0.0597F, -1.3026F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.posVec(-0.8343F, -9.399F, -6.4154F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.posVec(-1.647F, -9.0083F, -5.9994F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.posVec(-3.0411F, 5.1108F, 0.8333F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.posVec(-0.8832F, 5.1833F, -0.4834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.posVec(10.6086F, 7.5074F, -7.4258F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.posVec(11.3151F, 9.0614F, -6.0519F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3667F, KeyframeAnimations.posVec(9.4742F, 8.9125F, -0.0084F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.posVec(6.1371F, 12.7336F, 3.3467F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0667F, KeyframeAnimations.posVec(7.7549F, 10.8519F, 5.3143F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.posVec(9.9394F, 21.2935F, 5.0266F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.posVec(6.3781F, 16.7334F, 4.5345F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.posVec(-0.2357F, 7.6001F, 3.627F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.posVec(-3.797F, 0.7585F, 2.6688F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(0.6997F, -4.9073F, -1.2143F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.6667F, KeyframeAnimations.posVec(7.0875F, -6.1796F, -10.4075F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9333F, KeyframeAnimations.posVec(13.35F, -5.6405F, -26.6525F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0667F, KeyframeAnimations.posVec(13.6561F, -4.8383F, -28.2388F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.posVec(9.2504F, 5.0213F, -19.1182F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.posVec(10.5482F, 10.5845F, -9.1104F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3333F, KeyframeAnimations.posVec(17.9441F, 16.8818F, 7.3514F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3667F, KeyframeAnimations.posVec(19.6245F, 18.0716F, 10.6901F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7F, KeyframeAnimations.posVec(9.592F, 9.9326F, 3.0185F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.posVec(0.0002F, -0.0002F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(15.823F, -4.4806F, -9.8873F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(11.6333F, -3.706F, -1.4056F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(-48.2241F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-49.1361F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-43.0694F, -3.6403F, -1.3806F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-16.3743F, -3.2681F, -1.2394F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-10.3065F, -3.0639F, -1.162F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-19.3329F, -2.8752F, -1.0904F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(-37.5146F, -3.3206F, -1.2593F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(-75.4941F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0667F, KeyframeAnimations.degreeVec(-75.0394F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.degreeVec(-68.1438F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(-52.6651F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(-45.5379F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.degreeVec(-28.1586F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.degreeVec(-3.8733F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(8.4222F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4667F, KeyframeAnimations.degreeVec(-5.5691F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.degreeVec(-29.2186F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5667F, KeyframeAnimations.degreeVec(-36.0745F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.7F, KeyframeAnimations.degreeVec(-47.4871F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9F, KeyframeAnimations.degreeVec(-56.3165F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0667F, KeyframeAnimations.degreeVec(-57.2138F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.degreeVec(-18.1978F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6667F, KeyframeAnimations.degreeVec(10.8757F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.3253F, -0.1038F, -0.0393F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0667F, KeyframeAnimations.degreeVec(0.0002F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(12.9599F, -8.3174F, -1.9013F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(12.8307F, -8.2343F, -1.8825F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(10.7712F, -6.913F, -1.5804F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(1.9864F, -1.2747F, -0.2914F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(0.0F, 0.0002F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(0.0F, -0.0003F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.degreeVec(3.1914F, -2.049F, -0.4684F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.degreeVec(9.169F, -5.8844F, -1.3454F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(12.5326F, -8.0428F, -1.8389F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.6333F, KeyframeAnimations.degreeVec(11.9007F, -8.3178F, -1.9014F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0F, KeyframeAnimations.degreeVec(-5.8896F, -8.3174F, -1.9015F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7333F, KeyframeAnimations.degreeVec(-5.7331F, -7.7369F, -1.2327F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9333F, KeyframeAnimations.degreeVec(1.6637F, 2.1606F, 10.1631F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.1667F, KeyframeAnimations.degreeVec(-1.5574F, -3.4343F, -13.9495F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.2F, KeyframeAnimations.degreeVec(-1.138F, -2.6262F, -10.5316F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.2333F, KeyframeAnimations.degreeVec(-0.359F, -1.0931F, -4.1049F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.2667F, KeyframeAnimations.degreeVec(0.0604F, -0.1711F, -0.413F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.degreeVec(-0.0003F, 0.0001F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0002F, 0.0001F), AnimationChannel.Interpolations.LINEAR)
}));
        builder.addAnimation("right_hand", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-37.0414F, -5.7971F, -28.6444F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-33.1898F, -5.194F, -25.6642F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-1.0392F, -0.162F, -0.8021F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.degreeVec(-0.0002F, 0.0002F, -0.0005F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_hand", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(6.5287F, 9.9351F, -1.5272F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.posVec(1.4648F, 5.9938F, 5.4473F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.posVec(0.9603F, 4.4376F, 4.1962F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.posVec(0.0002F, 0.0003F, 0.0004F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.posVec(0.0003F, 0.0003F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(17.7975F, -15.7527F, 27.4206F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(17.8407F, -15.0316F, 25.8048F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(19.0586F, 0.4777F, -9.2858F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(18.926F, 1.1897F, -10.9747F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(15.8954F, 1.0873F, -10.8096F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(2.9226F, 0.4193F, -6.3166F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(1.3502F, -0.3275F, 11.2283F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(7.3586F, -1.8122F, 60.68F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(8.7271F, -2.1507F, 71.8855F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3F, KeyframeAnimations.degreeVec(8.7525F, -2.1598F, 72.0879F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3667F, KeyframeAnimations.degreeVec(8.6903F, -2.4279F, 65.1474F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6333F, KeyframeAnimations.degreeVec(7.0979F, -5.4797F, -15.4375F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.degreeVec(4.4054F, -4.5047F, -17.5663F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9667F, KeyframeAnimations.degreeVec(0.5153F, -0.5943F, -2.2545F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0333F, KeyframeAnimations.degreeVec(0.0086F, 0.033F, 0.0428F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(18.2083F, 26.3042F, -32.7645F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(16.7644F, 25.6188F, -31.3942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(-13.6545F, 11.7353F, -0.9136F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-14.9993F, 10.9652F, 0.5804F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(-13.2726F, 9.1938F, 0.5868F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(0.0522F, 0.0097F, 0.027F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(2.3095F, 1.6753F, -12.1073F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(12.8176F, 8.9107F, -66.0125F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(15.1483F, 10.529F, -78.0857F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3F, KeyframeAnimations.degreeVec(15.1612F, 10.5359F, -78.0863F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(10.2352F, 8.5243F, -61.6768F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5667F, KeyframeAnimations.degreeVec(-8.2045F, 1.0302F, -0.3544F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6667F, KeyframeAnimations.degreeVec(-15.7455F, -2.0504F, 24.7563F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7667F, KeyframeAnimations.degreeVec(-14.6608F, -2.0564F, 24.0343F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9667F, KeyframeAnimations.degreeVec(-1.7431F, -0.2296F, 2.8631F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0333F, KeyframeAnimations.degreeVec(-0.0353F, 0.0264F, -0.0035F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(-4.8456F, 5.7272F, -10.7636F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(-3.8653F, 5.3822F, -8.9889F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(16.8869F, -1.9245F, 28.6407F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(17.7246F, -2.2578F, 30.2364F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(10.3415F, -1.689F, 20.1449F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(0.0054F, 0.0F, -0.0089F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(-1.0761F, 1.0488F, -8.036F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-5.7485F, 5.6401F, -43.2656F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(-6.8398F, 6.7428F, -51.2002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3F, KeyframeAnimations.degreeVec(-6.8257F, 6.7237F, -51.1948F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(-1.9705F, 10.4801F, -34.2103F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5667F, KeyframeAnimations.degreeVec(16.153F, 24.5703F, 29.1698F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6F, KeyframeAnimations.degreeVec(19.3299F, 27.0248F, 40.3356F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6333F, KeyframeAnimations.degreeVec(21.8839F, 29.0085F, 49.3171F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7F, KeyframeAnimations.degreeVec(24.1893F, 30.7896F, 57.3232F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7667F, KeyframeAnimations.degreeVec(21.6722F, 27.5684F, 51.439F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9333F, KeyframeAnimations.degreeVec(5.1824F, 6.6716F, 12.3151F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0333F, KeyframeAnimations.degreeVec(0.0386F, -0.0299F, -0.0252F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-12.6922F, 11.254F, -20.3774F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-27.7924F, 20.8858F, -17.0489F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-46.2562F, 26.5417F, -17.2001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(-57.5563F, 26.5043F, -19.8641F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-59.9211F, 26.0157F, -21.0026F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-58.0938F, 24.7455F, -21.7575F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(-13.8399F, -5.8773F, -33.4975F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(21.6616F, -30.2025F, -37.4006F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(24.1142F, -31.8808F, -38.6426F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(16.9862F, -29.4982F, -43.3459F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(19.1466F, -22.3134F, -41.9321F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(25.3028F, 1.2987F, -37.8922F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(19.0857F, 12.5355F, -36.8219F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(2.8963F, 23.9863F, -35.0004F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-18.9303F, 34.9714F, -34.7363F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(-41.0279F, 45.0648F, -37.7478F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(-57.4487F, 53.807F, -44.7463F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(-72.4152F, 61.8827F, -56.5706F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2333F, KeyframeAnimations.degreeVec(-98.62F, 65.2408F, -79.8399F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(-107.5095F, 65.5671F, -88.528F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3667F, KeyframeAnimations.degreeVec(-110.9446F, 65.5866F, -91.9974F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(-88.8153F, 64.2725F, -84.3677F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.degreeVec(-6.734F, 57.777F, -58.7024F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(31.9345F, 48.2549F, -55.4409F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(44.7485F, 37.6752F, -62.4497F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0667F, KeyframeAnimations.degreeVec(52.3827F, 17.9745F, -70.3376F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(51.6419F, 6.6638F, -41.0692F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4333F, KeyframeAnimations.degreeVec(53.9222F, 4.555F, -40.5805F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.degreeVec(71.7567F, -8.5712F, -49.3022F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.6333F, KeyframeAnimations.degreeVec(72.4935F, -7.6165F, -50.2724F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.7333F, KeyframeAnimations.degreeVec(65.1461F, 3.7631F, -49.4579F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9333F, KeyframeAnimations.degreeVec(41.2945F, 32.208F, -47.6983F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0667F, KeyframeAnimations.degreeVec(26.9963F, 37.3269F, -47.5575F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3F, KeyframeAnimations.degreeVec(3.6753F, 16.7199F, -50.1878F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(-0.435F, 9.8036F, -49.6525F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5F, KeyframeAnimations.degreeVec(-2.336F, 6.1024F, -41.9732F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7667F, KeyframeAnimations.degreeVec(-3.5784F, 1.6944F, -9.2656F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.degreeVec(-3.2556F, 1.755F, -5.4931F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.degreeVec(-2.7551F, 1.5051F, -3.9029F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.degreeVec(-0.9924F, -0.2041F, -7.7222F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0F, KeyframeAnimations.degreeVec(1.8589F, -3.0086F, -17.6954F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.1333F, KeyframeAnimations.degreeVec(1.6418F, -2.5815F, -14.7392F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.degreeVec(-0.0001F, -0.0001F, -0.0003F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-1.1382F, -1.331F, -4.5108F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.posVec(0.1887F, -5.5078F, -2.2227F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.posVec(3.0604F, -0.5832F, 6.0879F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.posVec(1.3665F, 2.9148F, 6.3921F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.posVec(-3.7472F, 10.3344F, 6.3371F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.posVec(-4.7453F, 10.645F, 5.3027F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.posVec(-6.9948F, 5.7413F, 0.0359F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.posVec(-11.2356F, -6.6971F, -15.3531F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.posVec(-17.0748F, -11.2963F, -24.1733F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.posVec(-25.5876F, -15.4105F, -29.8032F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4333F, KeyframeAnimations.posVec(-25.0148F, -14.0911F, -28.521F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.posVec(-4.3673F, 4.3512F, -11.1738F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.posVec(-1.6557F, 8.6163F, -6.2324F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.posVec(-7.7995F, 12.3505F, 5.8483F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0667F, KeyframeAnimations.posVec(-9.2824F, 12.3137F, 7.4644F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.posVec(-4.5423F, 12.0461F, 3.169F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.7F, KeyframeAnimations.posVec(-5.4555F, 11.6459F, 2.7146F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0F, KeyframeAnimations.posVec(-9.1588F, 10.0623F, 0.9823F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4667F, KeyframeAnimations.posVec(-9.1946F, 9.0939F, -0.1743F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7333F, KeyframeAnimations.posVec(-7.4612F, 3.6979F, -4.2949F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0333F, KeyframeAnimations.posVec(-0.0002F, 0.0002F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.posVec(-0.0002F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(10.0808F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(3.7384F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(5.5468F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(-8.3434F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(-39.9325F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(-35.2998F, 15.4925F, -3.8538F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(6.0436F, 15.414F, -3.702F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(8.2609F, 15.4099F, -3.6939F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(4.9904F, 14.4267F, -3.4554F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(-15.6679F, 12.5162F, -3.1254F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(-20.9545F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(-20.9543F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(-14.1436F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(42.6928F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1333F, KeyframeAnimations.degreeVec(31.4518F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(4.7451F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4333F, KeyframeAnimations.degreeVec(-0.4536F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.degreeVec(-25.8397F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5667F, KeyframeAnimations.degreeVec(-31.7115F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8333F, KeyframeAnimations.degreeVec(-58.0882F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0F, KeyframeAnimations.degreeVec(-66.1373F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0667F, KeyframeAnimations.degreeVec(-64.9031F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1333F, KeyframeAnimations.degreeVec(-54.8486F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.degreeVec(-24.4703F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3667F, KeyframeAnimations.degreeVec(-12.9167F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7333F, KeyframeAnimations.degreeVec(-11.9723F, 15.0736F, -3.819F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9667F, KeyframeAnimations.degreeVec(17.34F, 1.6128F, -1.0351F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0333F, KeyframeAnimations.degreeVec(20.8533F, 0.0002F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.1333F, KeyframeAnimations.degreeVec(16.2457F, 0.3151F, 2.2543F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.2667F, KeyframeAnimations.degreeVec(5.252F, 0.8002F, 4.5001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.degreeVec(-0.0005F, 0.0004F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(8.764F, 1.3719F, 1.7223F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(14.1415F, 1.3719F, 1.7223F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(14.1415F, 1.3719F, 1.7223F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(11.2382F, 1.3719F, 1.7223F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-10.8733F, 1.3719F, 1.7223F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-13.7766F, 1.3719F, 1.7223F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-7.4755F, 1.3719F, 1.7223F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(20.2501F, 1.3719F, 1.7223F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(26.5516F, 1.3719F, 1.7223F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(1.4762F, 0.2097F, 0.2632F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(0.3951F, 0.0384F, 0.0483F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(13.7456F, 1.3335F, 1.6741F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5F, KeyframeAnimations.degreeVec(14.1412F, 1.3719F, 1.3474F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7F, KeyframeAnimations.degreeVec(14.1412F, 1.3718F, -5.0376F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9333F, KeyframeAnimations.degreeVec(3.0881F, 2.7524F, 11.4132F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0333F, KeyframeAnimations.degreeVec(-0.001F, 0.0004F, 0.0009F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.1333F, KeyframeAnimations.degreeVec(0.08F, -0.9095F, -3.6666F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.degreeVec(-0.001F, 0.0004F, 0.0009F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(-14.4488F, 24.8869F, -6.6683F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-14.1968F, 23.9507F, 3.1831F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-14.0378F, 23.6599F, 3.181F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(-11.7828F, 19.8315F, 2.6494F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(-2.1664F, 3.5819F, 0.4928F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(0.0023F, -0.0342F, -0.0225F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-0.1117F, 0.1226F, 0.45F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.degreeVec(-2.371F, 2.5793F, 9.4762F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(-12.0075F, 12.9969F, 47.8996F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0333F, KeyframeAnimations.degreeVec(-15.3169F, 16.5939F, 61.1881F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(-12.9024F, 13.9978F, 51.5089F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(-0.6519F, 0.6713F, 2.6818F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(0.0201F, -0.0555F, -0.0002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.degreeVec(0.0161F, -0.0331F, -0.0084F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(11.5072F, -15.039F, 31.3647F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(6.7268F, -9.2273F, 22.0446F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(6.4873F, -8.8644F, 21.4326F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(5.4353F, -7.4525F, 17.9774F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(1.0017F, -1.3624F, 3.3792F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(0.0169F, 0.0139F, -0.0545F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4333F, KeyframeAnimations.degreeVec(-0.5505F, -0.1771F, -1.2588F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(-16.6877F, -5.6003F, -39.5642F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0333F, KeyframeAnimations.degreeVec(-18.6163F, -6.2413F, -44.1183F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(-15.6976F, -5.2602F, -37.211F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(-0.8084F, -0.2689F, -1.9568F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(-0.0242F, -0.007F, -0.0659F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.degreeVec(0.0001F, 0.0F, -0.0003F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(-17.6411F, 3.2753F, 30.4177F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(-9.4744F, -2.5151F, 19.1846F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-9.0317F, -2.7459F, 18.4662F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(-7.577F, -2.3124F, 15.5067F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(-1.3806F, -0.4286F, 2.8538F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(0.0081F, 0.0F, 0.0086F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(0.1102F, -0.1506F, -0.2933F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.degreeVec(6.5492F, -6.7952F, -17.4462F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(16.6823F, -17.3144F, -44.465F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0333F, KeyframeAnimations.degreeVec(18.6242F, -19.3665F, -49.6177F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(15.7093F, -16.2835F, -41.8907F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(0.7873F, -0.8061F, -2.1879F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(0.0081F, 0.0F, -0.0506F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0003F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-43.8978F, 36.778F, -0.2755F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(-42.179F, 44.152F, 5.6914F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-37.222F, 56.429F, 15.9065F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(-20.3712F, 67.5031F, 35.4696F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(8.0721F, 71.2121F, 61.8853F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(21.9717F, 68.4777F, 69.9981F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(10.6628F, 57.1952F, 46.3264F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(1.8178F, 52.9914F, 25.8407F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-8.4253F, 53.3628F, 12.0482F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(-31.2377F, 48.8393F, -18.4546F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(-36.4715F, 42.5725F, -20.1564F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(-32.1135F, 35.8194F, -4.8722F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-24.813F, 34.9472F, -2.2928F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-23.0222F, 31.2723F, -2.0895F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-22.7379F, 15.4014F, 5.9161F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-23.357F, 6.0772F, 7.8051F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(-23.869F, -4.5483F, 6.0753F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-13.0308F, -13.8987F, 4.0052F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(-5.8472F, -18.9993F, 8.6103F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(-12.5427F, -25.2187F, 10.9807F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(-8.7136F, -33.8797F, 5.9031F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2333F, KeyframeAnimations.degreeVec(-12.1952F, -36.7181F, 9.4304F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.degreeVec(-41.3416F, -58.3282F, 37.2837F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3667F, KeyframeAnimations.degreeVec(-47.6786F, -61.1671F, 41.8849F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(-54.2693F, -60.2746F, 43.9732F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.degreeVec(-59.8484F, -57.1571F, 45.2642F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(-65.7518F, -57.7269F, 48.4105F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(-97.4379F, -76.2412F, 74.5119F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0333F, KeyframeAnimations.degreeVec(-104.8522F, -81.5312F, 81.21F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(-99.1785F, -78.9157F, 76.3021F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.degreeVec(-80.5166F, -70.3006F, 60.1626F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.degreeVec(-60.759F, -63.5703F, 45.721F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.degreeVec(-34.2002F, -55.2944F, 27.1649F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(-10.8854F, -45.3271F, 7.8849F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(-0.878F, -33.5334F, -8.716F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.degreeVec(-7.6501F, -10.475F, -19.3512F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.degreeVec(-20.7506F, 6.2075F, -24.5916F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(-38.8447F, -0.9964F, -25.7052F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4333F, KeyframeAnimations.degreeVec(-33.0916F, -0.4137F, -24.9275F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(-2.2924F, 3.1479F, -19.6569F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.degreeVec(12.5963F, 5.3937F, -15.8013F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5667F, KeyframeAnimations.degreeVec(20.3727F, 7.4632F, -11.5533F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.6333F, KeyframeAnimations.degreeVec(24.4888F, 11.3807F, -0.7065F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8F, KeyframeAnimations.degreeVec(28.5794F, 21.6471F, 31.0925F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9F, KeyframeAnimations.degreeVec(28.8068F, 26.8878F, 39.3556F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9333F, KeyframeAnimations.degreeVec(27.2998F, 28.1577F, 38.2844F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1333F, KeyframeAnimations.degreeVec(-4.7564F, 32.9292F, 15.4931F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1667F, KeyframeAnimations.degreeVec(-6.2629F, 34.6083F, 14.4215F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(-5.546F, 37.459F, 18.0772F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3333F, KeyframeAnimations.degreeVec(2.7275F, 53.3558F, 60.1283F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(1.8983F, 52.0228F, 60.5217F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4667F, KeyframeAnimations.degreeVec(-7.9771F, 35.8842F, 39.7175F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6F, KeyframeAnimations.degreeVec(-31.1069F, -1.9205F, -9.0138F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6667F, KeyframeAnimations.degreeVec(-32.5697F, -4.3012F, -10.882F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.degreeVec(-28.7176F, -2.1203F, 5.2509F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8667F, KeyframeAnimations.degreeVec(-22.5207F, -1.2741F, 6.1599F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0F, KeyframeAnimations.degreeVec(-1.5723F, -0.0712F, 0.4928F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0333F, KeyframeAnimations.degreeVec(-0.0004F, 0.0002F, -0.0002F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static void addCHARGE_PUNCH_19(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(2.1858F, 3.344F, 2.5045F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.posVec(4.3581F, 3.3604F, -0.8326F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.posVec(4.6891F, 8.9305F, -0.9671F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.posVec(3.9656F, 7.7329F, 1.5357F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.posVec(0.2071F, 2.0464F, 2.0883F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.posVec(-0.8113F, 2.5567F, 2.9373F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.posVec(0.077F, 5.0712F, 1.2365F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2333F, KeyframeAnimations.posVec(-0.5858F, 12.4913F, 1.1006F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.posVec(-8.2211F, 13.665F, -3.4163F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.posVec(-9.2096F, 13.5553F, -5.0425F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0667F, KeyframeAnimations.posVec(-8.964F, 12.9032F, -8.5622F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.posVec(-9.2784F, 13.738F, -4.0411F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.posVec(-6.0474F, 14.4073F, 1.275F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5667F, KeyframeAnimations.posVec(-9.2784F, 13.738F, -4.0411F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9667F, KeyframeAnimations.posVec(-0.1862F, 13.5861F, -2.8438F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.posVec(0.8998F, 9.5393F, -3.2281F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3667F, KeyframeAnimations.posVec(3.9925F, 13.6299F, -0.1508F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0333F, KeyframeAnimations.posVec(0.0F, -0.0005F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-23.9694F, 3.0F, 6.4944F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-19.3839F, 3.0F, 6.4944F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-18.2893F, 2.9961F, 6.4999F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(-7.5633F, 2.5081F, 5.4214F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(-1.5077F, 0.5054F, 1.1155F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(-1.0035F, 0.2357F, 0.4034F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.degreeVec(-16.374F, 3.358F, 6.3132F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(-18.6519F, 5.0565F, 6.6874F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.degreeVec(-19.4788F, 3.9571F, 6.1986F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(-20.8598F, 3.0063F, 4.2646F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.degreeVec(-16.5956F, 2.0653F, 2.9188F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(-0.3187F, 0.0681F, 0.1301F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.degreeVec(17.4848F, 0.0656F, 0.1363F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.6333F, KeyframeAnimations.degreeVec(17.9638F, 0.0674F, 0.1329F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1F, KeyframeAnimations.degreeVec(-4.53F, 0.3152F, 0.6412F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3F, KeyframeAnimations.degreeVec(-19.4559F, 2.1556F, 4.5533F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6F, KeyframeAnimations.degreeVec(-21.1219F, 2.3934F, 5.0386F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6667F, KeyframeAnimations.degreeVec(-0.3937F, 0.0752F, 0.134F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7333F, KeyframeAnimations.degreeVec(5.5232F, 1.5413F, 2.5639F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.degreeVec(6.3622F, 2.9157F, 4.7614F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0333F, KeyframeAnimations.degreeVec(-0.6798F, 0.9764F, 0.5273F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.degreeVec(-0.409F, 0.0169F, 0.1247F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -2.4562F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.posVec(0.0F, -2.0495F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.posVec(0.0F, -0.0513F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_eye", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0444F, 1.1408F, -0.1864F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(-0.001F, 0.0268F, -0.0044F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 0.6675F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.scaleVec(1.0F, 0.6964F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.scaleVec(1.0F, 0.7674F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.scaleVec(1.0F, 0.971F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.scaleVec(1.0F, 0.9858F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.scaleVec(1.0F, 0.961F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.scaleVec(1.0F, 0.8663F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.scaleVec(1.0F, 0.7079F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.scaleVec(1.0F, 0.6243F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.scaleVec(1.0F, 0.6728F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0667F, KeyframeAnimations.scaleVec(1.0F, 1.0344F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1333F, KeyframeAnimations.scaleVec(1.0F, 1.2535F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.scaleVec(1.0F, 1.6761F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.scaleVec(1.0F, 1.7669F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.scaleVec(1.0F, 1.8013F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.scaleVec(1.0F, 1.3421F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.scaleVec(1.0F, 0.4892F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4333F, KeyframeAnimations.scaleVec(1.0F, 0.1309F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4667F, KeyframeAnimations.scaleVec(1.0F, 0.3714F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.scaleVec(1.0F, 0.6586F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.scaleVec(1.0F, 0.8992F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1667F, KeyframeAnimations.scaleVec(1.0F, 0.9925F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2333F, KeyframeAnimations.scaleVec(1.0F, 0.9749F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4667F, KeyframeAnimations.scaleVec(1.0F, 0.9994F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("center_eye", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0444F, 1.1408F, -0.1864F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(-0.001F, 0.0268F, -0.0044F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.posVec(-0.0002F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("center_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 0.6675F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.scaleVec(1.0F, 0.6964F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.scaleVec(1.0F, 0.7674F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.scaleVec(1.0F, 0.971F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.scaleVec(1.0F, 0.9858F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.scaleVec(1.0F, 0.961F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.scaleVec(1.0F, 0.8663F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.scaleVec(1.0F, 0.7079F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.scaleVec(1.0F, 0.6243F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.scaleVec(1.0F, 0.6728F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0333F, KeyframeAnimations.scaleVec(1.0F, 1.0001F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0667F, KeyframeAnimations.scaleVec(1.0F, 1.0345F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1333F, KeyframeAnimations.scaleVec(1.0F, 1.2535F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.scaleVec(1.0F, 1.6762F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.scaleVec(1.0F, 1.7669F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.scaleVec(1.0F, 1.8013F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.scaleVec(1.0F, 1.3421F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.scaleVec(1.0F, 0.4892F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4333F, KeyframeAnimations.scaleVec(1.0F, 0.1309F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4667F, KeyframeAnimations.scaleVec(1.0F, 0.3714F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.scaleVec(1.0F, 0.6586F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.scaleVec(1.0F, 0.8992F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1667F, KeyframeAnimations.scaleVec(1.0F, 0.9925F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2333F, KeyframeAnimations.scaleVec(1.0F, 0.9749F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4667F, KeyframeAnimations.scaleVec(1.0F, 0.9994F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_eye", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0444F, 1.1408F, -0.1864F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(-0.001F, 0.0268F, -0.0044F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.posVec(-0.0002F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 0.6674F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.scaleVec(1.0F, 0.6964F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.scaleVec(1.0F, 0.7673F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.scaleVec(1.0F, 0.9711F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.scaleVec(1.0F, 0.9999F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.scaleVec(1.0F, 0.9858F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.scaleVec(1.0F, 0.961F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.scaleVec(1.0F, 0.8663F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.scaleVec(1.0F, 0.7079F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.scaleVec(1.0F, 0.6243F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.scaleVec(1.0F, 0.6728F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0667F, KeyframeAnimations.scaleVec(1.0F, 1.0344F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1333F, KeyframeAnimations.scaleVec(1.0F, 1.2535F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.scaleVec(1.0F, 1.6761F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.scaleVec(1.0F, 1.7669F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.scaleVec(1.0F, 1.8013F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.scaleVec(1.0F, 1.3421F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.scaleVec(1.0F, 0.4892F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4333F, KeyframeAnimations.scaleVec(1.0F, 0.1309F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4667F, KeyframeAnimations.scaleVec(1.0F, 0.3714F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.scaleVec(1.0F, 0.6586F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.scaleVec(1.0F, 0.8992F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1667F, KeyframeAnimations.scaleVec(1.0F, 0.9925F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2333F, KeyframeAnimations.scaleVec(1.0F, 0.9749F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4667F, KeyframeAnimations.scaleVec(1.0F, 0.9994F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(14.79F, -4.2353F, 5.0954F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(12.0257F, -5.6369F, 5.302F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(-11.0984F, -16.231F, 8.6403F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-14.0822F, -20.154F, 11.6842F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(-4.3106F, -49.8823F, 19.2188F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-3.6891F, -52.6824F, 20.1198F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-7.2072F, -50.8292F, 20.5355F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-20.904F, -41.3311F, 21.7265F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-23.5839F, -36.1213F, 21.448F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(-14.6089F, -19.8286F, 15.8779F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-1.0886F, 11.747F, 9.1837F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(7.7234F, 45.1368F, 4.0402F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(9.5557F, 65.188F, -0.0019F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(10.6808F, 72.8929F, 0.0257F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(0.6863F, 72.8196F, -0.1139F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(2.4358F, 72.6196F, 1.6701F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(25.8769F, 65.782F, 25.059F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0333F, KeyframeAnimations.degreeVec(45.7329F, 56.5256F, 38.0289F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0667F, KeyframeAnimations.degreeVec(47.1245F, 56.0961F, 35.8433F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1333F, KeyframeAnimations.degreeVec(45.1515F, 50.6995F, 22.0798F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.degreeVec(46.6468F, 38.2899F, 8.2873F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(52.2836F, 22.5195F, 1.0292F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(53.5139F, 15.1977F, 0.1168F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.degreeVec(42.0467F, 6.5778F, 0.0086F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.degreeVec(20.997F, -1.8369F, 0.0337F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(9.6822F, -5.791F, -0.0233F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4333F, KeyframeAnimations.degreeVec(9.9316F, -9.8905F, 1.1724F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.degreeVec(12.0524F, -40.5335F, 10.53F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5667F, KeyframeAnimations.degreeVec(12.4028F, -44.5189F, 11.8118F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.degreeVec(12.3206F, -44.3814F, 11.8753F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3F, KeyframeAnimations.degreeVec(13.3078F, -40.228F, 10.042F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(13.2125F, -7.8186F, 1.1775F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.degreeVec(12.4664F, -3.6117F, 0.3375F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6667F, KeyframeAnimations.degreeVec(24.0128F, -3.5841F, 0.3133F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.degreeVec(21.635F, -2.8985F, 6.4667F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9667F, KeyframeAnimations.degreeVec(11.868F, -1.3896F, 26.959F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0667F, KeyframeAnimations.degreeVec(9.1301F, 3.0145F, 30.8153F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.2F, KeyframeAnimations.degreeVec(-0.7639F, 3.3769F, 11.3998F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.2667F, KeyframeAnimations.degreeVec(-0.3172F, 0.5401F, 1.6782F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3F, KeyframeAnimations.degreeVec(-0.017F, 0.0407F, -0.0212F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.4895F, -1.3749F, -14.5499F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.posVec(1.3605F, -1.9122F, -11.7781F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.posVec(9.6246F, -1.1491F, -18.5218F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.posVec(16.7062F, -1.394F, -29.013F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.posVec(12.8056F, -1.3395F, -22.5605F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.posVec(12.2918F, -0.9879F, -16.2944F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.posVec(8.9338F, -0.2955F, -2.56F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.posVec(3.76F, -0.1016F, 14.2017F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.posVec(1.4154F, -0.2903F, 25.2436F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.posVec(1.4003F, -0.3614F, 28.6525F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.posVec(4.8623F, -0.0034F, 29.505F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.posVec(4.9192F, -1.4961F, 22.017F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.posVec(0.9661F, -0.8591F, 19.9238F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.posVec(-3.759F, 0.5488F, 14.3965F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.posVec(-6.5607F, 0.8124F, 2.9375F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.posVec(-5.7336F, 0.583F, -13.3573F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.posVec(-3.8977F, 1.5046F, -31.8408F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.posVec(-3.074F, 1.491F, -55.303F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.posVec(-4.0019F, 0.3185F, -67.1593F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4333F, KeyframeAnimations.posVec(-3.3892F, 0.1402F, -68.1554F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5667F, KeyframeAnimations.posVec(8.5169F, -1.2395F, -68.7175F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.posVec(8.5159F, -1.2394F, -68.7183F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3F, KeyframeAnimations.posVec(6.3141F, -1.0909F, -68.9958F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.posVec(-10.9677F, -0.2444F, -68.3834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.posVec(-13.1859F, -0.1714F, -67.9493F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7F, KeyframeAnimations.posVec(-12.9349F, -1.5694F, -72.1162F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0667F, KeyframeAnimations.posVec(-2.5773F, -2.5655F, -66.8416F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.2333F, KeyframeAnimations.posVec(0.7023F, 0.1863F, -64.5258F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3F, KeyframeAnimations.posVec(0.0147F, 0.0012F, -65.1272F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(75.0297F, 3.6884F, -1.6135F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(71.9387F, 3.0777F, -1.4587F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(54.3477F, -4.8109F, -1.6012F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(31.9979F, -17.207F, -2.7158F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(14.4456F, -31.1677F, -5.022F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(10.5343F, -41.9728F, -8.3036F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(23.5326F, -48.4712F, -19.9255F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(67.161F, -56.3615F, -62.0452F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(81.9733F, -59.4791F, -76.3766F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(87.3207F, -61.3397F, -81.2008F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(85.9702F, -61.8109F, -80.0396F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(58.03F, -59.5932F, -63.6072F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(55.9822F, -60.5495F, -63.1459F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(53.7979F, -57.379F, -57.0398F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(45.8332F, -52.523F, -44.4183F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(17.2012F, -42.4537F, -12.1613F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(3.8814F, -37.1282F, -3.8327F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-5.528F, -7.0472F, -1.433F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(-4.1209F, -5.6692F, -1.2051F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(3.5816F, 0.03F, 0.0407F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(1.9003F, 2.223F, -2.6193F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(-12.1582F, 8.0929F, -14.1532F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(-29.7699F, 3.1362F, -15.7719F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(-45.2625F, -2.2885F, -15.4621F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(-50.374F, -3.8433F, -15.2801F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(-40.5281F, 1.8373F, -14.521F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(-12.2083F, 11.5802F, -6.1861F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-2.119F, 12.4188F, -2.2398F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.degreeVec(1.3748F, 12.44F, -1.6354F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(4.3869F, 12.4244F, -1.6209F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.degreeVec(10.3076F, 9.7392F, -1.5758F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.degreeVec(19.3878F, 2.3812F, -1.3004F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(24.2485F, -8.5681F, -0.548F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4333F, KeyframeAnimations.degreeVec(21.0816F, -23.6224F, 3.6638F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.degreeVec(-4.8562F, -76.5582F, 30.1492F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5667F, KeyframeAnimations.degreeVec(-8.3496F, -87.0556F, 33.5946F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.6F, KeyframeAnimations.degreeVec(159.0562F, -85.9532F, -133.9501F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.7333F, KeyframeAnimations.degreeVec(147.9508F, -57.5121F, -123.4677F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8667F, KeyframeAnimations.degreeVec(136.4384F, -41.4275F, -114.7886F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9F, KeyframeAnimations.degreeVec(134.2241F, -40.5358F, -114.3552F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9333F, KeyframeAnimations.degreeVec(129.6272F, -42.5026F, -112.962F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9667F, KeyframeAnimations.degreeVec(120.7016F, -47.161F, -108.9565F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0F, KeyframeAnimations.degreeVec(106.163F, -53.2673F, -100.1787F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0333F, KeyframeAnimations.degreeVec(84.3968F, -58.4705F, -84.1822F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0667F, KeyframeAnimations.degreeVec(56.6402F, -59.5507F, -61.446F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1F, KeyframeAnimations.degreeVec(31.7505F, -54.9103F, -40.3577F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1333F, KeyframeAnimations.degreeVec(16.142F, -46.365F, -26.8858F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(2.1079F, -26.7841F, -14.2933F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.degreeVec(-1.8424F, -9.0219F, -10.4346F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3333F, KeyframeAnimations.degreeVec(-0.8527F, 2.4612F, -10.5748F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3667F, KeyframeAnimations.degreeVec(0.8038F, 4.3179F, -10.8314F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5667F, KeyframeAnimations.degreeVec(12.252F, 4.8936F, -11.3608F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.degreeVec(5.3251F, 4.9362F, -11.3559F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.degreeVec(10.1461F, 4.8105F, -6.7824F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0F, KeyframeAnimations.degreeVec(7.7003F, 4.519F, -0.4184F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.1F, KeyframeAnimations.degreeVec(5.3827F, 2.663F, -1.0686F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.2F, KeyframeAnimations.degreeVec(-0.3497F, -1.0314F, 0.0703F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.degreeVec(0.0344F, -0.0475F, 0.0669F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0116F, -1.4955F, 3.3169F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.posVec(-0.8217F, -0.2135F, 4.5783F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(2.824F, -1.1879F, 10.0643F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.posVec(-3.5337F, -0.3332F, 11.0974F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.posVec(-1.9762F, 7.1992F, 4.6927F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.posVec(-0.766F, -0.0017F, 2.0984F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.posVec(-0.5861F, 0.0282F, 1.5668F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.posVec(-0.8971F, 0.4123F, -1.492F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.posVec(-20.4522F, 11.3859F, -1.6036F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.posVec(-23.1335F, 17.89F, -7.2721F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9667F, KeyframeAnimations.posVec(-18.1241F, 2.4316F, -15.7944F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.posVec(-17.8753F, 0.4422F, -18.5374F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.posVec(-15.7673F, -1.3148F, -30.2168F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4667F, KeyframeAnimations.posVec(-9.906F, 1.3761F, -31.6853F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.posVec(-5.773F, 4.5205F, -29.8369F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.6667F, KeyframeAnimations.posVec(-4.6795F, 7.0921F, -31.8612F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9F, KeyframeAnimations.posVec(0.1973F, 4.8527F, -47.19F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0333F, KeyframeAnimations.posVec(-6.2127F, 5.6655F, -55.578F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1F, KeyframeAnimations.posVec(-8.9312F, 5.0687F, -56.617F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3F, KeyframeAnimations.posVec(-4.1521F, 0.2462F, -63.2413F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5667F, KeyframeAnimations.posVec(-4.4154F, -0.959F, -69.5868F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.posVec(-4.2771F, -0.5276F, -67.0271F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.posVec(-2.7475F, -0.5102F, -68.8222F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.0333F, KeyframeAnimations.posVec(-0.0763F, -0.1435F, -67.5815F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.2F, KeyframeAnimations.posVec(0.0387F, -0.0006F, -64.9744F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(4.3667F, KeyframeAnimations.posVec(0.0001F, -0.0001F, -65.1313F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static AnimationDefinition buildCHARGE_PUNCH() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(4.3667F);
        addCHARGE_PUNCH_18(builder);
        addCHARGE_PUNCH_19(builder);
        return builder.build();
    }

    private static void addCHARGE_END_20(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(11.0145F, -0.5757F, -8.9193F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.1451F, 0.0971F, -0.188F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("spine", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(19.756F, -32.0501F, -2.8525F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-4.9915F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.095F, 2.1751F), AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-56.1681F, 22.7878F, 28.9088F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-1.7923F, 3.764F, -3.0119F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(15.8224F, -4.4807F, -9.8873F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(12.9599F, -8.3174F, -1.9015F), AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0002F, 0.0001F), AnimationChannel.Interpolations.LINEAR),
                    new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_hand", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-37.0414F, -5.7971F, -28.6444F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_hand", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(6.5287F, 9.9351F, -1.5273F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(17.8156F, -15.7263F, 27.3344F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(18.1622F, 26.2439F, -32.677F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-4.7646F, 5.6722F, -10.6384F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-12.6923F, 11.2542F, -20.3767F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-1.1382F, -1.3309F, -4.5106F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(10.1792F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(8.7627F, 1.3719F, 1.7222F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-14.4466F, 24.887F, -6.6732F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(11.5094F, -15.0414F, 31.3619F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-17.64F, 3.28F, 30.42F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-43.8985F, 36.7788F, -0.2761F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(2.1858F, 3.3442F, 2.5043F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static void addCHARGE_END_21(AnimationDefinition.Builder builder) {
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-23.9412F, 2.9989F, 6.4729F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -2.4562F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_eye", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.04F, 1.14F, -0.19F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 0.6674F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("center_eye", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.04F, 1.14F, -0.19F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("center_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 0.6674F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_eye", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.04F, 1.14F, -0.19F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 0.6674F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(14.7631F, -4.2991F, 5.0778F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.4896F, -1.3744F, -14.5504F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(74.9723F, 3.6682F, -1.5993F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0118F, -1.4957F, 3.3173F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static AnimationDefinition buildCHARGE_END() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(0.25F);
        addCHARGE_END_20(builder);
        addCHARGE_END_21(builder);
        return builder.build();
    }

    private static void addBELCH_22(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0026F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-9.2179F, -0.6512F, -0.5568F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-11.4643F, -0.6512F, -0.6145F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-16.2075F, -0.4794F, -0.6673F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-14.2247F, -0.0043F, -0.7149F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(4.3085F, 2.5661F, -0.859F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(9.2496F, 5.4431F, -0.9762F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2333F, KeyframeAnimations.degreeVec(18.471F, 6.8085F, -1.0243F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.degreeVec(28.5562F, 7.1041F, -1.3364F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(34.976F, 8.6684F, -2.9402F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(41.9997F, 4.1707F, 1.2318F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(39.2895F, 3.281F, 1.1307F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(27.7425F, 1.9036F, 0.6879F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(-1.1292F, -0.2341F, -0.4025F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.degreeVec(-6.1893F, -0.5383F, -0.5948F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(-6.0572F, -0.4643F, -0.4974F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(-0.0026F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.posVec(0.3284F, 1.1523F, 0.3984F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.posVec(0.8918F, 0.8534F, -0.2807F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.posVec(1.1069F, 1.1465F, 0.1054F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("spine", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(7.3741F, 1.6402F, -2.0639F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(0.545F, 1.6616F, -2.2237F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-0.0007F, 1.3537F, -2.1336F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(-7.9544F, 1.2139F, -1.7532F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-22.8577F, 1.0771F, -1.2026F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-31.2389F, 0.947F, -0.4572F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-31.4539F, 0.8027F, 1.0311F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-28.6577F, 0.6307F, 3.2034F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-19.4248F, 0.4542F, 5.161F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(8.7472F, 0.2914F, 6.0121F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(28.9142F, 0.2391F, 1.398F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(32.9293F, 0.2889F, 6.0103F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(29.9277F, 0.2627F, 3.6908F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(20.0152F, 0.2342F, 1.3695F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(4.7254F, 0.2451F, 2.4604F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-4.2018F, 0.2615F, 3.69F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.degreeVec(8.6753F, 0.0391F, 4.4337F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.degreeVec(11.6031F, -1.492F, 6.19F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3667F, KeyframeAnimations.degreeVec(9.5239F, -2.4574F, 7.161F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(1.9997F, -3.3453F, 8.0174F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4333F, KeyframeAnimations.degreeVec(-11.0553F, -3.9917F, 8.6306F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(-17.2526F, -4.2424F, 8.8627F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(-12.8483F, -3.9045F, 8.7326F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.degreeVec(-6.3934F, -3.4173F, 8.0956F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.degreeVec(2.3372F, -2.5829F, 3.7652F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(4.1678F, -2.1767F, 1.8179F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0667F, KeyframeAnimations.degreeVec(-4.5724F, -0.455F, 0.0882F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1333F, KeyframeAnimations.degreeVec(-1.6822F, -0.2271F, 0.0173F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(9.1864F, 0.0258F, -0.0155F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.degreeVec(9.2531F, 0.0363F, -0.0146F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4667F, KeyframeAnimations.degreeVec(0.7379F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("spine", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.8333F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.posVec(-0.3235F, -4.7281F, -0.2292F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.posVec(-0.3792F, -5.5057F, -1.781F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.posVec(0.4135F, 3.9236F, 0.0429F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.003F, 0.0F, -0.0004F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-4.9915F, 0.0F, -0.0004F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.degreeVec(-4.8236F, 0.0F, -0.0004F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(-0.003F, 0.0F, -0.0004F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0002F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.posVec(0.0F, 0.095F, 2.1751F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0002F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0034F, 0.0002F, -0.0037F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(-2.5545F, -1.3083F, 2.8732F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-9.3706F, -4.9117F, 10.5303F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(-54.6528F, -32.344F, 59.8128F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(-64.7167F, -38.8443F, 70.3045F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(-71.8252F, -43.3897F, 77.6379F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-74.5179F, -45.0902F, 80.4043F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-74.5179F, -45.0902F, 80.4043F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(-66.4914F, -39.9915F, 71.7328F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-49.3655F, -29.107F, 54.374F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-33.6028F, -19.0407F, 41.3531F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-22.0793F, -10.8486F, 36.1365F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-0.248F, 5.9887F, 31.152F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(9.5662F, 11.9615F, 29.8292F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(18.313F, 14.5232F, 28.2411F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(32.0295F, 15.0094F, 25.2138F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(39.632F, 15.0811F, 23.5556F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.degreeVec(45.0257F, 14.0508F, 22.0522F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(46.6719F, 12.1548F, 19.7287F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.degreeVec(43.3397F, 14.5008F, 17.3076F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.degreeVec(30.835F, 20.5328F, 12.6348F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(15.1573F, 20.7616F, 9.9706F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(-10.5393F, 17.693F, 7.0034F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(-18.3217F, 15.3721F, 5.6315F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-18.9359F, 12.7265F, 4.3265F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0667F, KeyframeAnimations.degreeVec(-15.3729F, 9.9131F, 3.0913F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(1.2021F, 2.0466F, -0.0897F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.degreeVec(2.5557F, 0.3222F, -0.5732F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0034F, 0.0002F, -0.0037F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.posVec(4.0416F, -6.4195F, -6.173F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.posVec(2.7268F, -5.5324F, -5.6994F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.posVec(0.0003F, -0.1918F, -1.5727F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.posVec(0.0391F, 0.2473F, -0.2379F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.posVec(0.2501F, 1.2763F, 5.5259F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9667F, KeyframeAnimations.posVec(0.1853F, 0.9602F, 3.755F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.posVec(0.0032F, 0.0705F, -1.053F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0026F, -0.0014F, -0.0032F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(-3.8655F, -0.5016F, -0.1928F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-26.7702F, -3.4714F, -1.3168F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(-28.5937F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-27.1669F, -3.4687F, -0.0579F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-24.6261F, -2.3528F, 6.3318F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-29.3439F, -1.9604F, 8.5874F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(-24.7498F, -1.971F, 8.5166F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(-16.2122F, -2.0049F, 8.3224F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(-11.6176F, -2.0552F, 8.0256F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-33.9037F, -2.1964F, 7.2411F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(-31.1149F, -2.2761F, 6.7753F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2333F, KeyframeAnimations.degreeVec(-25.9383F, -2.3678F, 6.24F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.degreeVec(-23.1509F, -2.4706F, 5.6598F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(-25.2101F, -2.5799F, 5.0392F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3667F, KeyframeAnimations.degreeVec(-34.2737F, -2.805F, 3.7525F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-36.3359F, -2.9164F, 3.1136F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4333F, KeyframeAnimations.degreeVec(-34.5279F, -3.0248F, 2.4944F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(-12.9596F, -3.3682F, 0.5218F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.degreeVec(-0.2128F, -3.4543F, 0.0381F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.degreeVec(2.3475F, -3.4678F, -0.0284F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(2.7524F, -2.7428F, -0.0245F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(0.7403F, -2.4776F, -0.0189F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-22.3945F, -1.2822F, -0.0109F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0333F, KeyframeAnimations.degreeVec(-24.4071F, -0.9929F, -0.0075F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0667F, KeyframeAnimations.degreeVec(-21.9016F, -0.7236F, -0.006F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.degreeVec(-2.0115F, -0.0363F, -0.0016F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.degreeVec(0.0026F, -0.0014F, -0.0032F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(-2.8434F, -0.0018F, -0.0032F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0026F, -0.0014F, -0.0032F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0028F, -0.0023F, -0.0029F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(-2.6894F, -8.0334F, -1.8382F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-2.566F, -8.3174F, -1.9015F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(2.7697F, -8.3174F, -1.9015F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(12.4878F, -8.3174F, -1.9015F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(16.9125F, -8.3174F, -1.9015F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9667F, KeyframeAnimations.degreeVec(13.1817F, -7.454F, -1.704F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(-0.8494F, -2.928F, -0.6713F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.degreeVec(-1.306F, -0.2339F, -0.0562F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(2.7457F, -0.0009F, -0.0021F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.degreeVec(9.5837F, -0.0032F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.degreeVec(10.9516F, -0.0002F, -0.0029F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(9.2399F, -0.0002F, -0.0003F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4667F, KeyframeAnimations.degreeVec(1.7135F, -0.0014F, -0.0015F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0028F, -0.0023F, -0.0029F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0002F, 0.0001F), AnimationChannel.Interpolations.LINEAR)
}));
        builder.addAnimation("right_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0025F, -0.0018F, 0.0004F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(2.2486F, -1.9914F, 3.4627F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(15.5517F, -13.7628F, 23.9575F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(17.7965F, -15.752F, 27.4195F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.degreeVec(17.7965F, -15.752F, 27.4195F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(15.2412F, -13.4896F, 23.4844F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.degreeVec(3.7527F, -3.3188F, 5.7784F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.degreeVec(0.7692F, -0.678F, 1.1807F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0025F, -0.0018F, 0.0004F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.005F, 0.0027F, 0.0263F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(2.293F, 3.3236F, -4.1136F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(15.9097F, 22.9831F, -28.6224F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(18.2056F, 26.3034F, -32.7633F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(17.6978F, 25.5669F, -31.8434F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(14.2738F, 20.6194F, -25.6807F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.degreeVec(1.8875F, 2.7394F, -3.3854F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.degreeVec(-0.005F, 0.0027F, 0.0263F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0033F, 0.0014F, -0.0218F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(-4.6769F, 5.5306F, -10.3941F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(-4.7077F, 5.5662F, -10.4624F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.degreeVec(-0.1347F, 0.1578F, -0.3224F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0033F, 0.0014F, -0.0218F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0019F, 0.0022F, -0.0025F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(-0.9245F, 1.006F, -1.2623F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(-7.7497F, 8.253F, -10.2179F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-19.9117F, 20.8505F, -25.1906F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-54.3894F, 51.271F, -63.4286F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-72.8848F, 62.1564F, -83.116F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(-81.2451F, 65.3069F, -92.0331F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(-88.6598F, 66.4385F, -99.9615F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(-90.9574F, 66.3838F, -103.1788F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(-91.2533F, 64.7433F, -103.2903F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-88.7881F, 63.1661F, -98.7543F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-86.509F, 61.4323F, -94.5496F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(-72.8308F, 57.2851F, -75.8764F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-47.9882F, 50.3019F, -46.4257F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-28.1562F, 42.1965F, -31.0834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-21.4285F, 32.6821F, -31.1235F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-19.7113F, 22.0465F, -31.4098F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-14.8572F, 12.8534F, -32.1823F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(-2.9013F, 4.6897F, -34.2837F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(27.7656F, -11.2783F, -41.4326F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(39.7241F, -16.6771F, -44.4204F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(44.9216F, -18.7435F, -45.6471F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(47.4509F, -15.6199F, -43.7595F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(47.6551F, -7.6083F, -35.4604F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.degreeVec(42.6608F, -3.9213F, -25.9684F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(35.2398F, -2.8483F, -21.2162F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(8.6731F, -0.6146F, -7.5862F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(3.923F, -0.324F, -4.1788F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(3.694F, -0.4016F, -1.1633F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.degreeVec(4.7912F, -0.7079F, -0.4379F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0019F, 0.0022F, -0.0025F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.posVec(-1.1443F, -2.6355F, -2.7457F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.posVec(-3.6529F, -8.7301F, -7.3269F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.posVec(-5.0351F, -9.2665F, -6.7478F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.posVec(-5.7444F, -8.6299F, -4.4286F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.posVec(-0.4596F, -0.6378F, -1.5112F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.posVec(0.0F, 0.0531F, -0.9664F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0015F, 0.0019F, 0.0013F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(1.6265F, 0.3071F, -0.0738F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(23.5177F, 5.8362F, -1.4629F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(27.7103F, 7.7548F, -1.9454F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(29.3342F, 9.6756F, -2.4246F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(26.2094F, 11.4886F, -2.8784F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(2.0394F, 15.2062F, -3.8064F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(-1.4831F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-1.8411F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(-3.5227F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-12.6335F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-34.1535F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(-37.019F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-34.6006F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(-16.1642F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(-13.7433F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-22.2136F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(-38.3311F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2333F, KeyframeAnimations.degreeVec(-48.166F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.degreeVec(-47.2005F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3667F, KeyframeAnimations.degreeVec(-33.2876F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-31.3381F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4333F, KeyframeAnimations.degreeVec(-34.4208F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(-40.1421F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(-43.2224F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.degreeVec(-39.585F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.degreeVec(-10.7084F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.degreeVec(-5.7994F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(-1.6466F, 13.0863F, -3.2759F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0333F, KeyframeAnimations.degreeVec(-1.0862F, 3.5984F, -0.9012F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1333F, KeyframeAnimations.degreeVec(-4.2579F, 0.6687F, -0.1677F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.degreeVec(8.1634F, 0.0003F, -0.0027F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(7.4056F, 0.0003F, -0.0024F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4667F, KeyframeAnimations.degreeVec(1.3714F, 0.0001F, 0.0003F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0015F, 0.0019F, 0.0013F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.002F, 0.0027F, 0.0031F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(-6.4484F, 1.3719F, 1.7223F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-5.3085F, 1.3719F, 1.7223F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(14.1416F, 1.3719F, 1.7223F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(14.4598F, 1.3719F, 1.7223F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(19.6027F, 1.3719F, 1.7223F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0333F, KeyframeAnimations.degreeVec(18.0173F, 0.808F, 1.0139F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(12.4097F, 0.6125F, 0.7684F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.degreeVec(-7.2294F, 0.3873F, 0.4844F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.degreeVec(-12.1544F, 0.3185F, 0.3953F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(-14.0896F, 0.2536F, 0.3158F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.degreeVec(-11.2969F, 0.1399F, 0.1718F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4667F, KeyframeAnimations.degreeVec(-0.7774F, 0.0083F, 0.0101F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.002F, 0.0027F, 0.0031F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0124F, -0.0316F, -0.005F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(-1.6945F, 2.9088F, -0.7914F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(-13.6504F, 23.5047F, -6.2976F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(-14.4486F, 24.8848F, -6.6653F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(-14.0437F, 24.1856F, -6.4782F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-11.3278F, 19.5064F, -5.2277F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.degreeVec(-1.4923F, 2.5589F, -0.6993F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.degreeVec(0.0124F, -0.0316F, -0.005F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0032F, -0.0021F, 0.0024F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(2.2781F, -2.983F, 6.2163F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(10.1474F, -13.2629F, 27.6606F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(11.5048F, -15.0349F, 31.363F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(11.1829F, -14.6171F, 30.4862F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(9.0215F, -11.7877F, 24.5875F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.degreeVec(1.1987F, -1.5654F, 3.2623F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.degreeVec(0.0032F, -0.0021F, 0.0024F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(-2.0804F, 0.3836F, 3.5893F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(-16.6625F, 3.0962F, 28.7301F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(-17.6396F, 3.2769F, 30.4157F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(-17.1465F, 3.1857F, 29.5643F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-13.8277F, 2.5697F, 23.8453F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.degreeVec(-1.8345F, 0.3375F, 3.1604F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0004F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(2.756F, 0.0264F, -0.2264F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(25.8635F, 0.2585F, -2.1256F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(30.9045F, 0.3097F, -2.5375F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(31.6419F, 0.3187F, -2.5994F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(26.7256F, -3.1352F, -0.4066F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(28.9902F, -1.2002F, 0.7305F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(26.1872F, -5.7474F, 0.4492F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(16.9124F, -6.6232F, -5.7215F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(20.0672F, -5.1679F, -8.3497F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(27.6921F, -1.9578F, -10.2093F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(10.0265F, 0.3089F, -8.5218F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-12.8346F, 0.7258F, -4.2842F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-17.1795F, 1.609F, 0.3728F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-30.614F, 3.9873F, 3.4337F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(-64.0393F, 6.9992F, 0.9903F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-53.3759F, 0.4504F, 0.7251F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(-62.9081F, -3.7721F, -1.2396F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(-42.7604F, -3.1357F, 3.0955F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(-26.3041F, -3.0441F, -0.2689F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-19.7051F, -2.1864F, -2.51F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(-25.4465F, -2.9736F, -2.2262F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2333F, KeyframeAnimations.degreeVec(-34.2529F, -3.9299F, -1.7652F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.degreeVec(-45.5349F, -4.4715F, -1.4699F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(-53.7614F, -4.2427F, -1.6541F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.degreeVec(-57.8122F, -3.5793F, -1.9519F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3667F, KeyframeAnimations.degreeVec(-57.2577F, -2.6215F, -2.0718F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-47.2426F, -1.3963F, -2.1796F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4333F, KeyframeAnimations.degreeVec(-34.7719F, -0.1412F, -2.136F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(-33.1511F, 0.3193F, -1.8936F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(-40.2676F, -0.1152F, -1.7565F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.degreeVec(-49.7083F, -0.6082F, -1.2211F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(-58.1536F, -0.6338F, 0.9691F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.degreeVec(-62.3403F, -0.4399F, 2.2734F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(-61.6782F, -0.263F, 1.4975F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(-58.5072F, -0.1996F, 1.2185F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(-45.3249F, -0.0548F, 0.4591F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9667F, KeyframeAnimations.degreeVec(-8.2631F, 0.8072F, -0.8153F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-1.2644F, 1.0774F, -0.9349F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0333F, KeyframeAnimations.degreeVec(2.8045F, 1.315F, -0.982F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0667F, KeyframeAnimations.degreeVec(4.4582F, 1.5081F, -0.977F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(3.5999F, 1.633F, -0.9666F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.degreeVec(-11.1619F, 1.4104F, -1.2093F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(-12.8827F, 1.1135F, -1.2974F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(-10.7231F, 0.7701F, -1.3013F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.degreeVec(-1.0755F, 0.1856F, -1.0925F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(1.7066F, 0.0137F, -0.9193F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.3392F, 0.0009F, -0.3039F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.posVec(0.2235F, -1.647F, -2.8401F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.posVec(0.0005F, -0.9174F, -1.0059F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.posVec(-0.0039F, -0.1017F, 0.0576F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.posVec(0.3917F, 1.9636F, 1.7985F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.posVec(0.1096F, 11.6181F, -2.188F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.posVec(-0.5692F, 10.453F, 0.8731F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.posVec(-0.6956F, 5.7003F, 5.3432F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.posVec(0.111F, 2.9542F, 4.073F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.posVec(-0.265F, 6.3457F, 1.6462F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.posVec(0.0536F, 3.781F, 2.8541F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2333F, KeyframeAnimations.posVec(0.1771F, 6.7032F, -1.7193F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.posVec(-0.2948F, 5.0619F, 2.302F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.posVec(-0.2526F, 3.3547F, 1.2449F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.posVec(-0.2816F, 8.821F, -3.4674F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.posVec(0.0437F, 7.6219F, 0.2881F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.posVec(0.1126F, 2.1397F, -0.7833F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.posVec(0.4066F, 0.5096F, 2.0897F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0149F, 0.0018F, 0.0013F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(-4.2721F, 0.7794F, 1.6866F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-19.3428F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(-22.0359F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(-27.3193F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(-21.9659F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-25.83F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-19.3288F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(9.3026F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(15.8104F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(14.5141F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(8.621F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(-5.5376F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(-22.1828F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-30.2038F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(15.8104F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2333F, KeyframeAnimations.degreeVec(15.1617F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.degreeVec(11.597F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(5.5244F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-16.6008F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4333F, KeyframeAnimations.degreeVec(-21.5636F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(-23.4668F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.degreeVec(8.657F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.degreeVec(3.8725F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(-19.703F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(-21.9729F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(-17.1639F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0667F, KeyframeAnimations.degreeVec(-9.7283F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(-8.3062F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.degreeVec(-18.1887F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(-19.3358F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.degreeVec(-15.5057F, 2.4059F, 5.2076F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4667F, KeyframeAnimations.degreeVec(-1.0847F, 0.169F, 0.3609F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(-0.0149F, 0.0018F, 0.0013F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static void addBELCH_23(AnimationDefinition.Builder builder) {
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, -2.3765F, -0.0021F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.posVec(0.0F, -2.3889F, -0.0485F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.posVec(0.0F, -0.804F, 0.0527F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.posVec(0.0F, -2.4562F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.posVec(0.0F, -1.9692F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.6F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.scaleVec(1.0F, 0.7485F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.scaleVec(1.0F, 0.2815F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.scaleVec(1.0F, 0.4356F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.scaleVec(1.0F, 1.1888F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.scaleVec(1.0F, 1.5943F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.scaleVec(1.0F, 1.5891F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.scaleVec(1.0F, 1.372F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.scaleVec(1.0F, 0.9688F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.scaleVec(1.0F, 0.7517F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2333F, KeyframeAnimations.scaleVec(1.0F, 1.5871F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.scaleVec(1.0F, 1.3252F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.scaleVec(1.0F, 0.8388F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.scaleVec(1.0F, 0.5769F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.scaleVec(1.0F, 0.6417F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.scaleVec(1.0F, 0.9065F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.scaleVec(1.0F, 1.3917F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.scaleVec(1.0F, 1.7769F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.scaleVec(1.0F, 1.6034F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.scaleVec(1.0F, 0.8397F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.scaleVec(1.0F, 0.6661F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.scaleVec(1.0F, 0.7008F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.scaleVec(1.0F, 0.9653F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.scaleVec(1.0F, 0.9519F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1333F, KeyframeAnimations.scaleVec(1.0F, 0.7595F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.scaleVec(1.0F, 0.7426F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.scaleVec(1.0F, 0.7365F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("center_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.6F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.scaleVec(1.0F, 0.7485F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.scaleVec(1.0F, 0.2815F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.scaleVec(1.0F, 0.4356F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.scaleVec(1.0F, 1.1888F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.scaleVec(1.0F, 1.5943F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.scaleVec(1.0F, 1.5891F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.scaleVec(1.0F, 1.372F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.scaleVec(1.0F, 0.9688F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.scaleVec(1.0F, 0.7517F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2333F, KeyframeAnimations.scaleVec(1.0F, 1.5871F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.scaleVec(1.0F, 1.3252F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.scaleVec(1.0F, 0.8388F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.scaleVec(1.0F, 0.5769F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.scaleVec(1.0F, 0.6417F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.scaleVec(1.0F, 0.9065F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.scaleVec(1.0F, 1.3917F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.scaleVec(1.0F, 1.7769F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.scaleVec(1.0F, 1.6034F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.scaleVec(1.0F, 0.8397F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.scaleVec(1.0F, 0.6661F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.scaleVec(1.0F, 0.7008F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.scaleVec(1.0F, 0.9653F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.scaleVec(1.0F, 0.9519F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1333F, KeyframeAnimations.scaleVec(1.0F, 0.7595F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.scaleVec(1.0F, 0.7426F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.scaleVec(1.0F, 0.7365F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.6F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.scaleVec(1.0F, 0.7485F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.scaleVec(1.0F, 0.2815F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.scaleVec(1.0F, 0.4356F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.scaleVec(1.0F, 1.1888F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.scaleVec(1.0F, 1.5943F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.scaleVec(1.0F, 1.5891F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.scaleVec(1.0F, 1.372F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.scaleVec(1.0F, 0.9688F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.scaleVec(1.0F, 0.7517F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2333F, KeyframeAnimations.scaleVec(1.0F, 1.5871F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.scaleVec(1.0F, 1.3252F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.scaleVec(1.0F, 0.8388F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.scaleVec(1.0F, 0.5769F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.scaleVec(1.0F, 0.6417F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.scaleVec(1.0F, 0.9065F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.scaleVec(1.0F, 1.3917F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.scaleVec(1.0F, 1.7769F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.scaleVec(1.0F, 1.6034F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.scaleVec(1.0F, 0.8397F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.scaleVec(1.0F, 0.6661F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.scaleVec(1.0F, 0.7008F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.scaleVec(1.0F, 0.9653F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.scaleVec(1.0F, 0.9519F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1333F, KeyframeAnimations.scaleVec(1.0F, 0.7595F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.scaleVec(1.0F, 0.7426F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.scaleVec(1.0F, 0.7365F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0123F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(0.0123F, 0.0F, 1.0352F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-1.9334F, 0.0261F, 5.8642F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(0.0123F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(5.603F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2333F, KeyframeAnimations.degreeVec(-0.0157F, 0.0F, 0.0944F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.degreeVec(6.5766F, -0.0017F, 0.091F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.degreeVec(7.796F, -0.002F, 0.0805F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.degreeVec(13.3561F, -0.0008F, 0.0668F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(11.9135F, -0.003F, 0.063F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9667F, KeyframeAnimations.degreeVec(-0.9284F, 0.0003F, 0.042F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.degreeVec(-2.226F, 0.0004F, 0.021F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(0.1627F, 0.0F, 0.014F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0123F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0026F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.posVec(2.1451F, -0.1219F, 0.7149F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, -0.0044F, -0.4305F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.posVec(0.0084F, -0.0543F, -1.5132F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.posVec(0.0336F, -0.0083F, -0.5958F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.posVec(0.021F, -0.567F, -4.8469F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.posVec(0.0126F, -0.01F, 0.6579F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0026F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(0.0219F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-3.4548F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(3.6736F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.degreeVec(4.7304F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.degreeVec(8.0054F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(6.7823F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(9.3206F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8333F, KeyframeAnimations.degreeVec(5.8927F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1333F, KeyframeAnimations.degreeVec(-0.5237F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0219F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.8F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.posVec(0.0F, -0.0085F, 0.5974F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.posVec(0.0F, -0.2036F, -2.9174F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.posVec(0.0F, -0.2332F, -3.1208F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.posVec(0.0F, -0.0021F, 0.2958F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static AnimationDefinition buildBELCH() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(2.5F);
        addBELCH_22(builder);
        addBELCH_23(builder);
        return builder.build();
    }

    private static void addSHOCKWAVE_24(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(-6.2446F, 0.0F, 0.0399F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(-6.2446F, 2.1849F, 0.0596F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(-6.2446F, 0.0F, 0.0827F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(-6.2446F, 2.1849F, 0.1062F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-6.2446F, 0.0F, 0.1414F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-6.2446F, 2.1849F, 0.1637F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-6.2446F, 0.0F, 0.1841F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-6.2446F, 2.1849F, 0.2042F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-6.2446F, 0.0F, 0.2347F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(-6.2446F, 1.6066F, 0.276F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(-6.2446F, 0.004F, 0.2925F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(-6.2446F, 2.1496F, 0.2994F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(-6.2336F, 0.2868F, 0.2966F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4333F, KeyframeAnimations.degreeVec(-6.2414F, 1.5902F, 0.2986F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(-6.1579F, -0.008F, 0.2774F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(-5.7596F, 2.1586F, 0.1759F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(-6.1431F, 0.5537F, 0.2736F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(-2.4158F, 1.9723F, -0.6755F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(-2.4141F, -0.0633F, -0.8131F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2333F, KeyframeAnimations.degreeVec(-2.2732F, 0.2346F, -0.7656F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.degreeVec(-0.0055F, 0.0F, -0.0018F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.posVec(-0.001F, 2.5247F, 0.0677F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.posVec(-0.0157F, 0.0477F, 0.1087F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.posVec(-0.023F, 2.301F, 0.0813F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.posVec(-0.0364F, 1.7341F, -0.0211F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(-0.0141F, 2.993F, -0.6605F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.posVec(-0.017F, 2.3627F, -0.6618F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.posVec(-0.0144F, 3.8794F, -0.6606F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2333F, KeyframeAnimations.posVec(-0.0135F, 3.2189F, -0.5999F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.posVec(-0.0042F, -1.6764F, -0.1221F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.posVec(0.0001F, -0.0831F, 0.0004F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("spine", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(4.5405F, 0.9735F, 0.2909F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(6.036F, 2.6878F, 1.1192F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(13.2016F, 2.7181F, 1.4206F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(11.3127F, 1.7249F, 0.3802F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(16.6061F, 2.7183F, 1.2842F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(11.3127F, 1.7249F, 0.3802F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.degreeVec(19.0239F, 1.7371F, 0.4362F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3667F, KeyframeAnimations.degreeVec(3.286F, -0.23F, 1.339F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.degreeVec(-8.1891F, -0.5607F, 1.3601F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.degreeVec(-14.872F, -0.5639F, 1.7339F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(-17.6127F, 0.4432F, 4.0691F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(-17.6127F, -0.5671F, 3.3704F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0333F, KeyframeAnimations.degreeVec(-17.6127F, 0.4432F, 4.0691F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1333F, KeyframeAnimations.degreeVec(-17.6127F, -0.5671F, 3.3704F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.degreeVec(-17.6127F, 0.4432F, 4.0691F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(-17.6127F, -0.5671F, 3.3704F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(-17.6127F, 0.4432F, 4.0691F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4667F, KeyframeAnimations.degreeVec(-17.6127F, -0.5671F, 3.3704F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.degreeVec(-17.6127F, 0.4432F, 4.0691F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.6F, KeyframeAnimations.degreeVec(-17.6127F, -0.5671F, 3.3704F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8F, KeyframeAnimations.degreeVec(-17.6127F, 0.459F, 4.1097F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8667F, KeyframeAnimations.degreeVec(-17.6127F, -0.5671F, 3.3704F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9333F, KeyframeAnimations.degreeVec(-17.6127F, 0.4432F, 4.0691F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0F, KeyframeAnimations.degreeVec(-17.6127F, -0.5671F, 3.3704F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(-16.9275F, 0.4383F, 4.0234F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(2.6067F, 0.1582F, 1.4528F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6F, KeyframeAnimations.degreeVec(6.8565F, 0.0434F, 0.3983F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("spine", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(1.2667F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.posVec(-0.0466F, -3.9474F, -0.2645F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(-4.9915F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(-4.9354F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(-1.7821F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0002F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.posVec(0.0F, 0.0949F, 2.0963F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.posVec(0.0F, 0.0002F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(-3.1269F, 0.8836F, -1.1294F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(-25.7177F, 7.1486F, -9.9402F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(-28.1528F, 6.3305F, -13.7561F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2333F, KeyframeAnimations.degreeVec(-32.5971F, 6.3322F, -13.7575F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(-54.1458F, 6.3322F, -12.0084F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.degreeVec(-80.6064F, 6.7062F, -4.5332F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1333F, KeyframeAnimations.degreeVec(-144.1658F, 9.4898F, -1.6603F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(-156.6524F, 11.2925F, -2.9026F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(-164.1158F, 13.0609F, -4.3073F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.6333F, KeyframeAnimations.degreeVec(-163.9869F, 15.7784F, -6.9987F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1667F, KeyframeAnimations.degreeVec(-162.7576F, 16.2971F, -7.5234F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(-158.3261F, 15.9959F, -7.4129F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2333F, KeyframeAnimations.degreeVec(-141.9617F, 14.9554F, -7.0279F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.degreeVec(-120.9049F, 13.6987F, -6.5512F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(-29.6762F, 8.2669F, -4.1731F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.degreeVec(-15.0969F, 7.2109F, -3.6624F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4667F, KeyframeAnimations.degreeVec(-5.6302F, 6.3949F, -3.264F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5F, KeyframeAnimations.degreeVec(0.6536F, 5.767F, -2.946F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5667F, KeyframeAnimations.degreeVec(6.235F, 4.7913F, -2.4316F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6667F, KeyframeAnimations.degreeVec(5.9773F, 2.9137F, -1.4597F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.posVec(0.0212F, 3.784F, 0.0487F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.posVec(0.4624F, -3.005F, -3.255F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.posVec(0.2841F, -3.4633F, -3.8411F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.posVec(0.4641F, 3.6822F, -3.5909F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.posVec(2.1994F, 15.6113F, -5.1072F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.posVec(2.2695F, 15.8564F, -5.1632F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.posVec(1.0879F, 2.0789F, -2.7802F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(2.3064F, -0.7347F, -4.4115F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(10.9891F, -3.5007F, -21.0195F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(11.6335F, -3.706F, -22.2521F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(11.6335F, 4.1481F, -22.2522F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(11.6335F, -3.706F, -22.2521F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(11.6335F, 4.1481F, -22.2522F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(11.6335F, -3.706F, -22.2522F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(11.6335F, -3.706F, -26.4214F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(11.6335F, -2.2996F, -32.2F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0333F, KeyframeAnimations.degreeVec(11.6335F, -7.0665F, -32.4027F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1333F, KeyframeAnimations.degreeVec(11.6335F, -3.706F, -27.3708F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(11.6335F, -7.6888F, -15.7018F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(11.6335F, -3.706F, -4.6965F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(11.6335F, -7.6888F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.6F, KeyframeAnimations.degreeVec(11.6335F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.7F, KeyframeAnimations.degreeVec(11.6335F, -8.1159F, -1.3565F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8F, KeyframeAnimations.degreeVec(11.6335F, -3.6832F, -1.3728F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9F, KeyframeAnimations.degreeVec(11.6335F, -7.6888F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0F, KeyframeAnimations.degreeVec(11.6335F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1F, KeyframeAnimations.degreeVec(11.6335F, -7.9276F, -1.1319F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2333F, KeyframeAnimations.degreeVec(9.6712F, -3.2844F, -0.2856F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.degreeVec(-0.8351F, -1.1073F, 0.5539F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7333F, KeyframeAnimations.degreeVec(1.5707F, -0.3372F, 0.3751F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.degreeVec(0.9482F, -0.1465F, 0.1803F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0003F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(2.569F, -1.6489F, -4.0327F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(12.771F, -8.1962F, -20.0447F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.degreeVec(12.9599F, -8.3174F, -21.2631F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3667F, KeyframeAnimations.degreeVec(12.9599F, -8.3174F, -19.0473F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4333F, KeyframeAnimations.degreeVec(12.9599F, -8.3174F, -9.2977F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(12.9599F, -8.3174F, -7.0819F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2333F, KeyframeAnimations.degreeVec(12.5345F, -8.3174F, -6.6332F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(4.8905F, -8.3174F, -2.1658F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5333F, KeyframeAnimations.degreeVec(2.273F, -7.4524F, -0.959F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7667F, KeyframeAnimations.degreeVec(0.0419F, -0.2328F, -0.0173F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.degreeVec(-0.0003F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0002F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.posVec(-0.1345F, 1.4839F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.posVec(0.0F, 0.0002F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0023F, -0.0014F, 0.0002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(2.7828F, -2.4626F, 4.2846F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(15.017F, -13.2915F, 23.136F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(17.7975F, -15.7527F, 27.4204F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(17.7975F, -15.7527F, 27.4204F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(19.7067F, -12.175F, 12.2848F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(23.2524F, -5.5307F, -15.8242F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(25.1616F, -1.953F, -30.9598F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(24.879F, -1.9311F, -30.6121F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.degreeVec(21.2765F, -1.6516F, -26.179F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(8.9851F, -0.6982F, -11.0536F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5667F, KeyframeAnimations.degreeVec(3.2714F, -0.255F, -4.0227F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.degreeVec(0.0023F, -0.0014F, 0.0002F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0044F, 0.0008F, 0.0274F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(2.8413F, 4.1107F, -5.0963F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(15.3626F, 22.1943F, -27.6403F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(18.2084F, 26.3042F, -32.7639F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(18.2084F, 26.3042F, -32.7639F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(7.8284F, 23.9039F, -15.8442F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(-11.4487F, 19.4461F, 15.578F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(-21.8286F, 17.0458F, 32.4976F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(-21.5835F, 16.8544F, 32.1329F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.degreeVec(-18.4585F, 14.4138F, 27.4835F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(-7.7965F, 6.0865F, 11.6204F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5667F, KeyframeAnimations.degreeVec(-2.8402F, 2.2156F, 4.2465F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.degreeVec(-0.0044F, 0.0008F, 0.0274F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0007F, -0.0019F, -0.023F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(-4.8456F, 5.7269F, -10.7639F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-4.8456F, 5.7269F, -10.7639F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(2.1543F, 8.5765F, 6.8891F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(15.1541F, 13.8687F, 39.6734F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(22.154F, 16.7183F, 57.3265F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(21.9052F, 16.5306F, 56.6824F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3F, KeyframeAnimations.degreeVec(16.0426F, 12.1058F, 41.5057F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(7.9102F, 5.9678F, 20.4529F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.degreeVec(6.3892F, 4.8198F, 16.5152F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6667F, KeyframeAnimations.degreeVec(1.012F, 0.7614F, 2.5951F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.degreeVec(0.0007F, -0.0019F, -0.023F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0001F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(-3.5039F, 1.266F, -0.6773F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(-28.6737F, 10.1616F, -5.2456F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-29.6276F, 10.7764F, -4.0454F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(-26.5874F, 11.1863F, -2.158F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-29.7377F, 11.8667F, -0.7553F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.degreeVec(-37.8325F, 11.8667F, -0.7553F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(-54.6398F, 11.8667F, -2.5044F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.degreeVec(-81.1004F, 11.4927F, -9.9797F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1333F, KeyframeAnimations.degreeVec(-144.6598F, 8.7091F, -12.8525F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(-157.1464F, 6.9064F, -11.6102F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4333F, KeyframeAnimations.degreeVec(-164.9847F, 4.7137F, -9.8478F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(-154.578F, 6.021F, -10.0504F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1667F, KeyframeAnimations.degreeVec(-154.3453F, 5.4582F, -7.9119F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(-147.6939F, 5.0465F, -8.3025F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.degreeVec(-110.4413F, 3.7539F, -10.578F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(-23.7143F, 0.962F, -15.8031F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.degreeVec(-14.0094F, 0.5703F, -16.324F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4667F, KeyframeAnimations.degreeVec(-9.1941F, 0.339F, -13.2712F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5F, KeyframeAnimations.degreeVec(-5.4216F, 0.18F, -7.3485F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5333F, KeyframeAnimations.degreeVec(-3.0714F, 0.0303F, -4.1196F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6667F, KeyframeAnimations.degreeVec(-0.0549F, -0.1769F, -2.0274F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.degreeVec(-0.0001F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.posVec(-0.1701F, 5.1788F, 0.1627F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.posVec(-3.6322F, -2.908F, -3.2313F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.posVec(-3.2094F, -3.3734F, -3.891F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.posVec(-0.505F, -3.3635F, -3.8933F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3667F, KeyframeAnimations.posVec(-0.2942F, -2.5227F, -3.7433F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.posVec(-0.464F, 3.6822F, -3.591F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.posVec(-2.1991F, 15.6115F, -5.1073F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4333F, KeyframeAnimations.posVec(-2.3092F, 16.2374F, -5.2435F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(-1.5494F, 20.3122F, -6.3009F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1667F, KeyframeAnimations.posVec(-0.8092F, 20.3188F, -6.3013F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.posVec(-0.444F, 14.3845F, -4.4327F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.posVec(-0.0463F, 2.2635F, -0.8844F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0001F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(6.34F, 3.0744F, 3.4293F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(28.2032F, 13.6767F, 15.2557F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(31.9792F, 15.5078F, 17.2982F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(31.9792F, 5.1895F, 17.2982F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(31.9792F, 15.5078F, 17.2982F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(31.9792F, 7.6537F, 16.9633F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(31.9792F, 15.5078F, 16.9633F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(31.9792F, 15.5078F, 21.1325F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(31.9792F, 14.1014F, 26.9111F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0333F, KeyframeAnimations.degreeVec(31.9792F, 18.8683F, 27.0637F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1333F, KeyframeAnimations.degreeVec(31.9792F, 15.5078F, 21.4228F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(31.9792F, 19.4906F, 8.5297F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(31.9724F, 16.6633F, 5.1844F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.degreeVec(31.9423F, 4.2234F, -0.7734F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(31.9355F, 1.3962F, -3.1347F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(31.9792F, 2.6707F, -4.1878F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.7F, KeyframeAnimations.degreeVec(31.6904F, 0.2348F, -3.1557F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.7667F, KeyframeAnimations.degreeVec(31.7548F, -3.6355F, -3.1902F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8667F, KeyframeAnimations.degreeVec(31.9092F, 1.3986F, -3.266F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9667F, KeyframeAnimations.degreeVec(31.8882F, -3.6876F, -3.3629F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0667F, KeyframeAnimations.degreeVec(31.7407F, 0.9562F, -3.4717F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1667F, KeyframeAnimations.degreeVec(31.0379F, -3.6876F, -3.5835F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3667F, KeyframeAnimations.degreeVec(-2.4293F, 11.5244F, -3.7801F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.degreeVec(-5.9705F, 14.0857F, -3.8279F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4667F, KeyframeAnimations.degreeVec(-2.1489F, 14.7152F, -3.847F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5667F, KeyframeAnimations.degreeVec(26.9546F, 15.4803F, -3.881F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6333F, KeyframeAnimations.degreeVec(28.4965F, 14.3591F, -3.5957F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7667F, KeyframeAnimations.degreeVec(2.2798F, 1.1487F, -0.2877F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.degreeVec(0.0001F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0002F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(4.1228F, 0.4F, 4.7178F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(13.3582F, 1.2959F, 16.459F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(14.1416F, 1.3719F, 20.5061F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3333F, KeyframeAnimations.degreeVec(14.1416F, 1.3719F, 21.0839F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3667F, KeyframeAnimations.degreeVec(14.1416F, 1.3719F, 18.8681F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4333F, KeyframeAnimations.degreeVec(14.1416F, 1.3719F, 9.1185F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(14.1416F, 1.3719F, 6.9027F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4333F, KeyframeAnimations.degreeVec(14.1416F, 1.3719F, 6.9027F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(14.1416F, 1.3719F, 5.173F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1667F, KeyframeAnimations.degreeVec(14.1416F, 1.3719F, 5.173F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5333F, KeyframeAnimations.degreeVec(12.6709F, 1.2292F, 1.3296F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7667F, KeyframeAnimations.degreeVec(0.3958F, 0.0385F, 0.0332F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.degreeVec(-0.0002F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_wrist", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.posVec(0.0869F, 1.4421F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0162F, -0.033F, -0.0088F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(-2.6247F, 4.5166F, -1.2246F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-13.1882F, 22.7151F, -6.0879F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-14.4489F, 24.8869F, -6.6683F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(-13.7566F, 23.5744F, 9.4189F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(-12.4709F, 21.1368F, 39.295F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(-11.7786F, 19.8243F, 55.3821F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1667F, KeyframeAnimations.degreeVec(-11.7786F, 19.8243F, 55.3821F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(-11.9764F, 20.1993F, 50.7858F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(-14.3153F, 24.6337F, -3.5642F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.degreeVec(-14.4313F, 24.8536F, -6.2596F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5667F, KeyframeAnimations.degreeVec(-11.3244F, 19.5042F, -5.2298F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7333F, KeyframeAnimations.degreeVec(-1.4882F, 2.5587F, -0.7014F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.degreeVec(0.0162F, -0.033F, -0.0088F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(1.0029F, -0.7486F, 2.7335F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(9.4063F, -9.2954F, 25.6384F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(11.5072F, -15.039F, 31.3647F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(1.006F, -18.8373F, 23.5464F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(-18.4961F, -23.9118F, 9.0266F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(-28.9972F, -26.4505F, 1.2083F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1667F, KeyframeAnimations.degreeVec(-28.9972F, -26.4505F, 1.2083F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(-25.9969F, -25.6052F, 3.4421F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(9.4809F, -16.8527F, 29.8561F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5333F, KeyframeAnimations.degreeVec(10.3104F, -12.3828F, 28.1027F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7333F, KeyframeAnimations.degreeVec(1.1968F, -1.291F, 3.262F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-1.5375F, 0.2854F, 2.651F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-17.6412F, 3.2752F, 30.4177F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(-6.5341F, -0.5804F, 17.575F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(14.0932F, -7.7408F, -6.2757F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(25.2002F, -11.5963F, -19.1183F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1667F, KeyframeAnimations.degreeVec(25.2002F, -11.5963F, -19.1184F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(22.0267F, -10.4947F, -15.449F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3333F, KeyframeAnimations.degreeVec(-5.6851F, -0.8751F, 16.5933F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(-15.498F, 2.5313F, 27.9396F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5333F, KeyframeAnimations.degreeVec(-15.8065F, 2.9346F, 27.2542F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7333F, KeyframeAnimations.degreeVec(-1.8347F, 0.3406F, 3.1634F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-13.1139F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(0.0266F, 4.3538F, -7.9096F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(1.3244F, 1.678F, -9.0405F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(2.6349F, 1.7494F, -10.5853F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(3.9982F, -0.5733F, -11.091F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(4.0434F, 0.3149F, -12.2336F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(5.2506F, -1.7072F, -12.642F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(6.3449F, -1.1657F, -13.9336F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(9.3083F, -2.5703F, -14.1487F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(9.4156F, -0.8837F, -14.5974F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(5.8829F, -4.1829F, -14.7075F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0667F, KeyframeAnimations.degreeVec(12.1976F, -0.7971F, -14.3778F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(7.9727F, -0.7701F, -15.1975F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(4.8408F, -4.3974F, -13.7627F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.degreeVec(1.0536F, -1.2919F, -13.0151F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3667F, KeyframeAnimations.degreeVec(5.3388F, -0.9598F, -4.6331F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4333F, KeyframeAnimations.degreeVec(3.164F, -3.3741F, -2.4069F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(2.1273F, -1.0003F, -3.4253F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(-2.5919F, -4.2415F, -4.4152F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(-7.3509F, -2.4451F, -5.8598F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(-21.0137F, -3.3158F, -9.0768F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0333F, KeyframeAnimations.degreeVec(-35.3622F, -1.3579F, -10.5266F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1333F, KeyframeAnimations.degreeVec(-42.2394F, -2.2328F, -7.1731F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.degreeVec(-48.7833F, -0.3667F, -10.1515F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(-51.67F, -1.4019F, -7.0375F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4F, KeyframeAnimations.degreeVec(-53.8028F, 0.0788F, -9.8963F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4667F, KeyframeAnimations.degreeVec(-54.3941F, -1.2488F, -6.6998F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.degreeVec(-55.5412F, -0.318F, -9.7014F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.6F, KeyframeAnimations.degreeVec(-56.3369F, -1.827F, -6.561F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.6667F, KeyframeAnimations.degreeVec(-57.2422F, -0.5745F, -9.5437F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.7333F, KeyframeAnimations.degreeVec(-55.938F, -2.0956F, -6.4334F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8F, KeyframeAnimations.degreeVec(-55.7016F, -0.5247F, -9.4967F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8667F, KeyframeAnimations.degreeVec(-55.5778F, -1.6386F, -6.818F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9333F, KeyframeAnimations.degreeVec(-55.7714F, -0.5552F, -9.7444F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0F, KeyframeAnimations.degreeVec(-56.5983F, -1.8517F, -6.5451F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0667F, KeyframeAnimations.degreeVec(-57.0614F, -0.4536F, -9.5253F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(-56.0476F, 0.4005F, -8.9947F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(-24.7192F, -1.0639F, -2.7597F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4667F, KeyframeAnimations.degreeVec(-18.6566F, -0.7371F, -1.7429F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6333F, KeyframeAnimations.degreeVec(-17.6162F, -0.1456F, -0.4078F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.degreeVec(-13.1594F, -0.0005F, 0.002F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.posVec(0.1911F, 6.7156F, -1.1005F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.3F, KeyframeAnimations.posVec(0.1427F, 6.8063F, -0.8647F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.posVec(-0.0065F, 6.1742F, -2.8397F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.posVec(-0.6794F, 9.7396F, 0.8938F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.posVec(-0.9637F, 9.6601F, -0.5048F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.posVec(-1.0885F, 11.285F, 1.9715F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3667F, KeyframeAnimations.posVec(-0.3653F, 4.4587F, 3.1381F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5667F, KeyframeAnimations.posVec(-0.0686F, 0.8886F, 0.9628F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static void addSHOCKWAVE_25(AnimationDefinition.Builder builder) {
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.012F, 0.0003F, 0.0005F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-3.1892F, 0.4933F, 1.0678F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0F, KeyframeAnimations.degreeVec(-18.272F, 2.8336F, 6.1345F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-19.3428F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4333F, KeyframeAnimations.degreeVec(-16.5722F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(-4.3815F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.degreeVec(-1.6109F, 2.9997F, 6.4942F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.degreeVec(-1.364F, 2.5365F, 5.4914F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(-0.5829F, 1.0712F, 2.319F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.degreeVec(-0.012F, 0.0003F, 0.0005F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -4.528F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.posVec(0.0F, -6.9842F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.posVec(0.0F, -6.6049F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.posVec(0.0F, -4.528F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(1.5667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.scaleVec(1.0F, 0.746F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.scaleVec(1.0F, 0.2744F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.scaleVec(1.0F, 0.0204F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("center_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(1.5667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.scaleVec(1.0F, 0.7596F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.scaleVec(1.0F, 0.3132F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.scaleVec(1.0F, 0.0728F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.scaleVec(1.0F, 0.0728F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(1.5667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.scaleVec(1.0F, 0.746F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.scaleVec(1.0F, 0.2744F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.scaleVec(1.0F, 0.0204F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7333F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0123F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(0.0123F, 0.0F, 2.3712F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(0.0123F, 0.0F, 8.2815F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(0.0123F, 0.0F, 7.7447F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.degreeVec(0.0123F, 0.0F, 1.3252F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.degreeVec(0.0123F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.posVec(1.182F, 0.3603F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.posVec(3.0248F, 0.8284F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.posVec(2.8299F, 0.7879F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5333F, KeyframeAnimations.posVec(0.2146F, 0.073F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0219F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(0.0219F, 0.0F, -2.1316F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(0.0219F, 0.0F, -7.7558F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(0.0219F, 0.0F, -7.7105F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.degreeVec(0.0219F, 0.0F, -1.3194F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.degreeVec(0.0219F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6667F, KeyframeAnimations.posVec(-1.2287F, 0.4568F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9667F, KeyframeAnimations.posVec(-3.0115F, 0.8303F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.posVec(-2.8175F, 0.7896F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static AnimationDefinition buildSHOCKWAVE() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(3.8333F);
        addSHOCKWAVE_24(builder);
        addSHOCKWAVE_25(builder);
        return builder.build();
    }

    private static void addSTAGGERED_26(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-17.0875F, 8.5761F, -4.2183F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-9.7271F, 25.499F, 6.9477F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(-6.8205F, 30.3468F, 4.6036F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(0.5323F, 30.2902F, 7.705F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(2.68F, 30.1559F, 12.6478F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(2.5604F, 28.2082F, 23.4186F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(2.3381F, 24.4661F, 36.6875F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(2.2186F, 21.5093F, 43.1734F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(2.3105F, 20.0375F, 38.6443F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(2.9088F, 18.4192F, 18.2919F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(3.3226F, 18.2257F, 13.055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.degreeVec(8.2238F, 18.4672F, 9.91F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(5.5418F, 19.7736F, 10.6911F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(3.4611F, 18.2874F, 12.402F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.degreeVec(5.9624F, 17.7659F, 13.3375F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.degreeVec(8.6786F, 18.8535F, 9.8167F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8333F, KeyframeAnimations.degreeVec(12.0876F, 20.9757F, 8.5128F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0667F, KeyframeAnimations.degreeVec(-2.9348F, 12.1472F, 5.8258F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1667F, KeyframeAnimations.degreeVec(-7.0815F, 8.0964F, 1.2268F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.degreeVec(-8.7816F, 2.9849F, -4.5496F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7667F, KeyframeAnimations.degreeVec(-0.0151F, 0.0011F, -0.0058F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.degreeVec(0.0001F, -0.0001F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -0.0002F, -0.0003F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.posVec(0.0649F, -2.2706F, 3.6986F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.posVec(0.1078F, -1.2519F, 9.2557F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.posVec(0.2033F, 1.6477F, 9.4827F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(0.1725F, -1.5231F, 9.4706F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.posVec(-0.3335F, 0.3386F, 9.0536F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.posVec(-1.1267F, -0.3193F, 7.8424F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.posVec(-1.9805F, 1.6727F, 7.5918F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8667F, KeyframeAnimations.posVec(-1.9584F, 2.9245F, 7.0638F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0F, KeyframeAnimations.posVec(-1.2922F, 6.5576F, 2.2852F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1F, KeyframeAnimations.posVec(-1.0772F, 5.788F, 0.1061F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3333F, KeyframeAnimations.posVec(-0.582F, -0.5402F, 0.0612F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5667F, KeyframeAnimations.posVec(-0.1862F, 1.2773F, 0.0602F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.posVec(0.0001F, 0.0004F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("spine", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0001F, 0.0F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(41.8306F, -9.0707F, 6.7258F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(39.7712F, -7.6016F, 5.773F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-4.0401F, 24.4038F, -14.4943F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-6.0996F, 26.2675F, -15.4472F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(-5.6628F, 26.9365F, -11.5142F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(0.5213F, 27.317F, 3.2916F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(10.8371F, 24.3372F, -1.1062F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(30.9826F, 11.2124F, -25.2919F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(35.1774F, 8.2295F, -30.7885F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(31.7914F, 9.9082F, -30.7771F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(23.0397F, 6.5061F, -29.6629F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(23.0735F, 6.5061F, -29.6642F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.degreeVec(31.7913F, 9.9082F, -30.7771F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.degreeVec(33.1564F, 8.8961F, -30.1859F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4333F, KeyframeAnimations.degreeVec(23.1964F, 6.4781F, -29.6464F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8F, KeyframeAnimations.degreeVec(31.7913F, 9.9081F, -30.7771F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9333F, KeyframeAnimations.degreeVec(20.9463F, 5.5683F, -29.3784F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1F, KeyframeAnimations.degreeVec(-2.0986F, -2.3197F, -23.9065F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(-8.1509F, -3.0886F, -12.9588F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6F, KeyframeAnimations.degreeVec(-2.208F, -0.8361F, -1.9403F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.degreeVec(-0.0002F, -0.0001F, 0.0004F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, -0.0001F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(3.5489F, -1.0269F, -0.4329F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(17.9019F, -5.18F, -2.1834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(13.2605F, -3.837F, -1.6173F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(4.6412F, -1.343F, -0.5661F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(0.0F, -0.0001F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(-0.0632F, 0.0996F, 0.5457F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-1.2844F, 2.6778F, 3.5987F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-3.3749F, 9.9495F, 6.1531F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-5.9876F, 20.6476F, 9.0703F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(-7.2707F, 26.1338F, 10.4622F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(0.5986F, 24.4746F, 9.6794F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(15.213F, 21.3933F, 8.2261F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(23.0819F, 19.7349F, 7.4435F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2F, KeyframeAnimations.degreeVec(20.6924F, 21.2245F, 13.3181F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4667F, KeyframeAnimations.degreeVec(23.1343F, 21.2127F, 15.8531F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.degreeVec(23.0581F, 21.213F, 15.7133F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(20.3849F, 20.5867F, 12.7199F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.6F, KeyframeAnimations.degreeVec(20.1115F, 12.8887F, 12.7522F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.7667F, KeyframeAnimations.degreeVec(19.5877F, -5.1693F, 10.6627F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8333F, KeyframeAnimations.degreeVec(20.5106F, -8.9452F, 9.2033F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9667F, KeyframeAnimations.degreeVec(28.6654F, -10.5078F, 4.45F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0F, KeyframeAnimations.degreeVec(27.0842F, -10.5058F, 5.1657F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1667F, KeyframeAnimations.degreeVec(1.6785F, -10.0572F, 16.6527F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(0.0854F, -9.7922F, 17.3683F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3667F, KeyframeAnimations.degreeVec(0.0341F, -7.2929F, 14.4203F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7667F, KeyframeAnimations.degreeVec(-0.0001F, -0.2674F, 0.5939F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("shoulders", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0002F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.posVec(0.0F, -1.8574F, -7.5105F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, 0.0002F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.posVec(-0.1591F, -1.9195F, -2.2016F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.posVec(3.5118F, -2.1109F, 0.6316F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.posVec(-2.0819F, -3.6806F, -10.574F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.posVec(1.0404F, -2.0141F, -7.8208F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4667F, KeyframeAnimations.posVec(1.0408F, -2.014F, -7.8209F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8333F, KeyframeAnimations.posVec(5.2792F, -2.9512F, -8.4541F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9667F, KeyframeAnimations.posVec(4.5356F, -5.4617F, -11.3739F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1667F, KeyframeAnimations.posVec(9.1458F, -5.158F, -0.4236F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.posVec(8.8615F, -6.597F, 0.3948F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6F, KeyframeAnimations.posVec(5.1839F, -1.7709F, -0.9105F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.posVec(0.0F, 0.0002F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0002F, 0.0F, 0.0004F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-38.1152F, -6.0714F, 24.5965F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(-42.3356F, 1.7255F, 31.2414F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(-45.4432F, 12.6227F, 34.0564F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(-42.5972F, 10.3772F, 34.5016F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-37.5799F, 4.57F, 34.7025F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(-46.2779F, 4.79F, 35.7178F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(-48.7157F, 4.9602F, 34.7561F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(-47.0677F, 17.5592F, 27.0781F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(-37.6602F, 18.6723F, 19.451F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(-35.8523F, 18.9511F, 13.4088F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(-34.7214F, 19.212F, 3.0053F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-33.396F, 17.5255F, 2.1672F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-31.8745F, 8.9841F, 2.4213F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-32.4387F, -3.2713F, 0.8742F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(-37.1427F, -7.2374F, -4.8871F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-38.87F, -4.6541F, -6.0636F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-55.7978F, -1.2533F, -0.8206F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-68.0562F, 1.0901F, 1.5101F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(-71.0399F, 0.6918F, 1.8401F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(-76.2302F, 0.1646F, 1.96F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-72.9589F, -3.7549F, -1.624F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-74.175F, -5.0928F, -3.102F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(-73.8723F, -3.965F, -1.8085F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.degreeVec(-76.0235F, -3.7203F, -1.4562F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(-69.461F, -3.7614F, -1.5504F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(-66.7269F, -3.6538F, -1.6675F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.degreeVec(-61.2983F, -1.8766F, -0.9652F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2667F, KeyframeAnimations.degreeVec(-64.7447F, -2.0962F, -0.5214F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(-67.6387F, -2.2392F, -0.3795F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.degreeVec(-73.5574F, -2.4149F, -0.3063F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(-72.8819F, -3.1407F, -0.8335F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.degreeVec(-72.7281F, -1.7788F, 0.7258F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5667F, KeyframeAnimations.degreeVec(-63.2492F, 0.412F, 2.9002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.7F, KeyframeAnimations.degreeVec(-34.8567F, 12.7903F, 9.2091F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.7667F, KeyframeAnimations.degreeVec(-20.4395F, 19.1387F, 8.9063F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8F, KeyframeAnimations.degreeVec(-11.6054F, 21.4029F, 8.6253F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8667F, KeyframeAnimations.degreeVec(-1.0017F, 28.9541F, 10.967F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9333F, KeyframeAnimations.degreeVec(-10.4526F, 35.4128F, 13.4087F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9667F, KeyframeAnimations.degreeVec(-11.3382F, 35.9823F, 13.2029F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0F, KeyframeAnimations.degreeVec(-13.2252F, 34.4139F, 11.6696F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0667F, KeyframeAnimations.degreeVec(-1.1075F, 29.1791F, 9.646F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1F, KeyframeAnimations.degreeVec(-0.451F, 25.6231F, 9.3183F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1667F, KeyframeAnimations.degreeVec(4.3693F, 18.9225F, 8.6717F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(3.7307F, 16.5809F, 8.5837F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(-14.7756F, 3.79F, 9.3814F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5F, KeyframeAnimations.degreeVec(-14.8862F, 1.6156F, 8.5788F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.degreeVec(-0.4073F, 0.0047F, 0.2063F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0002F, 0.0001F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.posVec(2.2359F, 2.8247F, -2.4106F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.posVec(7.9013F, 12.9511F, -5.3646F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.posVec(8.1015F, 8.7082F, 3.7476F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(6.239F, 7.0215F, 7.5854F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.posVec(-0.178F, 0.7565F, -5.5341F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.posVec(0.3015F, -1.0234F, -7.2975F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.posVec(4.097F, 4.2442F, -17.3003F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.posVec(5.0314F, 5.1914F, -20.0544F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.posVec(4.7045F, 7.3932F, -15.8667F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.posVec(4.2874F, 10.5463F, -6.784F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.posVec(4.0463F, 10.8494F, -1.485F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1333F, KeyframeAnimations.posVec(2.0363F, 5.3376F, -8.4966F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.posVec(2.8917F, 3.3538F, -10.8239F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.posVec(1.8144F, 4.5653F, -7.986F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(1.9609F, 5.1562F, -8.1854F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.7333F, KeyframeAnimations.posVec(5.1451F, 8.1698F, 7.2362F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8667F, KeyframeAnimations.posVec(5.2724F, 8.4937F, 3.8761F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0F, KeyframeAnimations.posVec(-0.612F, -4.0618F, 4.426F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1F, KeyframeAnimations.posVec(-0.276F, -2.0626F, 2.2899F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.posVec(2.4669F, 7.325F, 2.8646F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.posVec(0.4628F, 8.5406F, -2.5435F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6F, KeyframeAnimations.posVec(-0.8522F, 1.4123F, -0.3109F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.posVec(0.0001F, -0.0004F, 0.0002F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0002F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(6.8983F, -3.3206F, -1.2593F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(9.0916F, -0.5188F, -0.1968F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-28.2409F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(-37.5612F, -0.4198F, -0.1592F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(-41.554F, -2.5372F, -0.9622F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(-35.5787F, -2.8171F, -1.0684F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(-20.9305F, -3.1072F, -1.1784F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-3.4013F, -3.386F, -1.2842F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(8.9288F, -3.6016F, -1.3659F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(14.0271F, -3.7019F, -1.4039F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-12.8643F, -3.706F, -1.4057F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-11.1236F, -3.706F, -1.4057F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-2.584F, -3.706F, -1.4056F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(3.5485F, -3.706F, -1.4056F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(15.0156F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.degreeVec(15.0156F, -3.7056F, -1.4056F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(-1.5251F, -3.706F, -1.4056F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(-7.8386F, -3.706F, -1.4056F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9F, KeyframeAnimations.degreeVec(-8.313F, -3.706F, -1.4057F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(-12.5664F, -3.706F, -1.4057F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.degreeVec(-14.9533F, -3.706F, -1.4057F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.degreeVec(-10.7075F, -3.706F, -1.4057F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(1.0672F, -3.706F, -1.4056F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.degreeVec(15.0156F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.degreeVec(15.0156F, -3.706F, -1.4055F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5667F, KeyframeAnimations.degreeVec(-5.2735F, -3.706F, -1.4056F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.6333F, KeyframeAnimations.degreeVec(-30.8077F, -3.706F, -1.4058F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.7333F, KeyframeAnimations.degreeVec(-63.3466F, -3.706F, -1.4061F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8F, KeyframeAnimations.degreeVec(-87.036F, -3.706F, -1.4063F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8667F, KeyframeAnimations.degreeVec(-90.4991F, -3.706F, -1.4063F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9333F, KeyframeAnimations.degreeVec(-75.8023F, -3.706F, -1.4062F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9667F, KeyframeAnimations.degreeVec(-66.7981F, -3.706F, -1.4061F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0333F, KeyframeAnimations.degreeVec(-27.6327F, -3.982F, -1.3999F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0667F, KeyframeAnimations.degreeVec(-19.4747F, -4.2586F, -1.3932F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1333F, KeyframeAnimations.degreeVec(-0.1341F, -0.2127F, -0.0753F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5F, KeyframeAnimations.degreeVec(-7.388F, -0.0167F, -0.0059F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5333F, KeyframeAnimations.degreeVec(-5.2809F, -0.0115F, -0.0041F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6F, KeyframeAnimations.degreeVec(3.9922F, -0.0047F, -0.0017F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6333F, KeyframeAnimations.degreeVec(6.0993F, -0.0028F, -0.001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.degreeVec(4.1941F, -0.0001F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.degreeVec(0.0737F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_elbow", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0667F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0001F, 0.0003F, -0.0002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(16.8579F, -0.2374F, -0.0502F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(17.7855F, -7.5966F, -1.6143F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(12.7647F, -8.1208F, -1.4298F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(1.5902F, -2.9417F, 3.9472F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(2.9055F, -3.5131F, 3.3118F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(12.7726F, -8.2267F, -1.8035F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0F, KeyframeAnimations.degreeVec(12.9595F, -8.3174F, -1.9015F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0333F, KeyframeAnimations.degreeVec(24.4568F, -2.3274F, -4.371F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0667F, KeyframeAnimations.degreeVec(29.4399F, 0.075F, -3.8487F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1F, KeyframeAnimations.degreeVec(10.7644F, -7.0749F, -1.1385F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1333F, KeyframeAnimations.degreeVec(-3.1688F, -11.6689F, 0.3697F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2333F, KeyframeAnimations.degreeVec(-10.0483F, -10.3916F, -0.0128F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5F, KeyframeAnimations.degreeVec(-15.6173F, -3.9049F, -0.6494F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6667F, KeyframeAnimations.degreeVec(-15.8808F, -1.7062F, 0.6288F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7667F, KeyframeAnimations.degreeVec(-4.9512F, -0.678F, 0.3313F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.degreeVec(0.0074F, -0.0097F, 0.006F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_wrist", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0002F, 0.0002F, 0.0006F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.posVec(-1.5789F, 0.0021F, 0.0085F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.posVec(0.0F, 0.0002F, -0.495F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.posVec(0.0F, 0.0002F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_hand", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(0.0017F, 0.0005F, -0.0004F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(5.2777F, 0.0005F, -0.0003F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(15.6426F, 0.0006F, -0.0003F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(22.8913F, 0.0006F, -0.0002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(28.3103F, 0.2628F, -7.5156F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(31.9348F, -0.7511F, -37.4646F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(31.825F, -0.6764F, -39.8393F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(28.0988F, -0.5907F, -37.411F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(20.1772F, -0.7074F, -31.5078F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(7.6332F, -1.0272F, -23.6824F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-0.5938F, -0.7811F, -15.1921F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(2.4267F, -1.3833F, -9.8023F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(8.6309F, -6.9167F, -2.1111F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(29.0305F, -13.5556F, 0.7477F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(21.5498F, -13.0431F, 4.5102F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.degreeVec(15.9741F, -12.0612F, 5.9576F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(20.4384F, -11.1817F, 5.3083F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6333F, KeyframeAnimations.degreeVec(19.8476F, -9.6362F, 3.7504F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7F, KeyframeAnimations.degreeVec(27.9259F, -10.206F, 2.4899F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(29.7715F, -10.2345F, 2.1264F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(26.7787F, -9.3371F, 1.9693F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1F, KeyframeAnimations.degreeVec(25.9465F, -6.9903F, -0.0151F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.degreeVec(26.0719F, -7.6732F, 0.5879F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.degreeVec(21.7253F, -8.7455F, 2.3719F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.degreeVec(15.0903F, -8.9745F, 4.1058F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(17.9588F, -10.1237F, 5.5797F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.degreeVec(16.578F, -8.045F, 5.496F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5667F, KeyframeAnimations.degreeVec(25.7576F, -6.1854F, 4.2685F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.6667F, KeyframeAnimations.degreeVec(36.9528F, -0.5018F, 6.1909F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8F, KeyframeAnimations.degreeVec(50.4026F, -1.6322F, 7.6531F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8667F, KeyframeAnimations.degreeVec(47.0826F, 4.271F, 5.5778F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9333F, KeyframeAnimations.degreeVec(50.8125F, 11.2017F, 3.4494F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9667F, KeyframeAnimations.degreeVec(48.921F, 13.0838F, 2.4212F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0F, KeyframeAnimations.degreeVec(39.5574F, 13.4923F, 0.1678F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0333F, KeyframeAnimations.degreeVec(14.2434F, 6.5481F, -3.0832F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0667F, KeyframeAnimations.degreeVec(4.0051F, -0.0003F, 0.0003F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1F, KeyframeAnimations.degreeVec(17.9805F, -0.0001F, -0.001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1333F, KeyframeAnimations.degreeVec(28.957F, 0.0F, -0.001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2333F, KeyframeAnimations.degreeVec(24.3481F, -0.0003F, 0.0003F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5667F, KeyframeAnimations.degreeVec(-5.9439F, 0.0004F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6F, KeyframeAnimations.degreeVec(-4.4306F, 0.0003F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7333F, KeyframeAnimations.degreeVec(8.6135F, 0.0002F, -0.0003F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.degreeVec(2.3992F, 0.0002F, -0.0003F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.degreeVec(0.077F, 0.0002F, -0.0003F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_hand", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0002F, 0.0F, -0.0002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.posVec(0.0002F, 0.0512F, 1.1044F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.posVec(1.9088F, 1.0759F, 6.5664F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.posVec(9.0203F, 3.4106F, 10.2592F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.posVec(8.5432F, 2.0585F, 9.3848F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.posVec(3.1461F, 0.4203F, -0.1243F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.posVec(2.2154F, -3.4302F, 0.2296F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.posVec(0.101F, -2.5911F, 1.553F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.posVec(-1.5019F, 1.5261F, 5.6604F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9333F, KeyframeAnimations.posVec(-1.8834F, 0.5581F, 3.229F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.posVec(-1.4724F, -0.3545F, 4.0688F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.posVec(-1.3989F, 1.5506F, 5.7313F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3F, KeyframeAnimations.posVec(-1.1362F, 0.8903F, 4.3901F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3333F, KeyframeAnimations.posVec(-1.3156F, 0.4086F, 3.0842F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.posVec(-1.5785F, 0.4491F, 3.3855F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.6F, KeyframeAnimations.posVec(-1.1911F, 1.7262F, 6.0844F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9333F, KeyframeAnimations.posVec(1.3476F, 4.3233F, 9.1235F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0F, KeyframeAnimations.posVec(1.756F, 2.7434F, 7.4318F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0667F, KeyframeAnimations.posVec(0.0004F, 0.0293F, 0.8379F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1333F, KeyframeAnimations.posVec(0.0004F, 1.5005F, 5.8097F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5667F, KeyframeAnimations.posVec(0.0003F, 0.0648F, -1.2423F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7333F, KeyframeAnimations.posVec(0.0003F, 0.1354F, 1.7964F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.posVec(0.0003F, 0.0001F, 0.0168F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0023F, -0.0014F, 0.0002F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0044F, 0.0008F, 0.0274F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0007F, -0.0019F, -0.023F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.6951F, 10.9596F, -8.1404F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-62.0903F, -7.7278F, -15.9768F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(-63.3081F, -6.7744F, -18.3728F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-59.9281F, -0.2297F, -24.7944F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.degreeVec(-59.7155F, 3.5435F, -33.0377F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(-61.3902F, 8.8156F, -49.3147F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(-59.1432F, 20.5275F, -69.2559F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-55.3747F, 38.0818F, -83.2627F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-53.8439F, 47.5468F, -88.231F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(-54.3205F, 46.3066F, -83.8465F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(-55.0807F, 41.6231F, -72.3916F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-47.343F, 31.7872F, -65.1717F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-48.0023F, 30.0047F, -62.9944F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-35.5342F, 25.0327F, -60.5983F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(-27.9615F, 20.9516F, -60.0596F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-33.473F, 14.4165F, -60.8031F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-45.3965F, 4.4295F, -61.1622F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(-51.8119F, -0.8249F, -60.9069F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(-46.9609F, 2.7132F, -62.9718F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(-46.2342F, 5.6946F, -63.0655F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.7667F, KeyframeAnimations.degreeVec(-46.0488F, -0.7894F, -67.2421F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.degreeVec(-45.8241F, -4.0529F, -69.3206F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(-46.4808F, 3.9624F, -63.244F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.6333F, KeyframeAnimations.degreeVec(-49.1871F, 10.3345F, -66.5853F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8F, KeyframeAnimations.degreeVec(-56.9843F, 18.6476F, -72.5257F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8333F, KeyframeAnimations.degreeVec(-61.5796F, 20.4734F, -75.2735F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9667F, KeyframeAnimations.degreeVec(-95.4703F, 34.9362F, -99.6689F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0F, KeyframeAnimations.degreeVec(-97.4451F, 38.392F, -101.9983F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0333F, KeyframeAnimations.degreeVec(-94.543F, 40.8667F, -101.9849F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0667F, KeyframeAnimations.degreeVec(-87.5969F, 42.404F, -100.3859F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1667F, KeyframeAnimations.degreeVec(-48.5385F, 36.722F, -84.8193F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.degreeVec(-3.9866F, 13.4243F, -58.6526F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3F, KeyframeAnimations.degreeVec(8.3626F, 6.3446F, -49.973F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3667F, KeyframeAnimations.degreeVec(25.1526F, -3.1778F, -34.661F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(28.0631F, -4.5446F, -28.5536F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4667F, KeyframeAnimations.degreeVec(28.527F, -2.8491F, -19.4442F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5333F, KeyframeAnimations.degreeVec(25.789F, -0.4163F, -14.5077F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7F, KeyframeAnimations.degreeVec(6.2569F, 5.4789F, -9.3611F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.degreeVec(0.7565F, 10.998F, -8.195F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_shoulder", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(-0.0001F, 0.0003F, -0.0002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.posVec(0.5417F, 6.5884F, 4.955F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.posVec(0.9327F, 5.5361F, 3.0861F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2F, KeyframeAnimations.posVec(0.7708F, 1.841F, -9.3523F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.posVec(-1.9682F, -2.5932F, -9.453F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(-4.9037F, 4.1086F, -7.2124F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.posVec(-2.9518F, 2.3744F, -2.7624F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.posVec(-3.406F, -2.4818F, -3.6557F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.posVec(-3.9864F, -10.757F, -4.8391F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.posVec(-4.0185F, -14.6594F, -4.2061F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.posVec(-4.0291F, -13.1439F, 1.9513F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.posVec(-5.6794F, -10.7047F, 10.931F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.posVec(-7.3733F, -9.282F, 15.6122F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.posVec(-5.7103F, -18.8428F, 10.338F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4333F, KeyframeAnimations.posVec(-6.6142F, -11.2716F, 11.2518F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8F, KeyframeAnimations.posVec(-6.7438F, -13.8456F, 11.8745F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.posVec(-6.7286F, -13.9262F, 11.8313F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.posVec(-6.434F, -15.2306F, 10.6508F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8667F, KeyframeAnimations.posVec(-6.5308F, -8.8125F, -9.3145F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1667F, KeyframeAnimations.posVec(-5.1708F, 9.1459F, -11.8944F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.posVec(-6.142F, 6.3833F, 0.4442F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.posVec(0.0436F, -0.3759F, 0.1458F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.posVec(0.0035F, -0.0069F, -0.0003F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_elbow", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0006F, 0.0F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(33.2946F, 13.8949F, -3.4796F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(26.2139F, 12.898F, -3.2298F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.degreeVec(-34.0243F, 10.2359F, -2.5632F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(-35.6431F, 10.0981F, -2.5287F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(-33.3543F, 10.049F, -2.5165F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(-37.4875F, 10.3513F, -2.5922F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(-45.1654F, 11.1313F, -2.7876F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-49.2997F, 12.1975F, -3.0544F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-35.2015F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.4F, KeyframeAnimations.degreeVec(-29.1219F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.6F, KeyframeAnimations.degreeVec(-30.3197F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(-36.7678F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2F, KeyframeAnimations.degreeVec(-38.0312F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(-32.1537F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.7667F, KeyframeAnimations.degreeVec(-43.27F, 15.5078F, -3.8834F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8333F, KeyframeAnimations.degreeVec(-42.3838F, 15.4586F, -3.8711F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9F, KeyframeAnimations.degreeVec(-34.1331F, 15.0899F, -3.7788F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0333F, KeyframeAnimations.degreeVec(-10.0382F, 13.505F, -3.3819F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1333F, KeyframeAnimations.degreeVec(-0.033F, 11.8377F, -2.9644F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2333F, KeyframeAnimations.degreeVec(2.9936F, 10.0107F, -2.5068F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3333F, KeyframeAnimations.degreeVec(-3.182F, 8.2494F, -2.0658F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(11.8348F, 7.223F, -1.8088F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5F, KeyframeAnimations.degreeVec(24.5937F, 5.571F, -1.3951F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6F, KeyframeAnimations.degreeVec(22.4753F, 3.6685F, -0.9188F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7667F, KeyframeAnimations.degreeVec(2.3011F, 0.9055F, -0.2268F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.degreeVec(-0.1012F, 0.0069F, -0.0018F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_wrist", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0005F, -0.0001F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(15.0479F, 0.0F, -0.0005F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(0.6466F, 0.0002F, 0.0004F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(0.0983F, 0.6177F, 2.4819F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(0.4996F, 4.03F, 16.1993F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(-9.076F, 4.9175F, 19.766F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-8.9931F, 5.6841F, 22.8474F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(0.7708F, 6.2192F, 24.9984F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8667F, KeyframeAnimations.degreeVec(-0.2978F, 6.1451F, 24.7009F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(-17.4538F, 4.1701F, 16.7618F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.degreeVec(-16.6706F, 2.1674F, 8.7116F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4667F, KeyframeAnimations.degreeVec(-12.7838F, 1.9013F, 7.642F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5667F, KeyframeAnimations.degreeVec(10.8721F, 1.1902F, 4.7839F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6667F, KeyframeAnimations.degreeVec(12.3031F, 0.6377F, 2.5637F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.degreeVec(0.2088F, 0.0011F, 0.0039F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_thumb", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(0.017F, -0.022F, -0.028F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(0.8369F, 1.2959F, -3.3657F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.degreeVec(5.3426F, 8.7471F, -22.2949F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(8.1599F, 13.3609F, -33.8983F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8333F, KeyframeAnimations.degreeVec(8.2189F, 13.4583F, -34.1266F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0333F, KeyframeAnimations.degreeVec(7.1363F, 11.6687F, -29.6419F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7333F, KeyframeAnimations.degreeVec(0.1244F, 0.184F, -0.4629F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.degreeVec(0.0384F, -0.0405F, -0.0831F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_front_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(0.0363F, -0.0043F, 0.0026F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3667F, KeyframeAnimations.degreeVec(0.8933F, 0.426F, 1.7002F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(18.4927F, 8.7751F, 33.0622F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(32.7925F, 15.4948F, 58.5286F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8667F, KeyframeAnimations.degreeVec(32.7513F, 15.5212F, 58.3788F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(22.1359F, 10.5125F, 39.4978F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5667F, KeyframeAnimations.degreeVec(5.5454F, 2.6268F, 9.8956F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7667F, KeyframeAnimations.degreeVec(0.4514F, 0.2194F, 0.7718F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.degreeVec(0.0087F, -0.0129F, 0.0009F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_back_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.degreeVec(-1.7318F, -0.4151F, 9.2814F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(-4.8196F, -1.132F, 25.8658F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-7.8776F, -1.842F, 42.2554F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-8.6248F, -2.023F, 46.2442F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8333F, KeyframeAnimations.degreeVec(-8.5981F, -2.015F, 46.0377F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2F, KeyframeAnimations.degreeVec(-5.6295F, -1.3231F, 30.1455F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6F, KeyframeAnimations.degreeVec(-0.9522F, -0.2191F, 4.9698F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0007F, -0.0001F, 0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(-61.8129F, -0.2279F, 2.8736F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.degreeVec(-57.5483F, -1.3329F, 3.5842F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-30.4231F, -6.8383F, 4.9907F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(21.8936F, -16.9157F, 6.6F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(33.1311F, -19.0484F, 6.8797F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(37.3937F, -19.8543F, 6.9798F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(33.2579F, -17.6096F, 6.3591F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.degreeVec(22.7144F, -12.2566F, 4.8788F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(-6.4118F, -0.5147F, 1.6315F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-19.4017F, 1.7302F, 1.0112F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.degreeVec(-25.7871F, 0.4346F, 7.1959F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-31.8498F, -2.2299F, 18.682F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(-34.5473F, -4.4303F, 24.8668F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(-26.6884F, -5.6963F, 20.3172F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.degreeVec(11.4601F, -7.4446F, 0.2977F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9F, KeyframeAnimations.degreeVec(25.2789F, -7.7689F, -4.2526F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.9667F, KeyframeAnimations.degreeVec(38.8559F, -7.9192F, -3.7972F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.0333F, KeyframeAnimations.degreeVec(47.8493F, -7.9867F, -2.8612F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.1F, KeyframeAnimations.degreeVec(52.3151F, -8.0048F, -2.0853F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.2667F, KeyframeAnimations.degreeVec(49.883F, -7.96F, -2.1258F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5667F, KeyframeAnimations.degreeVec(23.1338F, -7.691F, -3.1141F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.8667F, KeyframeAnimations.degreeVec(7.8948F, -7.5788F, -3.5268F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.0F, KeyframeAnimations.degreeVec(8.7371F, -7.6443F, -3.286F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1333F, KeyframeAnimations.degreeVec(18.2189F, -7.7417F, -2.9279F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.3667F, KeyframeAnimations.degreeVec(41.8252F, -7.9419F, -2.1924F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.4667F, KeyframeAnimations.degreeVec(52.8692F, -8.0056F, -1.9587F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5333F, KeyframeAnimations.degreeVec(42.1895F, -7.8074F, -2.0027F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.6333F, KeyframeAnimations.degreeVec(14.6077F, -5.746F, -2.4021F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.7F, KeyframeAnimations.degreeVec(1.3421F, -0.1612F, -3.0848F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.7333F, KeyframeAnimations.degreeVec(-0.9149F, 2.1502F, -3.1632F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.7667F, KeyframeAnimations.degreeVec(2.9317F, 4.7928F, -1.98F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9F, KeyframeAnimations.degreeVec(44.7499F, 16.1364F, 8.2141F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9667F, KeyframeAnimations.degreeVec(52.5717F, 14.3152F, 7.3404F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0667F, KeyframeAnimations.degreeVec(55.4427F, 10.0774F, 5.7321F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1F, KeyframeAnimations.degreeVec(49.0498F, 9.5864F, 5.756F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2333F, KeyframeAnimations.degreeVec(-24.4628F, 9.0649F, 6.0318F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.degreeVec(-30.8552F, 8.7789F, 6.0558F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8333F, KeyframeAnimations.degreeVec(-1.1973F, 0.1987F, 0.1876F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.degreeVec(-0.0814F, 0.0033F, 0.0002F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static void addSTAGGERED_27(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0001F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.posVec(-0.007F, 0.67F, -0.3129F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8667F, KeyframeAnimations.posVec(-0.1196F, 11.4192F, -5.3326F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9667F, KeyframeAnimations.posVec(-0.123F, 11.6913F, -5.5675F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5F, KeyframeAnimations.posVec(-0.0012F, -1.7556F, -2.0645F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.posVec(0.0F, -0.0003F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0076F, 0.0202F, 0.0032F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(18.8394F, 0.0172F, 5.7459F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.degreeVec(6.9842F, 0.5954F, 5.1773F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(-17.1971F, 1.8605F, 4.1614F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(-17.4907F, 3.7611F, 9.7135F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.degreeVec(-12.4571F, 3.0133F, 8.0602F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.degreeVec(-0.8182F, 0.1928F, 0.5148F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8333F, KeyframeAnimations.degreeVec(0.543F, 0.1554F, 0.0611F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0333F, KeyframeAnimations.degreeVec(14.8968F, 4.118F, 1.9384F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1333F, KeyframeAnimations.degreeVec(15.3329F, 4.6389F, 3.3475F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2333F, KeyframeAnimations.degreeVec(2.0816F, 3.648F, 4.4636F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3667F, KeyframeAnimations.degreeVec(-19.7407F, 1.4714F, 4.43F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.degreeVec(-19.4139F, 1.3898F, 4.3064F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5667F, KeyframeAnimations.degreeVec(-1.6677F, 1.9452F, 2.9357F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7333F, KeyframeAnimations.degreeVec(0.0174F, 0.0027F, -0.0002F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.scaleVec(1.0F, 1.4459F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.scaleVec(1.0F, 1.6756F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.scaleVec(1.0F, 1.6479F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.scaleVec(1.0F, 1.4548F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.scaleVec(1.0F, 0.1794F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.scaleVec(1.0F, 0.8366F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.scaleVec(1.0F, 0.9858F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.scaleVec(1.0F, 0.7419F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.scaleVec(1.0F, 0.289F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.scaleVec(1.0F, 0.0452F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.scaleVec(1.0F, 0.1445F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.scaleVec(1.0F, 0.3813F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.scaleVec(1.0F, 0.6639F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.scaleVec(1.0F, 0.9007F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1F, KeyframeAnimations.scaleVec(1.0F, 1.0009F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1333F, KeyframeAnimations.scaleVec(1.0F, 1.0332F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2333F, KeyframeAnimations.scaleVec(1.0F, 1.2788F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.scaleVec(1.0F, 1.3111F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3F, KeyframeAnimations.scaleVec(1.0F, 1.1766F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3667F, KeyframeAnimations.scaleVec(1.0F, 0.5345F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.scaleVec(1.0F, 0.1093F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.scaleVec(1.0F, 0.113F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4667F, KeyframeAnimations.scaleVec(1.0F, 0.1384F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5F, KeyframeAnimations.scaleVec(1.0F, 0.2075F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5333F, KeyframeAnimations.scaleVec(1.0F, 0.7539F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5667F, KeyframeAnimations.scaleVec(1.0F, 0.7821F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6F, KeyframeAnimations.scaleVec(1.0F, 0.7926F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6333F, KeyframeAnimations.scaleVec(1.0F, 0.794F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7F, KeyframeAnimations.scaleVec(1.0F, 0.1093F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7333F, KeyframeAnimations.scaleVec(1.0F, 0.1399F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7667F, KeyframeAnimations.scaleVec(1.0F, 0.973F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.scaleVec(1.0F, 0.9967F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("center_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.scaleVec(1.0F, 1.446F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.scaleVec(1.0F, 2.1405F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.scaleVec(1.0F, 2.1157F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.scaleVec(1.0F, 1.9414F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.scaleVec(1.0F, 0.1793F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.scaleVec(1.0F, 0.8366F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.scaleVec(1.0F, 0.9859F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.scaleVec(1.0F, 0.742F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.scaleVec(1.0F, 0.2891F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.scaleVec(1.0F, 0.0452F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.scaleVec(1.0F, 0.1445F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.scaleVec(1.0F, 0.3813F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.scaleVec(1.0F, 0.6639F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.scaleVec(1.0F, 0.9007F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1F, KeyframeAnimations.scaleVec(1.0F, 1.0008F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1333F, KeyframeAnimations.scaleVec(1.0F, 1.0332F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2333F, KeyframeAnimations.scaleVec(1.0F, 1.2789F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.scaleVec(1.0F, 1.3111F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3F, KeyframeAnimations.scaleVec(1.0F, 1.1765F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3667F, KeyframeAnimations.scaleVec(1.0F, 0.5345F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.scaleVec(1.0F, 0.1093F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.scaleVec(1.0F, 0.1129F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4667F, KeyframeAnimations.scaleVec(1.0F, 0.1384F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5F, KeyframeAnimations.scaleVec(1.0F, 0.2075F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5333F, KeyframeAnimations.scaleVec(1.0F, 0.7539F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5667F, KeyframeAnimations.scaleVec(1.0F, 0.7822F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6F, KeyframeAnimations.scaleVec(1.0F, 0.7926F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6333F, KeyframeAnimations.scaleVec(1.0F, 0.7941F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7F, KeyframeAnimations.scaleVec(1.0F, 0.1093F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7333F, KeyframeAnimations.scaleVec(1.0F, 0.1398F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7667F, KeyframeAnimations.scaleVec(1.0F, 0.9731F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.scaleVec(1.0F, 0.9966F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_eye", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.scaleVec(1.0F, 1.4459F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.scaleVec(1.0F, 1.6756F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1F, KeyframeAnimations.scaleVec(1.0F, 1.6479F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.scaleVec(1.0F, 1.4548F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1667F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.scaleVec(1.0F, 0.03F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.scaleVec(1.0F, 0.1794F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.scaleVec(1.0F, 0.8366F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4333F, KeyframeAnimations.scaleVec(1.0F, 0.9858F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4667F, KeyframeAnimations.scaleVec(1.0F, 0.7419F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5F, KeyframeAnimations.scaleVec(1.0F, 0.289F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.scaleVec(1.0F, 0.0452F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.scaleVec(1.0F, 0.1445F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.scaleVec(1.0F, 0.3812F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6333F, KeyframeAnimations.scaleVec(1.0F, 0.6639F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6667F, KeyframeAnimations.scaleVec(1.0F, 0.9007F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1F, KeyframeAnimations.scaleVec(1.0F, 1.0009F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1333F, KeyframeAnimations.scaleVec(1.0F, 1.0332F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2333F, KeyframeAnimations.scaleVec(1.0F, 1.2788F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.scaleVec(1.0F, 1.3111F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3F, KeyframeAnimations.scaleVec(1.0F, 1.1766F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.3667F, KeyframeAnimations.scaleVec(1.0F, 0.5345F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.scaleVec(1.0F, 0.1093F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4333F, KeyframeAnimations.scaleVec(1.0F, 0.113F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4667F, KeyframeAnimations.scaleVec(1.0F, 0.1384F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5F, KeyframeAnimations.scaleVec(1.0F, 0.2075F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5333F, KeyframeAnimations.scaleVec(1.0F, 0.7539F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5667F, KeyframeAnimations.scaleVec(1.0F, 0.7821F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6F, KeyframeAnimations.scaleVec(1.0F, 0.7926F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6333F, KeyframeAnimations.scaleVec(1.0F, 0.794F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7F, KeyframeAnimations.scaleVec(1.0F, 0.1093F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7333F, KeyframeAnimations.scaleVec(1.0F, 0.1399F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7667F, KeyframeAnimations.scaleVec(1.0F, 0.973F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8F, KeyframeAnimations.scaleVec(1.0F, 0.9967F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.8667F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(-0.0159F, 0.0F, -0.0122F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.degreeVec(8.1047F, 0.6235F, -0.0053F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.degreeVec(8.6307F, 13.3293F, -0.0135F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.degreeVec(8.9747F, 26.633F, 0.0124F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.4F, KeyframeAnimations.degreeVec(11.3915F, 26.6834F, 0.016F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(26.3303F, 26.3653F, 0.2353F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(44.3882F, 22.8489F, 3.2416F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(48.3242F, 21.8818F, 4.003F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5F, KeyframeAnimations.degreeVec(42.8997F, 21.8853F, 3.9923F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.9333F, KeyframeAnimations.degreeVec(49.4016F, 21.8916F, 4.001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.2333F, KeyframeAnimations.degreeVec(49.1767F, 21.8901F, 4.0022F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.5F, KeyframeAnimations.degreeVec(45.3131F, 21.8752F, 3.9863F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8F, KeyframeAnimations.degreeVec(48.2431F, 21.8892F, 4.0016F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8333F, KeyframeAnimations.degreeVec(43.3949F, 21.3614F, 3.9441F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9333F, KeyframeAnimations.degreeVec(5.7469F, 14.374F, 3.115F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9667F, KeyframeAnimations.degreeVec(0.572F, 10.9243F, 2.7074F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0667F, KeyframeAnimations.degreeVec(-0.0015F, 1.837F, 0.5729F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.degreeVec(0.0728F, 0.0F, -0.0058F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, -0.0001F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0667F, KeyframeAnimations.posVec(0.0327F, 0.1893F, -0.9147F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.posVec(0.2641F, 2.439F, 5.8153F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2333F, KeyframeAnimations.posVec(0.9691F, 5.1081F, 12.0976F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3F, KeyframeAnimations.posVec(2.3556F, -0.2531F, 27.218F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.posVec(-0.2418F, -2.1544F, 21.7932F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.posVec(-1.0436F, -6.3837F, 15.8482F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(1.5333F, KeyframeAnimations.posVec(-0.4714F, -5.3684F, 16.7702F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.1667F, KeyframeAnimations.posVec(-1.2117F, -7.0756F, 15.228F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8F, KeyframeAnimations.posVec(-1.042F, -6.6542F, 15.5756F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9333F, KeyframeAnimations.posVec(0.7008F, 2.9874F, 6.8412F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0667F, KeyframeAnimations.posVec(0.1152F, 0.9154F, 0.4802F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.posVec(-0.0001F, 0.0001F, 0.0005F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0762F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.0333F, KeyframeAnimations.degreeVec(0.8646F, 2.8039F, -1.0448F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.degreeVec(4.381F, 17.2782F, -6.9491F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.degreeVec(1.528F, 16.5357F, -6.0629F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.degreeVec(16.414F, 15.6051F, -5.2245F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5333F, KeyframeAnimations.degreeVec(12.5184F, 13.0219F, -2.4627F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.6F, KeyframeAnimations.degreeVec(15.9052F, 12.2994F, -1.6953F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7333F, KeyframeAnimations.degreeVec(30.5331F, 10.8907F, -0.2507F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.8F, KeyframeAnimations.degreeVec(33.7942F, 10.6427F, 0.0016F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.8333F, KeyframeAnimations.degreeVec(33.4642F, 10.5988F, -0.0334F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.0F, KeyframeAnimations.degreeVec(22.3099F, 9.284F, -1.1824F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.2667F, KeyframeAnimations.degreeVec(-3.3637F, 6.0769F, -3.7804F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.degreeVec(-6.3851F, 5.2292F, -3.9572F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6F, KeyframeAnimations.degreeVec(-0.3056F, 0.2881F, -0.209F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.7F, KeyframeAnimations.degreeVec(0.1153F, -0.0663F, 0.0294F), AnimationChannel.Interpolations.CATMULLROM)
}));
        builder.addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe[]{
                    new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.1333F, KeyframeAnimations.posVec(-5.1577F, -0.2725F, -5.6135F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.2667F, KeyframeAnimations.posVec(-4.5387F, -0.1424F, -4.6203F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.3333F, KeyframeAnimations.posVec(-5.5831F, -1.0854F, -9.7996F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.5667F, KeyframeAnimations.posVec(-3.9721F, -0.6245F, -8.8313F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(0.7667F, KeyframeAnimations.posVec(-4.2916F, -3.3631F, -15.283F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(2.9333F, KeyframeAnimations.posVec(-3.7843F, -2.4922F, -14.5769F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.1F, KeyframeAnimations.posVec(-3.2322F, -0.4514F, -13.5222F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.4F, KeyframeAnimations.posVec(-3.1661F, 0.4816F, -7.2378F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.5333F, KeyframeAnimations.posVec(-1.3254F, 4.2372F, -2.2394F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.6333F, KeyframeAnimations.posVec(-0.0203F, 0.0912F, -0.0301F), AnimationChannel.Interpolations.CATMULLROM),
                    new Keyframe(3.9F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)
}));
    }

    private static AnimationDefinition buildSTAGGERED() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(3.9F);
        addSTAGGERED_26(builder);
        addSTAGGERED_27(builder);
        return builder.build();
    }
}
