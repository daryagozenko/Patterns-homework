package pattern.adapter;

public class UsbAdapter implements USBInterface{
    private MemoryCard memoryCard;

    public UsbAdapter(MemoryCard memoryCard) {
        this.memoryCard = memoryCard;
    }

    @Override
    public void read() {
        memoryCard.info();
    }
}
