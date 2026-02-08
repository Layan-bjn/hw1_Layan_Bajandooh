//newRecentMistakesFirstSorter.ts
import { CardOrganizer } from "./CardOrganizer";
import { Card } from "./Card";

export class newRecentMistakesFirstSorter implements CardOrganizer {

    order(cards: Card[]): Card[] {
        let newCardsOrder: Card[] = [];

        for (let card of cards) {
            if (card.result === false) {
                newCardsOrder.push(card);
            }

        }
        for (let card of cards) {
            if (!newCardsOrder.includes(card)) {
                newCardsOrder.push(card);
            }

        }
        return newCardsOrder;
    }
    printOrder(cards: Card[]) {
        for (let card of cards) {
            console.log(card.toString());
        }
    }
}
