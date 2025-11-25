package PropertyFiles;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

import org.testng.annotations.Test;

public class Restful_Get__properties {


	@Test
	public String Restful_Get(String k) throws Exception {
		
		FileInputStream f=new FileInputStream("D:\\QSP_Workspace\\API\\PropertiesFiles\\RestfullData.properties");
		Properties p=new Properties();
		p.load(f);
		String url=p.getProperty(k);
		return url;
	}
}
