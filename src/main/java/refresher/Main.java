package refresher;

public class Main {
    public static void main(String[] args) {
        System.out.println(new LoginAttempt("Maria", "90.90.90.90", LoginResult.FAILURE));
        System.out.println(new LoginAttempt("Esteban", "180.180.180.180", LoginResult.SUCCESS));
        System.out.println(new LoginAttempt("Sofia", "0.0.0.0", LoginResult.SUCCESS));
//        System.out.println(new LoginAttempt("", "0.0.0.0", LoginResult.SUCCESS));
    }
}


