package db;

public class TestConnection {
    public static void main(String[] args) {
        try {
            if (DBConnection.getConnection() != null) {
                System.out.println("Connected Successfully!");
            } else {
                System.out.println("Failed to connect.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
