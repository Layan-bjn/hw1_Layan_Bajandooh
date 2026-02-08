//CardOrganizer.ts

import { Card } from "./Card";

export interface CardOrganizer {

    order(cards: Card[]): Card[];
    printOrder(cards: Card[]): void;


} 