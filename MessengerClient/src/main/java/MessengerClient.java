import ocsf.client.AbstractClient;

import java.io.IOException;

public class MessengerClient extends AbstractClient {

    public MessengerClient(String host, int port){
        super(host, port);
    }

    public void sendMessage(String msg) throws IOException {
        sendToServer(msg);
    }

    @Override
    protected void handleMessageFromServer(Object msg) {
        System.out.println("Message received: " + msg.toString());
    }

    @Override
    protected void connectionClosed() {
        System.out.println("Client has been disconnected");
    }

    @Override
    protected void connectionException(Exception exception) {
        System.out.println("Connection exception raised: " + exception.toString());
    }

    @Override
    protected void connectionEstablished() {
        System.out.println("Client has been connected");
    }
}
