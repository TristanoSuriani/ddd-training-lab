package nl.suriani.ddd_training.core.domain.exception;

public class CannotChangeState extends RuntimeException {
    public CannotChangeState(String message) {
        super(message);
    }
}
