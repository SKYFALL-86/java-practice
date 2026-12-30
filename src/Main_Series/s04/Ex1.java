package Main_Series.s04;

public class Ex1 {
    public static void main(String[] args) {

        int i = 3, j = 5, r = 1;
        boolean b;
        r += i;                                  // r: 4
        r *= j + 2;                              // r: 28
        b = (false != false) | !(true == true);  // b: (false != false) | !(true == true)
                                                 //    false | !true
                                                 //    false | false = false
        b = !b || (i++ >= --j);                  // b: b = true || i = 3 j = 5
        b ^= b;                                  // b: b = false
        r = i++ - j--;                           // r: -2
        System.out.println(r);
    }
}
