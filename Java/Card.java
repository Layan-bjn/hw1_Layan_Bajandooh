//Card.java
package Java;

public class Card {
    private String question;
    private String answer;
    private String userAnswer;
    private boolean result;

    public Card(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    public boolean checkResult(String userAnswer){
        this.userAnswer = userAnswer;
        if (this.answer.equals(userAnswer)){
        result=true;
        }else{
        result=false;
        }
        return result;
    }

    public boolean getResult(){
        return result;
    }

@Override
public String toString() {
    return "Question: " + this.question + " |Your Answer: " + this.userAnswer + " | Result: " + (this.result ? "Correct" : "Mistake");
}
}
