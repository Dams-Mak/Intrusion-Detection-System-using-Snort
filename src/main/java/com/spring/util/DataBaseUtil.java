package com.spring.util;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DataBaseUtil {
	public static final String DRIVER =  "oracle.jdbc.driver.OracleDriver";
	public static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
	public static final String PASS = "Daminee"; //username
	public static final String USER = "system";//password

	public static Connection getConnection() throws ClassNotFoundException,
			SQLException {
		Class.forName(DRIVER);
		return DriverManager.getConnection(URL, USER, PASS);
	}

	public static void closeConnection(Connection connection)
			throws SQLException {
		connection.close();
	}

	public static void closeStatement(PreparedStatement preparedStatement)
			throws SQLException {
		preparedStatement.close();
	}
	
	public static String getMd5String(String str){
		 try {
	            MessageDigest md = MessageDigest.getInstance("MD5");
	            byte[] messageDigest = md.digest(str.getBytes());
	            BigInteger number = new BigInteger(1, messageDigest);
	            String hashtext = number.toString(16);
	            // Now we need to zero pad it if you actually want the full 32 chars.
	            while (hashtext.length() < 32) {
	                hashtext = "0" + hashtext;
	            }
	            return hashtext;
	        }
	        catch (NoSuchAlgorithmException e) {
	            throw new RuntimeException(e);
	        }
	}
}
