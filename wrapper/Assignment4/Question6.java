package Assignment4;

public class Question6 {
    public int safeParseInt(String input){
        try{
            return Integer.parseInt(input);
        } catch(NumberFormatException e){
            return -1;
        }
    }

    public void testMethod() {
        System.out.println(safeParseInt("123"));
        System.out.println(safeParseInt("abc"));
        System.out.println(safeParseInt("45.6"));
        System.out.println(safeParseInt("0"));
    }

    static void main(String[] args) {
        Question6 q6=new Question6();
        q6.testMethod();

    }

    }

