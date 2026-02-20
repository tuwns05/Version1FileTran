package Client;

import java.io.*;

public class FileClient extends AbstractClient {

    public FileClient(String host, int port) throws IOException {
        super(host, port);
        openConnection();
    }

    @Override
    protected void handleMessageFromServer(Object msg) {

        try {

            if (msg instanceof FileMessage) {

                FileMessage fileMsg = (FileMessage) msg;

                FileOutputStream fos = new FileOutputStream("client_" + fileMsg.getFileName());
                fos.write(fileMsg.getData());
                fos.close();

                System.out.println("File downloaded successfully!");
            }
            else {
                System.out.println("Server: " + msg);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Gửi file lên server
    public void uploadFile(String filePath) throws IOException {

        File file = new File(filePath);
        FileInputStream fis = new FileInputStream(file);
        byte[] data = fis.readAllBytes();
        fis.close();

        FileMessage fileMsg = new FileMessage(file.getName(), data);

        sendToServer(fileMsg);
    }

    // Yêu cầu download
    public void downloadFile(String fileName) throws IOException {
        sendToServer("DOWNLOAD " + fileName);
    }
}
