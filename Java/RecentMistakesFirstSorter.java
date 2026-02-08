//RecentMistakesFirstSorter.java
package Java;

import java.util.*;

public class RecentMistakesFirstSorter implements CardOrganizer {

    List<Card> cards = new ArrayList<>();

    public List<Card> order(List<Card> cards) {
        List<Card> newCardsOrder = new ArrayList<>();

        for (Card card : cards) {
            if (card.getResult() == false) {
                newCardsOrder.add(card);
            } else {
                continue;
            }

        }
        for (Card card : cards) {
            if (!newCardsOrder.contains(card)) {
                newCardsOrder.add(card);
            } else {
                continue;
            }

        }

        return newCardsOrder;
    }

    public void printOrder(List<Card> cards) {
        for (Card card : cards) {
            System.out.println(card.toString());
        }

    }
}
