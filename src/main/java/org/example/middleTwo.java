package org.example;

public class middleTwo {

    public String middleTwo(String str) {
        int middle = str.length() / 2;
        String result = str.substring(middle-1, middle+1);
        return result;
    }

}
