//main.java
package Java;

import java.util.ArrayList;
import java.util.List;

public class main {

    public static void main (String[] args) {
        Card card1 = new Card("what's the color of the sea?", "blue");
        Card card2 = new Card("what's the sound of the cat?", "meo");
        Card card3 = new Card("what's the symbol of oxygen?", "O");
        Card card4 = new Card("what's the color of banana?", "yellow");

        card1.checkResult("blue"); 
        card2.checkResult("moo"); 
        card3.checkResult("N"); 
        card4.checkResult("yellow"); 

        List<Card> cards = new ArrayList<>();
        cards.add(card1);
        cards.add(card2);
        cards.add(card3);
        cards.add(card4);

        RecentMistakesFirstSorter sorter = new RecentMistakesFirstSorter();

        List<Card> sortedCards = sorter.order(cards);

        System.out.println("--- Before Sorting ---");
        sorter.printOrder(cards);

        System.out.println("--- After Sorting (Mistakes First) ---");
        sorter.printOrder(sortedCards);
    }
}
