package exercise05.observer_impl;

import exercise04.observer.Fan;
import exercise04.observer.Observer;

public class FanObserver implements Observer {

    private Fan fan;

    public FanObserver(Fan fan) {
        this.fan = fan;
    }

    public FanObserver(exercise01.device.Fan fan) {
    }

    @Override
    public void update(int temperature) {
        if (temperature > 30) {
            System.out.println("Quạt: Nhiệt độ cao, chạy tốc độ mạnh");
            fan.setHigh();
        }
    }
}