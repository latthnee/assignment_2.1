public class task7 {
    public static void main(String[] args) {
        String username = "Amirkhan";
        signIn(username);
    }

    public static void signIn(String username){
        if (username.equals("user"))
            return;

        System.out.println("Welcome " + username);
        System.out.println("Missed you very much, " + username);
    }
}
