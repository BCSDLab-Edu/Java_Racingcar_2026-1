/*package racingcar;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
    }
}*/

package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        // 1. 자동차 이름 입력 및 객체 생성
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String inputNames = Console.readLine();
        List<Car> cars = createCars(inputNames);

        // 2. 시도 횟수 입력
        System.out.println("시도할 회수는 몇회인가요?");
        int tryCount = parseTryCount(Console.readLine());

        // 3. 경주 진행 및 결과 출력
        System.out.println("\n실행 결과");
        for (int i = 0; i < tryCount; i++) {
            playRound(cars); // 한 라운드 진행
            printRoundResult(cars); // 결과 출력
        }

        // 4. 최종 우승자 판별 및 출력
        printFinalWinner(cars);
    }

    /**
     * 입력받은 문자열을 쉼표 기준으로 나누어 자동차 리스트를 만듭니다.
     */
    private static List<Car> createCars(String input) {
        String[] names = input.split(",");
        List<Car> cars = new ArrayList<>();
        for (String name : names) {
            String trimmedName = name.trim();
            validateName(trimmedName); // 이름 유효성 검사
            cars.add(new Car(trimmedName));
        }
        return cars;
    }

    /**
     * 자동차 이름이 5자를 초과하거나 비어있는지 확인합니다.
     */
    private static void validateName(String name) {
        if (name.isEmpty() || name.length() > 5) {
            // 요구 사항: 잘못된 값 입력 시 IllegalArgumentException 발생
            throw new IllegalArgumentException("이름은 1자 이상, 5자 이하만 가능합니다.");
        }
    }

    /**
     * 입력받은 시도 횟수를 정수로 변환하며 예외를 처리합니다.
     */
    private static int parseTryCount(String input) {
        try {
            int count = Integer.parseInt(input);
            if (count < 0) {
                throw new IllegalArgumentException("시도 횟수는 0 이상이어야 합니다.");
            }
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }

    /**
     * 모든 자동차에 대해 무작위 값을 구하고 전진 여부를 결정합니다.
     */
    private static void playRound(List<Car> cars) {
        for (Car car : cars) {
            // 요구 사항: 0에서 9 사이의 무작위 값 구하기
            int randomNumber = Randoms.pickNumberInRange(0, 9);
            // 요구 사항: 무작위 값이 4 이상일 경우 전진
            if (randomNumber >= 4) {
                car.move();
            }
        }
    }

    /**
     * 현재 라운드에서 각 자동차의 위치를 '-' 기호로 시각화하여 출력합니다.
     */
    private static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            // repeat() 메서드를 사용해 위치만큼 '-'를 반복 출력합니다.
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println(); // 라운드 구분을 위한 줄바꿈
    }

    /**
     * 경주가 끝난 후 가장 멀리 간 우승자들을 찾아 출력합니다.
     */
    private static void printFinalWinner(List<Car> cars) {
        int maxPosition = getMaxPosition(cars); // 1. 최고 기록 찾기
        List<String> winners = new ArrayList<>();

        for (Car car : cars) {
            // 2. 최고 기록과 일치하는 우승자 선별
            addIfWinner(winners, car, maxPosition);
        }
        // 요구 사항: 우승자가 여러 명일 경우 쉼표(,)로 구분
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }

    /**
     * 자동차들 중 가장 높은 위치 값을 반환합니다.
     */
    private static int getMaxPosition(List<Car> cars) {
        int max = 0;
        for (Car car : cars) {
            // 3항 연산자를 쓰지 않기 위해 Math.max 사용
            max = Math.max(max, car.getPosition());
        }
        return max;
    }

    /**
     * 자동차의 위치가 최고 기록과 같다면 우승자 명단에 추가합니다.
     * (들여쓰기 깊이를 줄이기 위해 메서드로 분리)
     */
    private static void addIfWinner(List<String> winners, Car car, int maxPosition) {
        if (car.getPosition() == maxPosition) {
            winners.add(car.getName());
        }
    }
}

/**
 * 자동차의 정보를 담는 클래스입니다.
 * 이름(name)과 위치(position) 데이터를 가집니다.
 */
class Car {
    private final String name;
    private int position = 0;

    public Car(String name) {
        this.name = name;
    }

    // 자동차를 한 칸 전진시킵니다.
    public void move() {
        this.position++;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}





