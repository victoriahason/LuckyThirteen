import ch.aplu.jcardgame.*;
import java.util.*;

public class Dealer implements cardActions{
    private static volatile Dealer instance = null;

    private Dealer(){}
    public static synchronized Dealer getInstance(){
        if(instance == null){
            instance = new Dealer();
        }
        return instance;
    }

    public void dealingOut(Hand[] hands, int nbPlayers, int nbCardsPerPlayer, int nbSharedCards, Properties properties, Player[] players, Hand playingArea, Hand pack, Random random) {


        String initialShareKey = "shared.initialcards";
        String initialShareValue = properties.getProperty(initialShareKey);
        if (initialShareValue != null) {
            String[] initialCards = initialShareValue.split(",");
            for (String initialCard : initialCards) {
                if (initialCard.length() <= 1) {
                    continue;
                }
                Card card = getCardFromList(pack.getCardList(), initialCard);
                if (card != null) {
                    card.removeFromHand(true);
                    playingArea.insert(card, true);
                }
            }
        }
        int cardsToShare = nbSharedCards - playingArea.getNumberOfCards();

        for (int j = 0; j < cardsToShare; j++) {
            if (pack.isEmpty()) return;
            Card dealt = randomCard(pack.getCardList(), random);
            dealt.removeFromHand(true);
            playingArea.insert(dealt, true);
        }

        for (int i = 0; i < nbPlayers; i++) {
            String initialCardsKey = "players." + i + ".initialcards";
            String initialCardsValue = properties.getProperty(initialCardsKey);
            if (initialCardsValue == null) {
                continue;
            }
            String[] initialCards = initialCardsValue.split(",");
            for (String initialCard: initialCards) {
                if (initialCard.length() <= 1) {
                    continue;
                }
                Card card = getCardFromList(pack.getCardList(), initialCard);
                if (card != null) {
                    card.removeFromHand(false);
                    players[i].getHand().insert(card, false);
                    //hands[i].insert(card, false);
                }
            }
        }

        for (int i = 0; i < nbPlayers; i++) {
            int cardsToDealt = nbCardsPerPlayer - players[i].getHand().getNumberOfCards();
            // int cardsToDealt = nbCardsPerPlayer - hands[i].getNumberOfCards();
            for (int j = 0; j < cardsToDealt; j++) {
                if (pack.isEmpty()) return;
                Card dealt = randomCard(pack.getCardList(), random);
                dealt.removeFromHand(false);
                players[i].getHand().insert(dealt, false);
                // hands[i].insert(dealt, false);
            }
        }
    }

    public static Card randomCard(ArrayList<Card> list, Random random) {
        int x = random.nextInt(list.size());
        return list.get(x);
    }

    public void dealACardToHand(Hand hand, Random random, Hand pack) {
        if (pack.isEmpty()) return;
        Card dealt = randomCard(pack.getCardList(), random);
        dealt.removeFromHand(false);
        hand.insert(dealt, true);
    }

}