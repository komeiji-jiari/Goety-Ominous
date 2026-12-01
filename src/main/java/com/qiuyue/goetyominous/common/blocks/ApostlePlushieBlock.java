package com.qiuyue.goetyominous.common.blocks;

public class ApostlePlushieBlock extends PlushieBlock {
    private final String glowTexture;

    public ApostlePlushieBlock(String name) {
        this(name, null);
    }

    public ApostlePlushieBlock(String name, String glowTexture) {
        super(name);
        this.glowTexture = glowTexture;
    }

    public String getGlowTexture() {
        return this.glowTexture;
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
