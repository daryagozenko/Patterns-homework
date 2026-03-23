package pattern.adapter;

public class Computer {
    public void connect(USBInterface usb){
        System.out.println("Устройство подключено");
        usb.read();
    }
}
