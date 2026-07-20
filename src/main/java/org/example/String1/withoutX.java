package org.example.String1;

public class withoutX {

    public String withoutX(String str) {
        if (str.length() == 1 && str.contains ("x")){
            return "";
        } if (str.startsWith("x") && str.endsWith("x")) {
            return str.substring(1, str.length()-1);
        } else if (str.endsWith("x")) {
            return str.substring(0, str.length()-1);
        } else if (str.startsWith("x")) {
            return str.substring(1);
        } else if (str.length() == 1 && str.contains("x")) {
            return "";
        } else {
            return str;
        }
    }

}
