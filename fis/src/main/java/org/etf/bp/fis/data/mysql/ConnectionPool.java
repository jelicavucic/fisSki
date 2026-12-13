package org.etf.bp.fis.data.mysql;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.*;

public class ConnectionPool {
    private static ConnectionPool instance;
    private List<Connection> connections;
    private String jdbcURL, username, password;
    private int maxConnections;

    private ConnectionPool(){
        try{
            Properties props = new Properties();
            InputStream is = getClass().getResourceAsStream("ConnectionPool.properties");
            props.load(is);
            jdbcURL = props.getProperty("jdbcURL");
            username = props.getProperty("username");
            password = props.getProperty("password");
            maxConnections = Integer.parseInt(props.getProperty("maxConnections"));
            int preconnect = Integer.parseInt(props.getProperty("preconnectCount"));
            Class.forName("com.mysql.cj.jdbc.Driver");
            connections = new ArrayList<>();
            for(int i = 0; i < preconnect; i++)
                connections.add(DriverManager.getConnection(jdbcURL, username, password));
        } catch(IOException | SQLException | ClassNotFoundException e){
            throw new RuntimeException("Greska pri inicijalizaciji connecion pool-a", e);
        }
    }

    public static synchronized ConnectionPool getInstance(){
        if(instance == null) instance = new ConnectionPool();
        return instance;
    }

    public synchronized Connection getConnection() throws SQLException{
        if(!connections.isEmpty()) return connections.remove(connections.size() - 1);
        return DriverManager.getConnection(jdbcURL, username, password);
    }

    public synchronized void releaseConnection(Connection conn){
        if(conn != null && connections.size() < maxConnections) connections.add(conn);
        else try{
            if(conn != null)
                conn.close();
        } catch(SQLException e){
            e.printStackTrace();
        }
    }
}
