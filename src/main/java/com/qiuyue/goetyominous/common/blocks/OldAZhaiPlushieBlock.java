package com.qiuyue.goetyominous.common.blocks;

public class OldAZhaiPlushieBlock extends PlushieBlock {
    private final String glowTexture;

    public OldAZhaiPlushieBlock(String name, String glowTexture) {
        super(name);
        this.glowTexture = glowTexture;
    }

    public String getGlowTexture() {
        return this.glowTexture;
    }
}
