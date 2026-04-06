package racingcar;

import java.util.*;
import camp.nextstep.edu.missionutils.Randoms;

public class Game {
    private final int n;
    private final List<Car> cars;
    public Game(List<Car> cars, int n) {
        this.cars = cars;
        this.n = n;
    }

    public void start() {
        for (int i = n; i > 0; i--) {
            for (Car c : cars) {
                int r = Randoms.pickNumberInRange(0, 9);
                if (r >= 4) {
                    c.move();
                }
                System.out.printf("%s : %s%n", c.name, "-".repeat(c.getMoveCount()));
            }
            System.out.println();
        }
    }
}
