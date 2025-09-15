package config;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Properties;

public class PropertiesFile {
	static Properties prop = new Properties();
	static String path = System.getProperty("user.dir"); // project root directory
    public static void main(String[] args) throws IOException {
        getProperties();
        setProperties();
    }

    public static void getProperties() throws IOException {
        try {
            
            
            InputStream input = new FileInputStream(path +"/src/test/java/config/config.properties");
            prop.load(input);

            String browser = prop.getProperty("browser");
            System.out.println("Browser from config file: " + browser);

        } catch (FileNotFoundException e) {
            System.out.println("Config file not found. Please check the path!");
            e.printStackTrace();
        }
    }
    public static void setProperties() throws IOException {
    	try {
			OutputStream output = new FileOutputStream(path +"/src/test/java/config/config.properties");
			prop.setProperty("browser", "chrome");
			prop.store(output, null);
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
}
