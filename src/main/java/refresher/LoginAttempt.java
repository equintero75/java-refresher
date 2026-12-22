package refresher;

import java.util.Locale;

public class LoginAttempt {
    private final String username;
    private final String ip;
    private final LoginResult result;

    public LoginAttempt(String username, String ip, LoginResult result){
        if (username == null || username.isBlank()){
            throw new IllegalArgumentException("username is null or blank");
        }
        this.username = username.toLowerCase(Locale.ROOT).trim();
        this.ip = ip;
        this.result = result;
    }

    public String getUsername() {
        return username;
    }

    public String getIp() {
        return ip;
    }

    public LoginResult getResult() {
        return result;
    }

    public boolean isFailure(){
        return result == LoginResult.FAILURE;
    }

    @Override
    public String toString() {
        return username + " from " + ip + ": " + result;
    }
}
