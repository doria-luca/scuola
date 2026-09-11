package PokemonItemProject.Exceptions;

public class StackFullException extends Exception {
    public StackFullException() {
    }

    public StackFullException(String message) {
        super(message);
    }
}
