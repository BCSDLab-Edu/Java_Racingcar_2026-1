package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Application {
    public static void main(String[] args) {

        String[] cars = Input.InputNames().split(",");
        int max = 0;
        Exception.ExceptionName(cars);
        int tryNum = Exception.ExceptionNum(Input.InputCount());
        int[] arr = new int[cars.length];

        System.out.println();
        System.out.println("실행 결과");

        for (int i = 0; i < tryNum; i++) {
            for (int j = 0; j < cars.length; j++) {
                if (Randoms.pickNumberInRange(0, 9) >= 4) {
                    arr[j]++;
                }
                System.out.print(cars[j] + " : ");
                System.out.println("-".repeat(arr[j]));
            }
            System.out.println();
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
        }

        System.out.print("최종 우승자 : ");
        boolean first = true;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == max) {
                if (!first) System.out.print(", ");
                System.out.print(cars[i]);
                first = false;
            }
        }

        System.out.println();
    }
}
