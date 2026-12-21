package nl.suriani.ddd_training.core.application.exception;

public class CannotEnrollStudent extends RuntimeException {
    public CannotEnrollStudent(String message) {
        super(message);
    }
}
