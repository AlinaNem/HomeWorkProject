package org.example.String1;

public class extraFront {

    public String extraFront(String str) {
        if (str.length() > 2) {
            str = str.substring(0,2);
            return str + str + str;
        } else if (str.length() == 2) {
            return str + str + str;
        } else {
            return str + str + str;
        }
    }

}
