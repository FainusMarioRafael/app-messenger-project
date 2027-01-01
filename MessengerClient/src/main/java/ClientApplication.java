import java.io.IOException;

public class ClientApplication {
    private static final String DEFAULT_HOST = "127.0.0.1"; //localhost
    private static final int DEFAULT_PORT = 1225;

    public static void main(String[] args) {
        String host = DEFAULT_HOST;
        int port = DEFAULT_PORT;

        if(args.length > 0 && !args[0].isBlank()){
            host = args[0].trim();
        }

        if(args.length > 1 && !args[1].isBlank()){
            try {
                port = Integer.parseInt(args[0].trim());
            } catch (NumberFormatException e) {
                System.out.println("Port format invalid. Try again with a numeric value between 1024 and 65535");
            }
        }

        MessengerClient client = new MessengerClient(host, port);
        try{
            client.openConnection();
        } catch (IOException ignored) {
        }
    }
}
