package pattern.proxy;

public class DbConnectorProxy implements DbConnector{

    private DbConnectorImpl dbConnector;
    private String dbNaming;
    private static final String BASE_URL = "localhost:3306/";

    public DbConnectorProxy(String dbNaming) {
        this.dbNaming = dbNaming;
    }

    @Override
    public void connect() {
        System.out.println("Proxy подключение");
        System.out.println("Путь подключения: "+BASE_URL+dbNaming);
        dbConnector = new DbConnectorImpl(dbNaming);
        dbConnector.connect();

    }
}
