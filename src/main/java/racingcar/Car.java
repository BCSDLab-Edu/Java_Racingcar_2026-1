package racingcar;

class Car {// 클래스 이름 단수형으로
    String name;
    int moveCount;

    public Car(String name) {
        this.name = name;
    }    public void move(){
        moveCount++;
    }
    public int getMoveCount(){
        return moveCount;
    }
}