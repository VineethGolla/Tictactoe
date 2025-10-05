package Tictactoe.Factory;

import Tictactoe.Strategies.BOTStrategies.BotPlayingStrategy;
import Tictactoe.Strategies.BOTStrategies.EasyBotPlayingStrategy;
import Tictactoe.Strategies.BOTStrategies.HardBotPlayingStrategy;
import Tictactoe.Strategies.BOTStrategies.MediumBotPlayingStrategy;
import Tictactoe.enums.BotDifficultyLevel;

public class BotPlayingStrategyFactory {
    public static BotPlayingStrategy getBotPlayingStrategyFactory(BotDifficultyLevel botDifficultyLevel) {
        if(botDifficultyLevel.equals(BotDifficultyLevel.EASY)){
            return new EasyBotPlayingStrategy();
        }else if(botDifficultyLevel.equals(BotDifficultyLevel.MEDIUM)){
            return new MediumBotPlayingStrategy();
        }else{
            return new HardBotPlayingStrategy();
        }
    }
}
