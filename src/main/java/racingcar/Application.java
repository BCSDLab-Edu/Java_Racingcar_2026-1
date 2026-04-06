package racingcar;

public class Application {
    public static void main(String[] args) {

        String[] cars = Input.InputNames().split(",");
        Exception.ExceptionName(cars);

        int tryNum = Exception.ExceptionNum(Input.InputCount());

        RacingGame game = new RacingGame(cars);

        game.play(tryNum);
        game.printWinners();
    }
}
