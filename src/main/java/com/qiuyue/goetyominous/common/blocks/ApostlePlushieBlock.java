package com.qiuyue.goetyominous.common.blocks;

public class ApostlePlushieBlock extends PlushieBlock {
    private final String glowTexture;
    private final boolean nose;

    public ApostlePlushieBlock(String name) {
        this(name, null, true);
    }

    public ApostlePlushieBlock(String name, String glowTexture) {
        this(name, glowTexture, true);
    }

    public ApostlePlushieBlock(String name, String glowTexture, boolean nose) {
        super(name);
        this.glowTexture = glowTexture;
        this.nose = nose;
    }

    public String getGlowTexture() {
        return this.glowTexture;
    }

    public boolean hasNose() {
        return this.nose;
    }

    @Override
    public boolean canUpgrade() {
        return false;
    }

    @Override
    public boolean isIndestructible() {
        return true;
    }
}
