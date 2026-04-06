package racingcar;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class Input2 {
    List<Car> cars = new ArrayList<>();

    public List<Car> vCarNames(String a){
        String[] carNames = a.split(",");
        for (String name : carNames) {
            if (name.isEmpty()) {throw new IllegalArgumentException("비어있음");}
            if (name.length()>5) {throw new IllegalArgumentException("5자초과");}
            if (name.contains(" ")) {throw new IllegalArgumentException("공백포함됨");}
            cars.add(new Car(name));
        }

        Set<String> dupCheck = new HashSet<>();
        for (Car c: cars){dupCheck.add(c.name);}

        if (dupCheck.size() != cars.size()) {throw new IllegalArgumentException("중복");}
        return cars;

    }

    public int vTestCase(String num){
        int n;
        try {
            n=Integer.parseInt(num);

        } catch (Exception e){
            throw new IllegalArgumentException("숫자비었음");
        }
        if (n<=0){
            throw new IllegalArgumentException("0번이하");
        }
        return n;
    }
}
