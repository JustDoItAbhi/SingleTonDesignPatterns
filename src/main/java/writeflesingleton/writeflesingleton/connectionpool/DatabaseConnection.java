package writeflesingleton.writeflesingleton.connectionpool;


public class DatabaseConnection {
    private boolean isOpen;

    public DatabaseConnection() {
        this.isOpen = false;
    }
    public void open() {
        if (!isOpen) {
            // Logic to open the connection
            isOpen = true;
            System.out.println("Database connection opened.");
        }
    }
    public void close() {
        if (isOpen) {
            // Logic to close the connection
            isOpen = false;
            System.out.println("Database connection closed.");
        }
    }
    public boolean isOpen() {
        return isOpen;
    }
}
