package nl.suriani.ddd_training.core.application.command;

public record ACommand(String id, String correlationId /* and any other fields are needed for this operation*/) {
}
