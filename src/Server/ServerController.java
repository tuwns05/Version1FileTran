package Server;

import Client.FileMessage;

import java.util.*;
import java.io.*;


public class ServerController implements Observer {

    @Override
    public void update(Observable o, Object arg) {

        OriginatorMessage om = (OriginatorMessage) arg;
        ConnectionToClient client = om.getOriginator();
        Object msg = om.getMessage();

        try {

            // Nếu client gửi file
            if (msg instanceof FileMessage) {

                FileMessage fileMsg = (FileMessage) msg;

                // Lưu file vào thư mục server
                FileOutputStream fos = new FileOutputStream("server_" + fileMsg.getFileName());
                fos.write(fileMsg.getData());
                fos.close();

                System.out.println("File saved: " + fileMsg.getFileName());

                client.sendToClient("Upload successful!");
            }

            // Nếu client yêu cầu tải file
            else if (msg instanceof String) {

                String command = (String) msg;

                if (command.startsWith("DOWNLOAD ")) {

                    String fileName = command.substring(9);

                    File file = new File("server_" + fileName);

                    if (file.exists()) {

                        FileInputStream fis = new FileInputStream(file);
                        byte[] data = fis.readAllBytes();
                        fis.close();

                        FileMessage fileMsg = new FileMessage(fileName, data);

                        client.sendToClient(fileMsg);
                    }
                    else {
                        client.sendToClient("File not found!");
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
