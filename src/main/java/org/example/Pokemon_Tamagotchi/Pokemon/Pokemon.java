package org.example.Pokemon_Tamagotchi.Pokemon;



public class Pokemon {

    int id;
    String name;
    String frontSpriteUrl;
    String backSpriteUrl;
    String cries;

    public Pokemon() {
    }

    public void getPokemonById(){};
    public void getPokemonByName(){};

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFrontSpriteUrl() {
        return frontSpriteUrl;
    }

    public void setFrontSpriteUrl(String frontSpriteUrl) {
        this.frontSpriteUrl = frontSpriteUrl;
    }

    public String getBackSpriteUrl() {
        return backSpriteUrl;
    }

    public void setBackSpriteUrl(String backSpriteUrl) {
        this.backSpriteUrl = backSpriteUrl;
    }

    public String getCries() {
        return cries;
    }

    public void setCries(String cries) {
        this.cries = cries;
    }
}
