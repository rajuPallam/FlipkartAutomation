package features;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Properties;

public class sqlData {

	public ArrayList<String>  DataSql () {
		
		ArrayList <String> dataBase=new ArrayList<>();
		
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url=("jdbc:mysql://localhost:3306/raju");
		Properties pp = new Properties ();
		FileInputStream fs=new FileInputStream("C:\\Users\\venu8\\eclipse-workspace\\Project\\src\\main\\java\\features\\HardCode.properties");
		pp.load(fs);
		String Username=pp.getProperty("Username");
		String Password=pp.getProperty("Password");
		Connection con = DriverManager.getConnection(url,Username,Password);

		Statement stmt = con.createStatement();
		ResultSet rs =  stmt.executeQuery("select * from raju");
		while(rs.next()) {
			dataBase.add(rs.getString("name"));
		}
		
		}catch (Exception e) {}
		return dataBase;
	}

}

