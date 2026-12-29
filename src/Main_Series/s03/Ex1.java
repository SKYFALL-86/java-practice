package Main_Series.s03;

public class Ex1 {
    static String aPermission(int age, boolean accompanied, boolean authorisation) {

        System.out.println("> " + age + "; " + accompanied + "; " + authorisation + ";");
        String result = "";
        if (age >= 18 && accompanied == false && authorisation == false) {
            System.out.println("> Access Allowed\n");
        } else if (age >= 18 && accompanied == true && authorisation == true) {
            System.out.println("> Error\n");
        } else if (age < 18 && accompanied == true && authorisation == true) {
            System.out.println("> Access Accepted\n");
        } else if (age < 18 && accompanied == false && authorisation == true) {
            System.out.println("> Access Denied\n");
        } else if (age < 18 && accompanied == true && authorisation == false) {
            System.out.println("> Access Denied\n");
        } else if (age < 18 && accompanied == false && authorisation == false) {
            System.out.println("> Access Denied\n");
        }
        return result;
    }

    public static void main(String[] args) {

        System.out.println("""
                =======================================================================
                                                    Ex1.
                =======================================================================
                """);
        System.out.print(aPermission(16, false, false));
        System.out.print(aPermission(16, false, true));
        System.out.print(aPermission(16, true, false));
        System.out.print(aPermission(16, true, true));
    }
}
