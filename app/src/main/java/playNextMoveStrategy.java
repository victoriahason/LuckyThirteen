import ch.aplu.jcardgame.*;
import java.util.*;

public interface playNextMoveStrategy {
    public Card playNextMove(Hand hand, Hand playingArea, ArrayList<Rank> discardedcards);
    //returns the discarded card
}
