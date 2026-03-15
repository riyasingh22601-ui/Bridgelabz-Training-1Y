package Level3;
import java.util.Scanner;

class BMIProgram {

    static String getStatus(double bmi) {

        if (bmi <= 18.4)
            return "Underweight";
        else if (bmi <= 24.9)
            return "Normal";
        else if (bmi <= 39.9)
            return "Overweight";
        else
            return "Obese";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double data[][] = new double[10][2]; // weight, height
        String result[][] = new String[10][4];

        for (int i = 0; i < 10; i++) {

            System.out.println("Person " + (i + 1));

            System.out.print("Enter weight (kg): ");
            data[i][0] = sc.nextDouble();

            System.out.print("Enter height (cm): ");
            data[i][1] = sc.nextDouble();
        }

        for (int i = 0; i < 10; i++) {

            double weight = data[i][0];
            double height = data[i][1] / 100; // convert to meter

            double bmi = weight / (height * height);

            result[i][0] = String.valueOf(weight);
            result[i][1] = String.valueOf(data[i][1]);
            result[i][2] = String.valueOf(bmi);
            result[i][3] = getStatus(bmi);
        }

        System.out.println("\nWeight  Height  BMI  Status");

        for (int i = 0; i < 10; i++)
            System.out.println(result[i][0] + "  " + result[i][1] + "  " + result[i][2] + "  " + result[i][3]);
    }
}
