package exercise03;

import exercise01.device.*;
import exercise03.command.*;
import exercise03.remote.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Light light = new Light();
        Fan fan = new Fan();
        AirConditioner ac = new AirConditioner();

        RemoteControl remote = new RemoteControl();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Gán command");
            System.out.println("2. Nhấn nút");
            System.out.println("3. Undo");
            System.out.println("4. Thoát");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Chọn slot:");
                    int slot = sc.nextInt();

                    System.out.println("""
                    1.Light ON 
                    2.Light OFF 
                    3.Fan ON 
                    4.Fan OFF 
                    5.AC set temp
                    """);
                    int type = sc.nextInt();

                    Command cmd = null;

                    switch (type) {
                        case 1: cmd = new LightOnCommand(light); break;
                        case 2: cmd = new LightOffCommand(light); break;
                        case 3: cmd = new FanOnCommand(fan); break;
                        case 4: cmd = new FanOffCommand(fan); break;
                        case 5:
                            System.out.print("Nhập nhiệt độ: ");
                            int temp = sc.nextInt();
                            cmd = new ACSetTemperatureCommand(ac, temp);
                            break;
                    }

                    if (cmd != null) {
                        remote.setCommand(slot, cmd);
                    }
                    break;

                case 2:
                    System.out.print("Nhấn slot: ");
                    int s = sc.nextInt();
                    remote.pressButton(s);
                    break;

                case 3:
                    remote.pressUndo();
                    break;

                case 4:
                    return;
            }
        }
    }
}