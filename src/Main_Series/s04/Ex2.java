package Main_Series.s04;

public class Ex2 {

    public static void main(String[] args) {
        int i, k = 4;            // (*) i = 0; k = 4
        char c = 'a';
        i = k++;                 // (*) i = 4; k = 5; i = 5
        c += 2;                  // (*) c = 'c'
        boolean b = (c == 'c');  // (*) b = true
        i *= --k;                // (*) i = 16; k = 4
    }
}
