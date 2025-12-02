package writeflesingleton.writeflesingleton.connectionpool;

import java.util.List;
import java.util.ArrayList;


public class ConnectionPoolImpl implements ConnectionPool {
    private static ConnectionPoolImpl instance;
    private List<DatabaseConnection> connections;
    private List<Boolean> connectionUsage;
    private int maxConnections;

    private ConnectionPoolImpl(int maxConnections){
        this.maxConnections = maxConnections;
        connections = new ArrayList<>(maxConnections);
        connectionUsage = new ArrayList<>(maxConnections);
        initializePool();
    }
    @Override
    public void initializePool() {
        for (int i = 0; i < maxConnections; i++) {
            connections.add(new DatabaseConnection());
            connectionUsage.add(false); // false indicates the connection is available
        }
    }
    public static  ConnectionPoolImpl getInstance(int maxConnection){
        if(instance==null){
            synchronized (ConnectionPoolImpl.class){
                if(instance==null){
                    instance=new ConnectionPoolImpl(maxConnection);
                }
            }
        }
        return instance;
    }

    @Override
    public synchronized DatabaseConnection getConnection() {
        for (int i = 0; i < connectionUsage.size(); i++) {
            if (!connectionUsage.get(i)) {
                connectionUsage.set(i, true);
                DatabaseConnection connection = connections.get(i);
                connection.open();
                return connection;
            }
        }
        return null;
    }

    @Override
    public synchronized void releaseConnection(DatabaseConnection connection) {
        int index = connections.indexOf(connection);
        if (index != -1 && connectionUsage.get(index)) {
            connection.close();
            connectionUsage.set(index, false);
        }
    }

    @Override
    public synchronized int getAvailableConnectionsCount() {
        int count = 0;
        for (Boolean usage : connectionUsage) {
            if (!usage) {
                count++;
            }
        }
        return count;
    }

    @Override
    public int getTotalConnectionsCount() {
        return connections.size();
    }
    public static synchronized void resetInstance(){
        instance=null;
    }
}
