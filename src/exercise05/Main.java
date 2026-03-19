package exercise05;

import exercise01.device.AirConditioner;
import exercise01.device.Fan;
import exercise01.device.Light;
import exercise03.command.Command;
import exercise03.command.LightOffCommand;
import exercise04.subject.TemperatureSensor;
import exercise05.command.ACSetTempCommand;
import exercise05.command.FanLowCommand;
import exercise05.command.SleepModeCommand;
import exercise05.observer_impl.ACObserver;
import exercise05.observer_impl.FanObserver;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Devices
        Light light = new Light();
        AirConditioner ac = new AirConditioner();
        Fan fan = new Fan();

        // Commands
        Command lightCmd = new LightOffCommand(light);
        Command acCmd = new ACSetTempCommand(ac);
        Command fanCmd = new FanLowCommand(fan);

        Command sleepMode = new SleepModeCommand(
                Arrays.asList(lightCmd, acCmd, fanCmd)
        );

        // Observer
        TemperatureSensor sensor = new TemperatureSensor();
        sensor.attach(new FanObserver(fan));
        sensor.attach(new ACObserver(ac));

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Kích hoạt chế độ ngủ");
            System.out.println("2. Thay đổi nhiệt độ");
            System.out.println("0. Thoát");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sleepMode.execute();
                    break;

                case 2:
                    System.out.print("Nhập nhiệt độ: ");
                    int t = sc.nextInt();
                    sensor.setTemperature(t);
                    break;

                case 0:
                    return;
            }
        }
    }
}