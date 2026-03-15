package Level1;

import java.util.Scanner;

public class CharArrayCompare {

    public static char[] getCharacters(String str) {

        char arr[] = new char[str.length()];

        for(int i = 0; i < str.length(); i++) {
            arr[i] = str.charAt(i);
        }

        return arr;
    }

    public static boolean compareArrays(char a[], char b[]) {

        if(a.length != b.length)
            return false;

        for(int i = 0; i < a.length; i++) {
            if(a[i] != b[i])
                return false;
        }

        return true;
    }
}