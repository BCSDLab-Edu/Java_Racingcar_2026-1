package racingcar;
import java.util.*;


public class Application {
    public static void main(String[] args) {


        List<Car> cars=new ArrayList<>();
        Input input= new Input();
        Input2 input2=new Input2();
        cars =input2.vCarNames(input.carName());
        int n=input2.vTestCase(input.testCase());


        System.out.println();
        System.out.println("실행 결과");

        Game game=new Game(cars,n);
        game.start();


        Winner w = new Winner(cars);
        List<String> winner = w.findWinner();

        System.out.println("최종 우승자 : "+String.join(", ",winner));
        System.out.println();

    }

}
