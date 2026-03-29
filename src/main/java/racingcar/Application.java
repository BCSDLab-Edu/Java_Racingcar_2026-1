package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        Scanner sc = new Scanner(System.in);   //scanner는 scanf 처럼 사용
        String[] cars = sc.nextLine().split(",");   //, 를 통하여 구별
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
                    throw new IllegalArgumentException("중복 이름 불가");  //IllegalArgumentException을 사용하여 조건이 맞지않으면 프로그램 종료
                }
            }
        }
        System.out.println("시도할 회수는 몇회인가요?");
        String input = sc.nextLine();
        int tryNum;
        try {
            tryNum = Integer.parseInt(input);   //문자열을 정수형으로 바꿈 만약 정수형으로 안바뀌면
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("횟수는 숫자여야 함");  //catch에 있는 문장을 읽고 IllegalArgumentException을 통하여 프로그램 종료
        }
        int[] arr = new int[cars.length];
        if (tryNum < 1) {
            throw new IllegalArgumentException("횟수는 1 이상");
        }
        System.out.println();
        System.out.println("실행 결과");
        for (int i = 0; i < tryNum; i++) {
            for (int j = 0; j < cars.length; j++) {
                int randNum = Randoms.pickNumberInRange(0, 9);   //기존에 import java.util.Random을 사용하였었는데 테스트가 통과하지 않아 바꿨습니다!
                if (randNum >= 4) {
                    arr[j] += 1;
                }
                System.out.print(cars[j] + " : ");  //print까지 써줌으로써 이어서 -가 나오도록 합니다.
                for (int k = 0; k < arr[j]; k++) {
                    System.out.print("-");
                }
                System.out.println();
            }
            System.out.println();
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];                //배열 값중 가장큰 값을 max로 저장
            }
        }
        System.out.print("최종 우승자 : ");
        boolean first = true;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == max) {
                if (!first) {                //ex)4,2,4 라면 처음 값이 max에 들어가고 이걸 통과한후 출력됨 이후 false 로 바뀜
                    System.out.print(", ");  // 2는 그냥 통과, 다시 4가 왔을때 !false는 true 이므로 , 후 출력
                }
                System.out.print(cars[i]);
                first = false;
            }
        }
    }
}
// 자동차를 배열로 받고 시행횟수 받고 배열만들고
// 랜덤함수 돌리고 숫자 넘으면 -를 배열에 들어간 숫자만큼 반복하고
//비교 하고 최종우승자 나오게해보자