package com.tp;

import java.io.IOException;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class App extends HttpServlet {

    // Mot de passe en dur
    private static final String DB_PASSWORD = "admin123";

    // Injection SQL
    public ResultSet findUser(String name) throws Exception {
        Connection c = DriverManager.getConnection("jdbc:mysql://localhost/db", "root", DB_PASSWORD);
        Statement s = c.createStatement();
        return s.executeQuery("SELECT * FROM users WHERE name = '" + name + "'");
    }

    // XSS
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String q = req.getParameter("q");
        resp.getWriter().println("<html>Resultat : " + q + "</html>");
    }

    // Injection de commande
    public void ping(String host) throws IOException {
        Runtime.getRuntime().exec("ping " + host);
    }

    // Hash faible
    public byte[] hash(String pwd) throws Exception {
        return MessageDigest.getInstance("MD5").digest(pwd.getBytes());
    }

    public static void main(String[] args) {
        System.out.println("Hello CI/CD");
    }
}
