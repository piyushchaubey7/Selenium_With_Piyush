package Advanced;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.json.JSONArray;
import org.json.JSONObject;

public class ReadMultipleUsers {

    public static void main(String[] args) throws Exception {

    	String data = new String(
    	        Files.readAllBytes(
    	                Paths.get("src/test/resources/testData.json")
    	        )
    	);
        JSONObject obj = new JSONObject(data);

        JSONArray users = obj.getJSONArray("users");

        for (int i = 0; i < users.length(); i++) {

            JSONObject user = users.getJSONObject(i);

            String username = user.getString("username");
            String password = user.getString("password");

            System.out.println(username + " : " + password);
        }
    }
}