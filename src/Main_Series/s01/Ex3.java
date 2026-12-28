package Main_Series.s01;

public class Ex3 {

    static String pName() {
        String personalName = "Alex";
        return personalName;
    }

    static int pAge() {
        int personalAge = 20;
        return personalAge;
    }

    static double pHeight() {
        double personalHeight = 1.80;
        return personalHeight;
    }

    public static void main(String[] args) {
        System.out.println("""
                =======================================================================
                                                    Ex3.
                =======================================================================
                """);
        System.out.println("> Name: " + pName() + "\n> Age: " + pAge() + "\n> Height: " + pHeight());
    }
}
