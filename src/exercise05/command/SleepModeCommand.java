package exercise05.command;

import exercise03.command.Command;

import java.util.List;

public class SleepModeCommand implements Command {

    private List<Command> commands;

    public SleepModeCommand(List<Command> commands) {
        this.commands = commands;
    }

    @Override
    public void execute() {
        for (Command cmd : commands) {
            cmd.execute();
        }
    }

    @Override
    public void undo() {

    }
}