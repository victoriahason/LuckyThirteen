import ch.aplu.jcardgame.*;
import java.util.*;
public class playNextMoveBasic implements playNextMoveStrategy, cardActions{
    //SummerScorer scorer = new SummerScorer();
    public Card playNextMove(Hand hand, Hand playingArea, ArrayList<Rank> discardedcards){
        Card selected = hand.getCardList().get(0);
        int lowestScore = getScorePrivateCard(hand.getCardList().get(0));
        for(Card card : hand.getCardList()){
            if(getScorePrivateCard(card) < lowestScore){
                lowestScore = getScorePrivateCard(card);
                selected = card;
            }
        }
        selected.removeFromHand(true);
        return selected;

    }
}