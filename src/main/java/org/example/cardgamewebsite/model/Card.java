package org.example.cardgamewebsite.model;

import org.example.cardgamewebsite.model.Interfaces.ICard;

public class Card implements ICard {
    private int value;
    private String suit;
    private byte[] image;

    public Card(){}
    public Card(int value, String suit, byte[] image) {
        this.value = value;
        this.suit = suit;
        this.image = image;
    }

    @Override
    public int getValue() {
        return 0;
    }

    @Override
    public String getSuit() {
        return "";
    }

    @Override
    public byte[] getImage() {
        return new byte[0];
    }
}
