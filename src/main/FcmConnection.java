package main;

import java.sql.*;
import java.util.logging.Logger;

public class FcmConnection {
	private static final String accessDBURLPrefix = "jdbc:ucanaccess://";
	private static final String accessDBURLSuffix = "";
	private static Logger logger = Logger.getLogger("main.FcmConnection");
	static {
		try {
			Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
		} catch(ClassNotFoundException e) {
			logger.info("UcanaccessDriver not found!");
		}
	}

	public static java.sql.Connection getAccessDBConnection(String filename) throws SQLException {
		filename = filename.replace('\\', '/').trim();
		String databaseURL = accessDBURLPrefix + filename + accessDBURLSuffix;
		logger.info("Stringa di connessione: "+databaseURL);
		return DriverManager.getConnection(databaseURL, "", "");
	}  
}