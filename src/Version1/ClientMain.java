package Version1;

import Client.FileClient;

public class ClientMain {

    public static void main(String[] args) {

        try {
            FileClient client = new FileClient("localhost", 5555);

            System.out.println("Connected to server!");

            // Test upload
            client.uploadFile("C:\\Users\\FPTSHOP\\OneDrive\\Documents\\test.txt");

            // Test download
            client.downloadFile("test.txt");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}