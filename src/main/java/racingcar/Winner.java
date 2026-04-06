package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Winner {
    List<Car> cars = new ArrayList<>();
    public Winner(List<Car> cars){
        this.cars = cars;
    }

    public List<String> findWinner() {
        List<String> winner = new ArrayList<>();
        int max = 0;
        for (Car c : cars) {
            if (max == c.getMoveCount()) {
                winner.add(c.name);
            } else if (max < c.getMoveCount()) {
                winner.clear();
                max = c.getMoveCount();
                winner.add(c.name);
            }
        }
        return winner;
    }
}
