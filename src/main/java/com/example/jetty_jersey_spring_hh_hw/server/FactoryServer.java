//package com.example.jetty_jersey_spring_hh_hw.server;
//
//import com.example.jetty_jersey_spring_hh_hw.config.JerseyConfig;
//import org.eclipse.jetty.ee10.servlet.ServletContextHandler;
//import org.eclipse.jetty.ee10.servlet.ServletHolder;
//import org.eclipse.jetty.server.Server;
//import org.eclipse.jetty.server.ServerConnector;
//import org.eclipse.jetty.util.thread.QueuedThreadPool;
//import org.glassfish.jersey.servlet.ServletContainer;
//
//public class FactoryServer extends Server {
//    private final int port;
//
//    public FactoryServer(int port) {
//        this.port = port;
//    }
//    public Server createServer(){
//        Server server = new Server(createThreadPool());
//        server.addConnector(createConnector(server));
//        server.setHandler(createContextHandler());
//        return server;
//    }
//
//    private QueuedThreadPool createThreadPool(){
//        QueuedThreadPool threadPool = new QueuedThreadPool();
//        threadPool.setMaxThreads(100);
//        threadPool.setMinThreads(10);
//        return threadPool;
//    }
//
//    private ServerConnector createConnector(Server server){
//        ServerConnector serverConnector = new ServerConnector(server);
//        serverConnector.setPort(port);
//        serverConnector.setIdleTimeout(30000);
//        return serverConnector;
//    }
//
//    private ServletContextHandler createContext() {
//        ServletContextHandler context = new ServletContextHandler();
//        context.setContextPath("/");                          // шаг 1
//        context.addServlet(createServletHolder(), "/*");      // шаг 2
//        return context;
//    }
//
//    private ServletHolder createServletHolder() {
//        ServletContainer container = new ServletContainer(new JerseyConfig());
//        return new ServletHolder(container);
//    }
//}
