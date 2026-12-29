package Main_Series.s03;

public class Ex3 {
    static String aPermission(boolean hasPermission, boolean paid) {

        System.out.println("> Permission status: [" + hasPermission + "]\n  Paid status: [" + paid + "]");
        String aAllowed = "> Access Allowed\n";
        String aDenied = "> Access Denied\n";
        if (hasPermission && paid) {  // hasPermission == true && paid == true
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
        System.out.println(aPermission(true, true) +
                "=======================================================================");
        System.out.println(aPermission(true, false) +
                "=======================================================================");
        System.out.println(aPermission(false, true) +
                "=======================================================================");
        System.out.println(aPermission(false, false) +
                "=======================================================================");
    }
}
