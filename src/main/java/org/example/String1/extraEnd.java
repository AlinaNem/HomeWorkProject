package org.example.String1;

public class extraEnd {

    public String extraEnd(String str) {
        String word = str.substring(str.length()-2);
        return word+word+word;
    }

}
