package PokemonItemProject.Exceptions;

public class NotSupportedMoveException extends Exception {
    public NotSupportedMoveException() {
    }

    public NotSupportedMoveException(String message) {
        super(message);
    }
}
