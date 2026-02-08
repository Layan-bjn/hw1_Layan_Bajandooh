//Card.ts
export class Card {
    question: string;
    answer: string;
    userAnswer?: string;
    result?: boolean;

    constructor(question: string, answer: string) {
        this.question = question;
        this.answer = answer;
    }

    checkResult(userAnswer: string) {
        this.userAnswer=userAnswer;
        if (this.answer == userAnswer) {
            this.result = true;
        } else {
            this.result = false;
        }
        return this.result;
    }

    toString(): string {
        return "Question: " + this.question + " |Your Answer: " + this.userAnswer + " | Result: " + (this.result ? "Correct" : "Mistake");
    }
}