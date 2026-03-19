package exercise01.factory;


import exercise01.device.AirConditioner;
import exercise01.device.Device;

public class AirConditionerFactory extends DeviceFactory {
    public Device creatDevice() {
        System.out.println("AirConditionerFactory: Đã tạo điều hòa mới.");
        return new AirConditioner();
    }
}