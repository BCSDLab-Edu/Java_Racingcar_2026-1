package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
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



}
