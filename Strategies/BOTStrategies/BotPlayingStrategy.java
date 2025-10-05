package Tictactoe.Strategies.BOTStrategies;

import Tictactoe.models.Board;
import Tictactoe.models.Cell;

public interface BotPlayingStrategy {
    Cell chooseCellToPlay(Board board);
}
