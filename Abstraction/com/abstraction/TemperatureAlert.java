package com.abstraction;
import java.util.function.Predicate;
public class TemperatureAlert {

    public static void main(String[] args) {

        TemperatureAlert obj = new TemperatureAlert();

        obj.checkTemperature(28.5);
        obj.checkTemperature(35.2);
    }
    public void checkTemperature(double temp) {

        Predicate<Double> isHighTemp = t -> t > 30;

        if (isHighTemp.test(temp)) {
            System.out.println("Alert! High Temperature: " + temp);
        } else {
            System.out.println("Temperature is normal: " + temp);
        }
    }
}