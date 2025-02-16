package org.example.cardgamewebsite.model.Interfaces;

import org.example.cardgamewebsite.model.Card;

import java.util.ArrayList;

public interface ICardPack {
    byte[] extractZip();
    byte[] extractCardImage(String cardName);
    ArrayList<Card> getAllCards();
    boolean ModifyCard(Card card);
}
