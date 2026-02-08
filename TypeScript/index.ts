//index.ts
import { Card } from "./Card";
import { newRecentMistakesFirstSorter } from "./newRecentMistakesFirstSorter";

const card1 = new Card("what's the color of the sea?", "blue");
const card2 = new Card("what's the sound of the cat?", "meo");
const card3 = new Card("what's the symbol of oxygen?", "O");
const card4 = new Card("what's the color of banana?", "yellow");

card1.checkResult("blue");
card2.checkResult("moo");
card3.checkResult("N");
card4.checkResult("yellow");

let cards: Card[] = [];
cards.push(card1);
cards.push(card2);
cards.push(card3);
cards.push(card4);

const sorter = new newRecentMistakesFirstSorter();

const sortedCards = sorter.order(cards);

console.log("--- Before Sorting ---");
sorter.printOrder(cards);

console.log("--- After Sorting (Mistakes First) ---");
sorter.printOrder(sortedCards);


