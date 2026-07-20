package org.example.String1;

public class minCat {

    public String minCat(String a, String b) {
        if (a.length() > b.length()) {
            return a.substring(a.length() - b.length()).concat(b);
        } else if (a.length() < b.length()) {
            return a + b.substring(b.length() - a.length());
        } else {
            return "";
        }
    }

}
