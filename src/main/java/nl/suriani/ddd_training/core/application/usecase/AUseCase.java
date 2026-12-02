package nl.suriani.ddd_training.core.application.usecase;

import nl.suriani.ddd_training.core.application.command.ACommand;

public class AUseCase {
    public void execute(ACommand command) {
        /*
            Without domain events:
            1. fetch the aggregate from the repository
            2. check if the command is valid for the aggregate (stop on fail)
            3. update the aggregate with the command
            4. save the aggregate back to the repository
            5. perform any other side effects that are needed, like sending an email

            @With domain events:
            1. fetch the aggregate from the repository
            2. check if the command is valid for the aggregate (stop on fail)
            3. update the aggregate with the command
            4. create and publish domain event(s) with the command

            (in this case, an event handler will listen to the domain event and save the aggregate back to the repository,
            as well as perform any other side effects that are needed, like sending an email)
         */
    }
}
