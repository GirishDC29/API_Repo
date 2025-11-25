package PropertyFiles;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import javax.tools.FileObject;

import org.testng.annotations.Test;

public class Get_properties {
	@Test
	public String Get(String k) throws IOException {
		FileInputStream t=new FileInputStream("D:\\QSP_Workspace\\API\\PropertiesFiles\\data.properties");
		Properties p=new Properties();
		p.load(t); // we have to call load() before utilizing data
		String url=p.getProperty(k);
		return url;
	}
	
	@Test
	public void set() throws IOException {
		
		FileOutputStream t=new FileOutputStream("D:\\QSP_Workspace\\API\\PropertiesFiles\\Store.properties",true); 
		// value should be overwritten we use true or to store multiple values for same key we use ,true
		
		Properties p=new Properties();
		p.setProperty("Fav_DC_Hero", "SuperMan");
		p.setProperty("Fav_Marvel_Hero", "SpiderMan");
		p.store(t, "Fav"); // we have call store()) after storing data
	}


}
