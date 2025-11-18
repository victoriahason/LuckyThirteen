import ch.aplu.jcardgame.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SummerScorer implements cardActions{
    private static final int THIRTEEN_GOAL = 13;
    public SummerScorer(){}

    public int calculateMaxScoreForThirteenPlayer(int playerIndex, Hand[] hands, Hand playingArea) {
        List<Card> privateCards = hands[playerIndex].getCardList();
        List<Card> publicCards = playingArea.getCardList();
        Card privateCard1 = privateCards.get(0);
        Card privateCard2 = privateCards.get(1);
        Card publicCard1 = publicCards.get(0);
        Card publicCard2 = publicCards.get(1);

        int maxScore = 0;
        if (isThirteenCards(privateCard1, privateCard2)) {
            int score = getScorePrivateCard(privateCard1) + getScorePrivateCard(privateCard2);
            if (maxScore < score) {
                maxScore = score;
            }
        }

        if (isThirteenCards(privateCard1, publicCard1)) {
            int score = getScorePrivateCard(privateCard1) + getScorePublicCard(publicCard1);
            if (maxScore < score) {
                maxScore = score;
            }
        }

        if (isThirteenCards(privateCard1, publicCard2)) {
            int score = getScorePrivateCard(privateCard1) + getScorePublicCard(publicCard2);
            if (maxScore < score) {
                maxScore = score;
            }
        }

        if (isThirteenCards(privateCard2, publicCard1)) {
            int score = getScorePrivateCard(privateCard2) + getScorePublicCard(publicCard1);
            if (maxScore < score) {
                maxScore = score;
            }
        }

        if(isThirteenCards(privateCard2, publicCard2)) {
            int score = getScorePrivateCard(privateCard2) + getScorePublicCard(publicCard2);
            if (maxScore < score) {
                maxScore = score;
            }
        }

        if(isThirteenCardsAll(privateCard1, privateCard2, publicCard1, publicCard2)){
            int score = getScorePrivateCard(privateCard1) + getScorePublicCard(publicCard1) +
                    getScorePrivateCard(privateCard2) + getScorePublicCard(publicCard2);
            if(maxScore < score){
                maxScore = score;
            }
        }

        return maxScore;
    }

    public boolean isThirteenFromPossibleValues(int[] possibleValues1, int[] possibleValues2) {
        for (int value1 : possibleValues1) {
            for (int value2 : possibleValues2) {
                if (value1 + value2 == THIRTEEN_GOAL) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isThirteenCards(Card card1, Card card2) {
        Rank rank1 = (Rank) card1.getRank();
        Rank rank2 = (Rank) card2.getRank();
        return isThirteenFromPossibleValues(rank1.getPossibleSumValues(), rank2.getPossibleSumValues());
    }

    public boolean isThirteenMixedCards(List<Card> privateCards, List<Card> publicCards) {
        for (Card privateCard : privateCards) {
            for (Card publicCard : publicCards) {
                if (isThirteenCards(privateCard, publicCard)) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean isThirteenCardsAll(Card privateCard1, Card privateCard2, Card publicCard1, Card publicCard2){
        Rank rank1 = (Rank) privateCard1.getRank();
        Rank rank2 = (Rank) privateCard2.getRank();
        Rank rank3 = (Rank) publicCard1.getRank();
        Rank rank4 = (Rank) publicCard2.getRank();

        for(int v1 : rank1.getPossibleSumValues()){
            //System.out.println("TRYING WITH VALUE "+v1);
             for(int v2 : rank2.getPossibleSumValues()){
                 for(int v3 : rank3.getPossibleSumValues()){
                     for(int v4 : rank4.getPossibleSumValues()){
                         if((v1 + v2 + v3 + v4) == THIRTEEN_GOAL){
                             //System.out.println("PLAYER WON WITH THIRTEENCARDSALL");
                             return true;
                         }
                     }
                 }
             }
        }
        return false;
    }

    public boolean isThirteen(int playerIndex, Hand[] hands, Hand playingArea) {
        List<Card> privateCards = hands[playerIndex].getCardList();
        List<Card> publicCards = playingArea.getCardList();
        boolean isThirteenPrivate = isThirteenCards(privateCards.get(0), privateCards.get(1));
        boolean isThirteenMixed = isThirteenMixedCards(privateCards, publicCards);
        boolean isThirteenAll = isThirteenCardsAll(privateCards.get(0), privateCards.get(1), publicCards.get(0), publicCards.get(1));
        return isThirteenMixed || isThirteenPrivate || isThirteenAll;
    }

    public void calculateScoreEndOfRound(Hand[] hands, Hand playingArea, int[] scores) {
        List<Boolean> isThirteenChecks = Arrays.asList(false, false, false, false);
        for (int i = 0; i < hands.length; i++) {
            isThirteenChecks.set(i, isThirteen(i, hands, playingArea));
        }
        List<Integer> indexesWithThirteen = new ArrayList<>();
        for (int i = 0; i < isThirteenChecks.size(); i++) {
            if (isThirteenChecks.get(i)) {
                indexesWithThirteen.add(i);
            }
        }
        long countTrue = indexesWithThirteen.size();
        Arrays.fill(scores, 0);
        if (countTrue == 1) {
            int winnerIndex = indexesWithThirteen.get(0);
            scores[winnerIndex] = 100;
        } else if (countTrue > 1) {
            for (Integer thirteenIndex : indexesWithThirteen) {
                scores[thirteenIndex] = calculateMaxScoreForThirteenPlayer(thirteenIndex, hands, playingArea);
            }

        } else {
            for (int i = 0; i < scores.length; i++) {
                scores[i] = getScorePrivateCard(hands[i].getCardList().get(0)) +
                        getScorePrivateCard(hands[i].getCardList().get(1));
            }
        }
    }

    public ArrayList<Card> findmaxcardsthatsumtothirteen(Hand hand, Hand playingArea) {
        List<Card> privateCards = hand.getCardList();
        List<Card> publicCards = playingArea.getCardList();
        ArrayList<Card> cardsThatSumToThirteen = new ArrayList<>();
        Card privateCard1 = privateCards.get(0);
        Card privateCard2 = privateCards.get(1);
        Card privateCard3 = privateCards.get(2);
        Card publicCard1 = publicCards.get(0);
        Card publicCard2 = publicCards.get(1);

        int maxScore = 0;
        if (isThirteenCards(privateCard1, privateCard2)) {
            int score = getScorePrivateCard(privateCard1) + getScorePrivateCard(privateCard2);
            if (maxScore < score) {
                maxScore = score;
                cardsThatSumToThirteen.add(privateCard1);
                cardsThatSumToThirteen.add(privateCard2);
            }
        }

        if (isThirteenCards(privateCard1, privateCard3)) {
            int score = getScorePrivateCard(privateCard1) + getScorePrivateCard(privateCard3);
            if (maxScore < score) {
                maxScore = score;
                cardsThatSumToThirteen.clear();
                cardsThatSumToThirteen.add(privateCard1);
                cardsThatSumToThirteen.add(privateCard3);
            }
        }

        if (isThirteenCards(privateCard2, privateCard3)) {
            int score = getScorePrivateCard(privateCard2) + getScorePrivateCard(privateCard3);
            if (maxScore < score) {
                maxScore = score;
                cardsThatSumToThirteen.clear();
                cardsThatSumToThirteen.add(privateCard2);
                cardsThatSumToThirteen.add(privateCard3);
            }
        }

        if (isThirteenCards(privateCard1, publicCard1)) {
            int score = getScorePrivateCard(privateCard1) + getScorePublicCard(publicCard1);
            if (maxScore < score) {
                maxScore = score;
                cardsThatSumToThirteen.clear();
                cardsThatSumToThirteen.add(privateCard1);
                cardsThatSumToThirteen.add(publicCard1);
            }
        }

        if (isThirteenCards(privateCard1, publicCard2)) {
            int score = getScorePrivateCard(privateCard1) + getScorePublicCard(publicCard2);
            if (maxScore < score) {
                maxScore = score;
                cardsThatSumToThirteen.clear();
                cardsThatSumToThirteen.add(privateCard1);
                cardsThatSumToThirteen.add(publicCard2);
            }
        }

        if (isThirteenCards(privateCard2, publicCard1)) {
            int score = getScorePrivateCard(privateCard2) + getScorePublicCard(publicCard1);
            if (maxScore < score) {
                maxScore = score;
                cardsThatSumToThirteen.clear();
                cardsThatSumToThirteen.add(privateCard2);
                cardsThatSumToThirteen.add(publicCard1);
            }
        }

        if(isThirteenCards(privateCard2, publicCard2)) {
            int score = getScorePrivateCard(privateCard2) + getScorePublicCard(publicCard2);
            if (maxScore < score) {
                maxScore = score;
                cardsThatSumToThirteen.clear();
                cardsThatSumToThirteen.add(privateCard2);
                cardsThatSumToThirteen.add(publicCard2);
            }
        }

        if(isThirteenCards(privateCard3, publicCard1)) {
            int score = getScorePrivateCard(privateCard3) + getScorePublicCard(publicCard1);
            if (maxScore < score) {
                maxScore = score;
                cardsThatSumToThirteen.clear();
                cardsThatSumToThirteen.add(privateCard3);
                cardsThatSumToThirteen.add(publicCard1);
            }
        }

        if(isThirteenCards(privateCard3, publicCard2)) {
            int score = getScorePrivateCard(privateCard3) + getScorePublicCard(publicCard2);
            if (maxScore < score) {
                maxScore = score;
                cardsThatSumToThirteen.clear();
                cardsThatSumToThirteen.add(privateCard3);
                cardsThatSumToThirteen.add(publicCard2);
            }
        }

        if(isThirteenCardsAll(privateCard1, privateCard2, publicCard1, publicCard2)){
            int score = getScorePrivateCard(privateCard1) + getScorePublicCard(publicCard1) +
                    getScorePrivateCard(privateCard2) + getScorePublicCard(publicCard2);
            if(maxScore < score){
                maxScore = score;
                cardsThatSumToThirteen.clear();
                cardsThatSumToThirteen.add(privateCard1);
                cardsThatSumToThirteen.add(privateCard2);
                cardsThatSumToThirteen.add(publicCard1);
                cardsThatSumToThirteen.add(publicCard2);
            }
        }

        if(isThirteenCardsAll(privateCard1, privateCard3, publicCard1, publicCard2)){
            int score = getScorePrivateCard(privateCard1) + getScorePublicCard(publicCard1) +
                    getScorePrivateCard(privateCard3) + getScorePublicCard(publicCard2);
            if(maxScore < score){
                maxScore = score;
                cardsThatSumToThirteen.clear();
                cardsThatSumToThirteen.add(privateCard1);
                cardsThatSumToThirteen.add(privateCard3);
                cardsThatSumToThirteen.add(publicCard1);
                cardsThatSumToThirteen.add(publicCard2);
            }
        }

        if(isThirteenCardsAll(privateCard2, privateCard3, publicCard1, publicCard2)){
            int score = getScorePrivateCard(privateCard2) + getScorePublicCard(publicCard1) +
                    getScorePrivateCard(privateCard3) + getScorePublicCard(publicCard2);
            if(maxScore < score){
                maxScore = score;
                cardsThatSumToThirteen.clear();
                cardsThatSumToThirteen.add(privateCard2);
                cardsThatSumToThirteen.add(privateCard3);
                cardsThatSumToThirteen.add(publicCard1);
                cardsThatSumToThirteen.add(publicCard2);
            }
        }

        return cardsThatSumToThirteen;
    }
}
