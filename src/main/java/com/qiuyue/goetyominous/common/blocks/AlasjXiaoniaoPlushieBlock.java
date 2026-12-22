package com.qiuyue.goetyominous.common.blocks;

public class AlasjXiaoniaoPlushieBlock extends PlushieBlock {
    private final String glowTexture;

    public AlasjXiaoniaoPlushieBlock(String name, String glowTexture) {
        super(name);
        this.glowTexture = glowTexture;
    }

    public String getGlowTexture() {
        return this.glowTexture;
    }
}
