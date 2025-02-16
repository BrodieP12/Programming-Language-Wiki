package org.example.cardgamewebsite.model;

import org.example.cardgamewebsite.model.Interfaces.ICard;
import org.example.cardgamewebsite.model.Interfaces.ICardPack;

import java.util.ArrayList;

public class CardPack implements ICardPack {
    private ArrayList<ICard> cards;

    @Override
    public byte[] extractZip() {
        return new byte[0];
    }

    @Override
    public byte[] extractCardImage(String cardName) {
        return new byte[0];
    }

    @Override
    public ArrayList<Card> getAllCards() {
        return null;
    }

    @Override
    public boolean ModifyCard(Card card) {
        return false;
    }
}
