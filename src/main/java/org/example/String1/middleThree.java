package org.example.String1;

public class middleThree {

    public String middleThree(String str) {
        int mid = str.length() / 2;
        String result = str.substring(mid-1, mid+2);
        return result;
    }

}
