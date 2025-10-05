package Tictactoe.Strategies.BOTStrategies;

import Tictactoe.enums.CellState;
import Tictactoe.models.Board;
import Tictactoe.models.Cell;

import java.util.List;

public class EasyBotPlayingStrategy implements BotPlayingStrategy {

    @Override
    public Cell chooseCellToPlay(Board board) {
        for(List<Cell> cells : board.getBoard()) {
            for (Cell cell : cells) {
                if (cell.getCellState().equals(CellState.EMPTY)) {
                    return cell;
                }
            }
        }
        return null;
    }
}
