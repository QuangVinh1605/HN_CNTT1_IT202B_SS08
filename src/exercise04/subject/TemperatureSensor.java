package exercise04.subject;

import exercise04.observer.Observer;

import java.util.ArrayList;
import java.util.List;

public class TemperatureSensor implements Subject {

    private List<Observer> observers = new ArrayList<>();
    private int temperature;

    @Override
    public void attach(Observer o) {
        observers.add(o);
        System.out.println("Thiết bị đã đăng ký!");
    }

    @Override
    public void detach(Observer o) {
        observers.remove(o);
        System.out.println("Thiết bị đã hủy đăng ký!");
    }

    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(temperature);
        }
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        System.out.println("\n🌡️ Cảm biến: Nhiệt độ = " + temperature);
        notifyObservers();
    }
}