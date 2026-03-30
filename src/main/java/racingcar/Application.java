package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String[] cars = inputCar();
        int rounds = inputCarmoveNumber();
        int[] distances = move(cars, rounds);
        printWinners(cars, distances);
    }

    private static String[] inputCar(){
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String carName = Console.readLine(); //이름 입력받기
        String[] names = carName.split(",", -1); //쉼표 구분

        for (int i = 0; i < names.length; i++) { //이름 중북 불가능
            for (int j = i + 1; j < names.length; j++) {
                if (names[i].equals(names[j])) {
                    throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
                }
            }
        }

        for (int i = 0; i < names.length; i++) {
            if (names[i].contains(" ")) { //공백 불가
                throw new IllegalArgumentException("자동차 이름에 공백이 포함될 수 없습니다.");
            }
            if (names[i].isEmpty()) { //빈칸 불가
                throw new IllegalArgumentException("빈 이름은 입력할 수 없습니다.");
            }
            if (names[i].length() > 5) { //5자 이하
                throw new IllegalArgumentException("자동차 이름은 5자 이하입니다.");
            }
        }

        return names;
    } //자동차 이름 입력

    private static int inputCarmoveNumber() {
        System.out.println("자동차 이동 횟수를 입력해 주세요: ");
        String moveNumber = Console.readLine(); //자동차 이동 횟수 입력받기
        int moveCount;
        try {
            moveCount = Integer.parseInt(moveNumber); //정수로 변환
            if (moveCount <= 0) //0개 이하 오류
                throw new IllegalArgumentException("1회 이상 입력가능합니다.");
        } catch (NumberFormatException e) { //숫자 아니면 오류
            throw new IllegalArgumentException("숫자만 입력 가능합니다.");
        }
        return moveCount;
    }//자동차 이동횟수

    private static void moveCar(int[] distances, int index) {
        int random = Randoms.pickNumberInRange(0, 9); // 0~9 랜덤 숫자 추출
        if (random >= 4) {// 4 이상이면 전진
            distances[index]++;
        }
    }//랜덤 값

    private static void printCarProgress(String carName, int distance) {
        System.out.print(carName + " : "); // 자동차 이름 출력
        for (int i = 0; i < distance; i++) { // 이동 거리만큼 '-' 출력
            System.out.print("-");
        }
        System.out.println(); //차량 구분
    }//자동차 전진 출력

    private static int[] move(String[] cars, int rounds) {
        int[] distances = new int[cars.length]; // 각 자동차 이동 거리
        System.out.println("\n실행 결과");
        for (int i = 0; i < rounds; i++) { // 라운드 반복
            for (int j = 0; j < cars.length; j++) { // 각 자동차 반복
                moveCar(distances, j); // 이동
                printCarProgress(cars[j], distances[j]); // 진행 상태 출력
            }
            System.out.println(); // 라운드 구분
        }
        return distances;
    }//자동차 이동

    private static void printWinners(String[] cars, int[] distances) {
        int maxDistance = 0; //최대 이동거리
        for (int distance : distances) {
            if (distance > maxDistance) { //이동거리가 가장 큰 수로 저장
                maxDistance = distance;
            }
        }

        System.out.print("최종 우승자 : ");
        boolean first = true; //우승자 중 맨앞
        for (int i = 0; i < cars.length; i++) { //최대거리로 우승자 찾기
            if (distances[i] == maxDistance) {
                if (!first) { //처음 우승자 제외하고 쉼표 추가
                    System.out.print(", ");
                }
                System.out.print(cars[i]);
                first = false; //우승자 한명 나오면 false로 (쉼표추가)
            }
        }
        System.out.println();
    }//우승자 발표

}
