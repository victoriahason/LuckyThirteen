import ch.aplu.jcardgame.Card;
import ch.aplu.jcardgame.Deck;
import ch.aplu.jcardgame.Hand;
import ch.aplu.jgamegrid.Location;

import java.util.ArrayList;
import java.util.List;

public class Player{

    private List<String> autoMovements = new ArrayList<>();
    private Location location;
    private Location scoreLocation;
    private Hand hand;
    private int score;

    private int autoIndexHand = 0;

    public playNextMoveStrategy strategy;
    //^^while reading in properties, assign the strategy of the player to whatever applies
    //or don't apply if the player is human


    public Player(Location location, Location scoreLocation){
        this.location = location;
        this.scoreLocation = scoreLocation;
    }

    public Player(){

    }


    public List<String> getAutoMovements(){
        return autoMovements;
    }
    public void setPlayerMovement(List<String> moves){
        this.autoMovements = moves;
    }

    public void setHand(Hand hand){
        this.hand = hand;
    }

    public Hand getHand(){
        return hand;
    }

    public void setScore(int score){
        this.score = score;
    }

    public int getScore(){
        return score;
    }

    public void setStrategy(playNextMoveStrategy strategy){
        this.strategy = strategy;
    }

    public int getAutoIndexHand() {
        return autoIndexHand;
    }

    public void setAutoIndexHand(int autoIndexHand){
        this.autoIndexHand = autoIndexHand;
    }

    // @Override
    public void playNextMove(){

    }


}