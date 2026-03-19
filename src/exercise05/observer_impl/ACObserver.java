package exercise05.observer_impl;

import exercise01.device.AirConditioner;
import exercise04.observer.Observer;

public class ACObserver implements Observer {

    private AirConditioner ac;

    public ACObserver(AirConditioner ac) {
        this.ac = ac;
    }

    @Override
    public void update(int temperature) {
        System.out.println("Điều hòa: Nhiệt độ = 28 (giữ nguyên)");
    }
}