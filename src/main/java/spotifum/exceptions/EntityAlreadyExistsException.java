package spotifum.exceptions;

public class EntityAlreadyExistsException extends RuntimeException{
    public EntityAlreadyExistsException(){ super();}

    public EntityAlreadyExistsException(String exception){ super(exception);}
}
