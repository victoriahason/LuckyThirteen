import ch.aplu.jcardgame.*;
import java.util.*;
public class playNextMoveRandom implements playNextMoveStrategy, cardActions{
    private static int CHOOSE_FROM = 3;
    private Card chooseRandomCard(Hand hand){
        Random random = new Random();
        int randi = random.nextInt(CHOOSE_FROM);
        if(randi == 0){
            return hand.getCardList().get(0);
        } else if(randi == 1){
            return hand.getCardList().get(1);
        } else{
            return hand.getCardList().get(2);
        }
    }

    public Card playNextMove(Hand hand, Hand playingArea, ArrayList<Rank> discardedcards){
        Card selected = chooseRandomCard(hand);
        selected.removeFromHand(true);
        return selected;
    }
}
