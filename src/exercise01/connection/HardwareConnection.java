package exercise01.connection;

public class HardwareConnection {
    private static HardwareConnection instance;

    private HardwareConnection(){
        System.out.println("HardwareConnection: đã kết nối phần cứng.");
    }

    public static HardwareConnection getInstance(){
        if(instance == null){
            instance = new HardwareConnection();
        }
        return instance;
    }

    public  void disconnet(){
        System.out.println("HardwareConnection: ngắt kết nối.");
    }
}
