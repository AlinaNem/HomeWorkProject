package org.example.String1;

public class conCat {

    public String conCat(String a, String b) {
        if (a.length() == 0 || b.length() == 0) {
            return a.concat(b);
        } else if (a.substring(a.length() - 1).equals(b.substring(0))) {
            return a.concat(b.substring(1, b.length()));
        } else if (b.substring(0, 1).equals(a.substring(a.length() - 1))) {
            return a.substring(0, a.length() - 1).concat(b);
        } else {
            return a.concat(b);
        }
    }

}
