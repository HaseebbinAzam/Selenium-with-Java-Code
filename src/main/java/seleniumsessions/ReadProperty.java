package seleniumsessions;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ReadProperty {
	
	private static String CONFIG_FILE = "./src/main/java/config/config.properties";
	private Properties prop;

	public Properties initProp() {	
		
		try {
			FileInputStream ip = new FileInputStream(CONFIG_FILE); //makes connection to the file
			prop = new Properties(); //Creates an empty property list with no default values.
			prop.load(ip); //Reads a property list (key and element pairs) from the inputbyte stream
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
		return prop;
	}

}
