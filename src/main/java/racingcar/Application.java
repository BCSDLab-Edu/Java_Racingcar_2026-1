package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        Scanner sc = new Scanner(System.in);
        String[] cars = sc.nextLine().split(",");
        int max = 0;    //우승자 구할때 사용

        for (int i = 0; i < cars.length; i++) {
            if (cars[i].isEmpty()) {
                throw new IllegalArgumentException("이름은 비어 있을 수 없음");
            }
            if (!cars[i].equals(cars[i].trim())) {
                throw new IllegalArgumentException("이름에 공백 불가");
            }
            if (cars[i].length() > 5) {
                throw new IllegalArgumentException("이름은 5자 이하");
            }
            for (int j = i + 1; j < cars.length; j++) {
                if (cars[i].equals(cars[j])) {
                    throw new IllegalArgumentException("중복 이름 불가");
                }
            }
        }

        System.out.println("시도할 회수는 몇회인가요?");
        String input = sc.nextLine();

        int tryNum;
        try {
            tryNum = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("횟수는 숫자여야 함");
        }

        int[] arr = new int[cars.length];
        if (tryNum < 1) {
            throw new IllegalArgumentException("횟수는 1 이상");
        }

        System.out.println();
        System.out.println("실행 결과");
        String a = "-";

        for (int i = 0; i < tryNum; i++) {
            for (int j = 0; j < cars.length; j++) {

                if (Randoms.pickNumberInRange(0, 9) >= 4) {
                    arr[j] += 1;
                }
                System.out.print(cars[j] + " : ");
                System.out.println(a.repeat(arr[j]));
            }
            System.out.println();
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.print("최종 우승자 : ");
        boolean first = true;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == max) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print(cars[i]);
                first = false;
            }
        }
    }
}
