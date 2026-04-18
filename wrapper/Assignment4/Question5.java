package Assignment4;

public class Question5 {
    public void wrapperMethods() {

        int a = Integer.parseInt("123");
        System.out.println("Integer.parseInt:" + a);

        double b = Double.parseDouble("3.14");
        System.out.println("Double.parseDouble:" + b);

        boolean c = Boolean.parseBoolean("true");
        System.out.println("Boolean.parseBoolean:" + c);

        String d = Integer.toBinaryString(10);
        System.out.println("Binary of 10:" + d);

        boolean e = Character.isDigit('5');
        System.out.println("Is '5' a digit:" + e);

        char f = Character.toUpperCase('a');
        System.out.println("Uppercase of 'a':" + f);
    }

    static void main(String[] args) {
        Question5 q5= new Question5();
        q5.wrapperMethods();

    }
    }

