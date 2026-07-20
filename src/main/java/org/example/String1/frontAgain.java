package org.example.String1;

public class frontAgain {

    public boolean frontAgain(String str) {
        if (str.length() > 1) {
            if (str.substring(0,2).equals(str.substring(str.length()-2))) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

}
