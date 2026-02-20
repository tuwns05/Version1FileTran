package Version1;

import Server.FileServer;

public class ServerMain {

    public static void main(String[] args) {

        try {
            FileServer server = new FileServer(5555);
            server.listen();

            System.out.println("Server is running on port 5555...");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}