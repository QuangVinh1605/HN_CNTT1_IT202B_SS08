package exercise01.factory;

import exercise01.device.Device;
import exercise01.device.Light;

public class LightFactory extends DeviceFactory {
    @Override
    public Device creatDevice(){
        System.out.println("LightFActory: Đã tạo đèn mới.");
        return new Light();
    }
}
