package pw.gmvr.exception;

public class UserAlreadyExistException extends Exception {
    public UserAlreadyExistException(String login) {
        super("Логин " + login + " занят");
    }
}
