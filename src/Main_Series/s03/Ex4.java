package Main_Series.s03;

public class Ex4 {
    public static void main(String[] args) {
        int a = 0, b = 0, c = 0, d = 0, x;
        if (a < b) {
            if (c < d) {
                x = 1;
            } else if (a < c) {
                if (b < d) {
                    x = 2;
                } else {
                    x = 3;
                }
            } else {
                x = 6;
            }
        } else {
            x = 7;
        }
        System.out.println("> " + x);
    }
}

/*
if (a < b)
    if (c < d)
        x = 1;
    else
        if (a < c)
            if (b < d)
                x = 2;
            else
                x = 3;
        else
            if (a < d)
                if (b > c)
                    x = 4;
                else
                    x = 5;
            else
                x = 6;
else
    x = 7;
 */