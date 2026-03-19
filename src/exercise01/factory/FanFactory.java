package exercise01.factory;

import exercise01.device.Device;
import exercise01.device.Fan;

public class FanFactory extends DeviceFactory {
    @Override
    public Device creatDevice() {
        System.out.println("FanFactory: Đã tạo quạt mới.");
        return new Fan();
    }
}
