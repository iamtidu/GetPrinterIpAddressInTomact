// import java.io.IOException;
// import java.util.logging.*;
// import javax.servlet.*;
// import javax.servlet.http.*;

// public class PrinterServlet extends HttpServlet {

//     private static final Logger logger = Logger.getLogger("PrinterLogger");

//     @Override
//     protected void doGet(HttpServletRequest req, HttpServletResponse resp)
//             throws ServletException, IOException {

//         // Read headers from NGINX
//         String realIP = req.getHeader("X-Real-IP");
//         String forwardedIP = req.getHeader("X-Forwarded-For");
//         String printerIP = req.getHeader("X-Printer-IP");

//         // Log to Tomcat catalina log
//         logger.info("===== Printer Log Entry =====");
//         logger.info("Client Real IP: " + realIP);
//         logger.info("Forwarded IP: " + forwardedIP);
//         logger.info("Printer IP from NGINX: " + printerIP);
//         logger.info("==============================");

//         // Response to client
//         resp.setContentType("text/plain");
//         resp.getWriter().println("Printer IP saved in Tomcat log.");
//     }
// }

// import javax.servlet.http.*;
// import javax.servlet.*;
// import java.io.*;
// import java.util.logging.*;

// public class PrinterServlet extends HttpServlet {

//     private static final Logger logger = Logger.getLogger("PrinterLogger");

//     @Override
//     public void init() throws ServletException {
//         try {
//             File logDir = new File("C:/apache-tomcat-9.0.113/logs");
//             if (!logDir.exists()) logDir.mkdirs();

//             FileHandler fh = new FileHandler(
//                 "C:/apache-tomcat-9.0.113/logs/printer-ip.log", true
//             );
//             fh.setFormatter(new SimpleFormatter());
//             logger.addHandler(fh);
//             logger.setUseParentHandlers(true);

//             System.out.println("PrinterServlet initialized");

//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//     }

//     @Override
//     protected void doGet(HttpServletRequest req, HttpServletResponse resp)
//             throws IOException {

//         String printerIP = req.getHeader("X-Printer-IP");
//         if (printerIP == null) printerIP = "NOT_RECEIVED";

//         // PRINT IN TERMINAL
//         System.out.println("Printer IP received: " + printerIP);

//         // SAVE IN FILE
//         logger.info("Printer IP received: " + printerIP);

//         resp.setContentType("text/plain");
//         resp.getWriter().println("Printer IP logged: " + printerIP);
//     }
// }


import javax.servlet.http.*;
import javax.servlet.*;
import java.io.*;
import java.util.logging.*;

public class PrinterServlet extends HttpServlet {

    private static final Logger logger =
            Logger.getLogger(PrinterServlet.class.getName());

    @Override
    public void init() throws ServletException {

        try {
            // Use Tomcat log directory safely
            String tomcatBase = System.getProperty("catalina.base");
            File logFile = new File(tomcatBase + "/logs/printer-ip.log");

            FileHandler handler = new FileHandler(
                    logFile.getAbsolutePath(), true);

            handler.setFormatter(new SimpleFormatter());

            logger.addHandler(handler);

            // Prevent duplicate logs in catalina.out
            logger.setUseParentHandlers(false);

            System.out.println("PrinterServlet initialized");
            System.out.println("Logging to: " + logFile.getAbsolutePath());

        } catch (IOException e) {
            throw new ServletException("Logger init failed", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        // Read printer IP header
        String printerIP = req.getHeader("X-Printer-IP");

        if (printerIP == null || printerIP.isEmpty()) {
            printerIP = "NOT_RECEIVED";
        }

        // Debug: client IP
        String clientIP = req.getRemoteAddr();

        // PRINT IN TOMCAT TERMINAL
        System.out.println("Client IP  : " + clientIP);
        System.out.println("Printer IP : " + printerIP);

        // SAVE IN FILE
        // logger.info("Client IP  : " + clientIP);
        // logger.info("Printer IP : " + printerIP);

        logger.info("Client IP  : " + clientIP + "\nPrinter IP : " + printerIP);


        resp.setContentType("text/plain");
        resp.getWriter().println("Printer IP logged: " + printerIP);
    }
}
