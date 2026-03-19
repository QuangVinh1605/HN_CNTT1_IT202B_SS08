package exercise01;

import exercise01.connection.HardwareConnection;
import exercise01.device.Device;
import exercise01.factory.AirConditionerFactory;
import exercise01.factory.DeviceFactory;
import exercise01.factory.FanFactory;
import exercise01.factory.LightFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Device> devices = new ArrayList<>();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Kết nối phần cứng");
            System.out.println("2. Tạo thiết bị");
            System.out.println("3. Bật thiết bị");
            System.out.println("4. Tắt thiết bị");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    HardwareConnection.getInstance();
                    break;

                case 2:
                    System.out.println("1. Đèn | 2. Quạt | 3. Điều hòa");
                    int type = sc.nextInt();

                    DeviceFactory factory = null;

                    if (type == 1) factory = new LightFactory();
                    else if (type == 2) factory = new FanFactory();
                    else if (type == 3) factory = new AirConditionerFactory();

                    if (factory != null) {
                        devices.add(factory.creatDevice());
                    }
                    break;

                case 3:
                    for (int i = 0; i < devices.size(); i++) {
                        System.out.println((i + 1) + ". Device " + (i + 1));
                    }
                    int on = sc.nextInt() - 1;
                    devices.get(on).turnOn();
                    break;

                case 4:
                    for (int i = 0; i < devices.size(); i++) {
                        System.out.println((i + 1) + ". Device " + (i + 1));
                    }
                    int off = sc.nextInt() - 1;
                    devices.get(off).turnOff();
                    break;

                case 5:
                    return;
            }
        }
    }
}
