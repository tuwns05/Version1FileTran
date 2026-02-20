package Server;


import java.io.*;
import java.util.*;

public class FileServer extends ObservableOriginatorServer {

    public FileServer(int port) {
        super(port);
        this.addObserver(new ServerController());
    }
}
