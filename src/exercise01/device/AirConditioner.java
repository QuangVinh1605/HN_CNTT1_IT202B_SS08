package exercise01.device;

public class AirConditioner implements Device {
    private int temperature = 25;

    @Override
    public void turnOff() {
        System.out.println("Điều hoà: Làm lạnh.");
    }

    @Override
    public void turnOn() {
        System.out.println("Điều hoà: Tắt.");
    }

    public void setTemperature(int temp) {
        System.out.println("FACADE: Điều hòa set " + temp + "°C");
    }

    public int getTemperature() {
        return temperature;
    }
}
