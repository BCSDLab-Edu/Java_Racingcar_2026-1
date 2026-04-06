package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class RacingGame {
    private final String[] cars;
    private final int[] positions;

    public RacingGame(String[] cars) {
        this.cars = cars;
        this.positions = new int[cars.length];
    }

    public void play(int tryNum) {
        System.out.println();
        System.out.println("실행 결과");

        for (int i = 0; i < tryNum; i++) {
            for (int j = 0; j < cars.length; j++) {
                if (Randoms.pickNumberInRange(0, 9) >= 4) {
                    positions[j]++;
                }
                System.out.print(cars[j] + " : ");
                System.out.println("-".repeat(positions[j]));
            }
            System.out.println();
        }
    }

    public void printWinners() {
        int max = 0;

        for (int i = 0; i < positions.length; i++) {
            if (positions[i] > max) {
                max = positions[i];
            }
        }

        System.out.print("최종 우승자 : ");
        boolean first = true;

        for (int i = 0; i < positions.length; i++) {
            if (positions[i] == max) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print(cars[i]);
                first = false;
            }
        }

        System.out.println();
    }
}
