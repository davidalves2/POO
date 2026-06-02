package spotifum.exceptions;

public class ExistingEntityException extends RuntimeException {
    public ExistingEntityException() {super();}

    public ExistingEntityException(String message) {super(message);}
}
