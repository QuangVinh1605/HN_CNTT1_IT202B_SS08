package exercise01.device;

public class Light implements Device {
    @Override
    public void turnOff() {
        System.out.println("Đèn: Tắt.");
    }

    @Override
    public void turnOn() {
        System.out.println("Đèn: Bật sáng.");
    }

}
