import ch.aplu.jcardgame.*;
import java.util.*;
public class playNextMoveClever implements playNextMoveStrategy, cardActions{
    private SummerScorer summerscorer;

    public playNextMoveClever(){
        summerscorer = new SummerScorer();

    }

    public Card playNextMove(Hand hand, Hand playingArea, ArrayList<Rank> discardedcards){
        int lowestScore = 1000;
        Card selected = null;
        int minnumbercardsleft =1000;

        ArrayList<Card> cardsThatSumToThirteen = summerscorer.findmaxcardsthatsumtothirteen(hand, playingArea);
        if  (cardsThatSumToThirteen.isEmpty()){ //this means that there is no cards that sum to thirteen
            for(Card card : hand.getCardList()){
                int numberofcardsleft;
                ArrayList<Rank> ranksNeededToMakeThirteen = new ArrayList<>();
                Rank cardrank = (Rank) card.getRank();
                if (cardrank.equals(Rank.ACE) || cardrank.equals(Rank.TWO)){
                    ranksNeededToMakeThirteen.add(Rank.JACK);
                    ranksNeededToMakeThirteen.add(Rank.QUEEN);
                    ranksNeededToMakeThirteen.add(Rank.KING);
                    numberofcardsleft = 4*3;
                } else if (cardrank.equals(Rank.JACK) || cardrank.equals(Rank.QUEEN) || cardrank.equals(Rank.KING)) {
                    ranksNeededToMakeThirteen.add(Rank.ACE);
                    ranksNeededToMakeThirteen.add(Rank.TWO);
                    numberofcardsleft = 4*2;
                }else{
                    numberofcardsleft = 4;
                    int needed = 13-cardrank.getPossibleSumValues()[0];
                    for (Rank rank : Rank.values()) {
                        if (rank.getRankCardValue() == needed){ranksNeededToMakeThirteen.add(rank);}}
                }
                for(Rank rank2: discardedcards){
                    if(ranksNeededToMakeThirteen.contains(rank2)){
                        numberofcardsleft--;}}
                if(numberofcardsleft<=minnumbercardsleft){
                    minnumbercardsleft =numberofcardsleft;
                    selected = card;
                }
            }
        }
        else{
            for(Card card : hand.getCardList()){
                if (!cardsThatSumToThirteen.contains(card)) { //this means that the card is not used in the best combination of 13
                    if(getScorePrivateCard(card) < lowestScore){
                        lowestScore = getScorePrivateCard(card);
                        selected = card;
                    }
                }
            }
        }
        selected.removeFromHand(true);
        return selected;

    }
}
