package DataDrivenTesting;

import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class readingDataFromJSONfile {

	public static void main(String[] args) throws IOException, ParseException {
		ChromeOptions settings = new ChromeOptions(); 
		Map<String, Object> prefs = new HashMap<>(); 
		prefs.put("profile.password_manager_leak_detection", false); 
		settings.setExperimentalOption("prefs", prefs);
		
		//1.creating object for file
		FileReader file=new FileReader("./src\\test\\resources\\ninja.json");
		//2.convert file to java object
		JSONParser p=new JSONParser();
		Object javaObj=p.parse(file);
		//3.convert java obj into json obj
		JSONObject jsobj=(JSONObject)javaObj;
		//4.read the data using get()
		Object BROWSER=jsobj.get("browser");
		Object URL=jsobj.get("url");
		Object USERNAME=jsobj.get("username");
		Object PASSWORD=jsobj.get("password");
		
		WebDriver driver=null;
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver(settings);
		}else if(BROWSER.equals("edge")){
			driver=new EdgeDriver();
		}
		
		
		driver.get((String)URL);
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys((String)USERNAME);
		driver.findElement(By.xpath("//input[@id='inputPassword']")).sendKeys((String)PASSWORD);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		
		System.out.println(BROWSER);
		System.out.println(URL);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);
	}
}
