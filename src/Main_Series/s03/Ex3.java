package Main_Series.s03;

public class Ex3 {
    static String aPermission(int age, boolean hasPermission, boolean paid) {

        System.out.println("> Age: [" + age + "]\n  Permission status: [" + hasPermission + "]\n  Paid status: [" + paid + "]");
        String aAllowed = "> Access Allowed\n";
        String aDenied = "> Access Denied\n";
        if (age >= 18 && hasPermission && paid) {
            return aAllowed;
        }
        return aDenied;
    }

    public static void main(String[] args) {

        System.out.println("""
                =======================================================================
                                                    Ex3.
                =======================================================================
                """);
        System.out.println(aPermission(18, true, true) +
                "=======================================================================");
        System.out.println(aPermission(18, true, false) +
                "=======================================================================");
        System.out.println(aPermission(18, false, true) +
                "=======================================================================");
        System.out.println(aPermission(18, false, false) +
                "=======================================================================");
    }
}
