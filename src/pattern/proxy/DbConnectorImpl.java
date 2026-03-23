package pattern.proxy;

public class DbConnectorImpl implements DbConnector{

    private String dbNaming;

    public DbConnectorImpl(String dbNaming) {
        this.dbNaming = dbNaming;
    }

    @Override
    public void connect() {
        System.out.printf("Подключено к бд: %s",dbNaming);
    }

    public String getDbNaming() {
        return dbNaming;
    }
}
