package exercise01.device;

public class Fan implements Device {
    @Override
    public void turnOn() {
        System.out.println("Quạt: quay.");
    }

    @Override
    public void turnOff() {
        System.out.println("Quạy: Dừng.");
    }

    public void lowSpeed() {
        System.out.println("FACADE: Quạt chạy tốc độ thấp");
    }
}
