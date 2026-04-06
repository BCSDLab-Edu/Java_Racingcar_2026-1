package racingcar;

public class Exception {
    public static void ExceptionName(String[] cars){

        for (int i = 0; i < cars.length; i++) {
            if (cars[i].isBlank()) {
                throw new IllegalArgumentException("이름은 비어 있을 수 없습니다.");
            }
            if (!cars[i].equals(cars[i].trim())) {
                throw new IllegalArgumentException("이름 앞뒤 공백은 허용되지 않습니다.");
            }
            if (cars[i].contains(" ")) {
                throw new IllegalArgumentException("이름에 공백은 포함될 수 없습니다.");
            }
            if (cars[i].length() > 5) {
                throw new IllegalArgumentException("이름은 5자 이하여야 합니다.");
            }

            for (int j = i + 1; j < cars.length; j++) {
                if (cars[i].equals(cars[j])) {
                    throw new IllegalArgumentException("중복된 이름은 사용할 수 없습니다.");
                }
            }
        }
    }
    public static int ExceptionNum(String input) {
        try {
            int tryNum = Integer.parseInt(input);

            if (tryNum < 1) {
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }

            return tryNum;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}
