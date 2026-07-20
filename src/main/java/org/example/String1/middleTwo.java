package org.example.String1;

public class middleTwo {

    public String middleTwo(String str) {
        int middle = str.length() / 2;
        String result = str.substring(middle-1, middle+1);
        return result;
    }

}
