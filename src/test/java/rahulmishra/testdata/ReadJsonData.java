package rahulmishra.testdata;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ReadJsonData {

	public List<HashMap<String, String>> readJsonData(String filePath) throws IOException {

		// Converting the json to string
		String jsonData=	FileUtils.readFileToString(new File(filePath), 
				StandardCharsets.UTF_8);

		// Convert the string data into HashMap

		ObjectMapper om= new ObjectMapper();

		List<HashMap<String, String>> data= om.readValue(jsonData, new TypeReference<List<HashMap<String, String>>>() {
		});
		return data;

	}
}
