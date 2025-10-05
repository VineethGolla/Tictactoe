package Tictactoe.Strategies.winningstrategy;

import Tictactoe.models.Move;

public interface WinningStrategy {
    boolean checkWinner(Move move, int N);

    //handle unDo
    void handleunDo(Move move,int N);
}
