package teamProject;

import teamProject.model.Car;
import java.util.Arrays;

public class testIO {
    public static void main(String[] args) {
        Car[] car = InputManager.createRandomArray(100);
        System.out.println(Arrays.toString(car));

        OutputManager.saveToFile(car, "car_test.txt");
    }
}
