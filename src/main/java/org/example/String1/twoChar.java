package org.example.String1;

public class twoChar {

    public String twoChar(String str, int index) {
        if (str.length() > 2) {
            if (str.length() >= index + 2 && index > 0) {
                return str.substring(index, index + 2);
            } else {
                return str.substring(0, 2);
            }
        } else {
            return str = "";
        }
    }

}
