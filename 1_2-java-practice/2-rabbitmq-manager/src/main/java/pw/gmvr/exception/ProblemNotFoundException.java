package pw.gmvr.exception;

public class ProblemNotFoundException extends Exception {
    public ProblemNotFoundException() {
        super("Не удалось найти проблему с таким id");
    }
}

