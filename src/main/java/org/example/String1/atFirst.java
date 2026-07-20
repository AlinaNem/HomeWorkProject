package org.example.String1;

public class atFirst {

    public String atFirst(String str) {
        if (str.length() == 1) {
            return str + "@";
        }
        if (str.length() == 0) {
            return "@@";
        } else {
            return str.substring(0, 2);
        }
    }

}
