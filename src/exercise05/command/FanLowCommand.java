package exercise05.command;

import exercise03.command.Command;
import exercise04.observer.Fan;

public class FanLowCommand implements Command {

    private Fan fan;

    public FanLowCommand(Fan fan) {
        this.fan = fan;
    }

    public FanLowCommand(exercise01.device.Fan fan) {
    }

    @Override
    public void execute() {
        System.out.println("SleepMode: Quạt tốc độ thấp");
        fan.setLow();
    }

    @Override
    public void undo() {

    }
}