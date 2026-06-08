package Advanced;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.json.JSONObject;

public class ReadJsonData {

    public static void main(String[] args) throws Exception {

    	String data = new String(
    	        Files.readAllBytes(
    	                Paths.get("src/test/resources/testData.json")
    	        )
    	);
        
        JSONObject obj = new JSONObject(data);

        String url = obj.getString("url");
        String username = obj.getString("username");
        String password = obj.getString("password");
        String browser = obj.getString("browser");

        System.out.println("URL : " + url);
        System.out.println("Username : " + username);
        System.out.println("Password : " + password);
        System.out.println("Browser : " + browser);
    }
}