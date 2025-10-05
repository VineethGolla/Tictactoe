package Tictactoe.Controllers;

import Tictactoe.Strategies.winningstrategy.WinningStrategy;
import Tictactoe.exceptions.BOTCountInvalidexception;
import Tictactoe.exceptions.PlayerCountNotValidException;
import Tictactoe.models.Game;
import Tictactoe.models.Player;

import java.util.List;

public class GameController {
    public Game startGame(int dimension, List<Player> players, List<WinningStrategy> winningStrategies) throws BOTCountInvalidexception, PlayerCountNotValidException {
        return Game.getBuilder().
                setDimension(dimension).
                setPlayers(players).
                setWinningStrategies(winningStrategies).
                build();
    }

    public void makeMove(Game game){

        game.makeMove();
    }

    public void undo(){

    }

    public void printBoard(Game game){
        game.printBoard();
    }

    public void unDo(Game game){
        game.unDo();
    }
}
