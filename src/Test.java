import pattern.adapter.Computer;
import pattern.adapter.MemoryCard;
import pattern.adapter.UsbAdapter;
import pattern.factory.CoffeeMachine;
import pattern.factory.CoffeeType;
import pattern.proxy.DbConnector;
import pattern.proxy.DbConnectorProxy;
import pattern.singleton.LoggerSingleton;

public class Test {
    public static void testSingleton() {
        LoggerSingleton logger = LoggerSingleton.classLogg(new Object(), "my info");
        logger.printLogs();
    }

    public static void testFactory() {
        CoffeeMachine.chooseCoffee(CoffeeType.ESPRESSO);
    }

    public static void testAdapter() {
        Computer computer = new Computer();
        MemoryCard memoryCard = new MemoryCard();
        UsbAdapter usbAdapter = new UsbAdapter(memoryCard);
        computer.connect(usbAdapter);
    }

    public static void testProxy(){
        DbConnector dbConnector = new DbConnectorProxy("my_db");
        dbConnector.connect();
    }
}
