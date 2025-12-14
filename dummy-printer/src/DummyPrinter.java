// import java.io.*;
// import java.net.*;
// import java.util.Properties;

// public class DummyPrinter {
//     public static void main(String[] args) {
//         try {
//             Properties p = new Properties();
//             p.load(new FileInputStream("printer.properties"));

//             String name = p.getProperty("printer.name");
//             String ip = p.getProperty("printer.ip");

//             System.out.println("Dummy Printer Started");
//             System.out.println("Name: " + name);
//             System.out.println("IP: " + ip);

//             ServerSocket server = new ServerSocket(9090);
//             System.out.println("Dummy Printer HTTP Active on Port 9090");

//             while (true) {
//                 Socket s = server.accept();

//                 PrintWriter out = new PrintWriter(s.getOutputStream(), true);
//                 out.println("HTTP/1.1 200 OK");
//                 out.println("Content-Type: text/plain");
//                 out.println();
//                 out.println("Dummy Printer Running");
//                 out.println("Printer Name: " + name);
//                 out.println("Printer IP: " + ip);
//                 out.close();
//                 s.close();
//             }

//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//     }
// }

import java.io.*;
import java.net.*;
import java.util.Properties;
import java.time.LocalDateTime;

public class DummyPrinter {

    public static void main(String[] args) {

        try {
            Properties p = new Properties();
            p.load(new FileInputStream("printer.properties"));

            String name = p.getProperty("printer.name");
            String ip   = p.getProperty("printer.ip");

            System.out.println("=================================");
            System.out.println("Dummy Printer Started");
            System.out.println("Printer Name : " + name);
            System.out.println("Printer IP   : " + ip);
            System.out.println("Started At   : " + LocalDateTime.now());
            System.out.println("=================================");

            ServerSocket server = new ServerSocket(9090);
            System.out.println("Dummy Printer HTTP listening on port 9090\n");

            while (true) {
                Socket s = server.accept();

                // Read request (important)
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(s.getInputStream()));
                while (true) {
                    String line = in.readLine();
                    if (line == null || line.isEmpty()) break;
                }

                PrintWriter out = new PrintWriter(
                        new OutputStreamWriter(s.getOutputStream()), true);

                // out.print("HTTP/1.1 200 OK\r\n");
                // out.print("Content-Type: text/plain\r\n");
                // out.print("\r\n");
                out.print("HTTP/1.1 200 OK\r\n");
                out.print("Content-Type: text/plain\r\n");
                out.print("X-Printer-IP: " + ip + "\r\n");
                out.print("\r\n");


                out.println("Dummy Printer Running");
                out.println("Printer Name: " + name);
                out.println("Printer IP  : " + ip);
                out.println("Time        : " + LocalDateTime.now());

                out.flush();
                s.close();

                System.out.println("Request served at " + LocalDateTime.now());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
