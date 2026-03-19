package exercise05.command;

import exercise01.device.AirConditioner;
import exercise03.command.Command;

public class ACSetTempCommand implements Command {

    private AirConditioner ac;

    public ACSetTempCommand(AirConditioner ac) {
        this.ac = ac;
    }

    @Override
    public void execute() {
        System.out.println("SleepMode: Điều hòa set 28°C");
        ac.setTemperature(28);
    }

    @Override
    public void undo() {

    }
}