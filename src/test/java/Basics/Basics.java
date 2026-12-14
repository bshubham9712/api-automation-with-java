package Basics;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class Basics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Validating add place API as expected
			//Given - All input methods
			//when - Submit the api there
			//Then - validate the response
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		given().log().all().queryParam("Key","qaclick123").header("Content-Type","application/json").body("{\r\n"
				+ "\t\"location\":{\r\n"
				+ "\t\t\"lat\":-38.383494\r\n"
				+ "\t\t\"lng\":33.427362\r\n"
				+ "\t},\r\n"
				+ "\t\"accuracy\"=0,\r\n"
				+ "\t\"name\"=\"API Automation Sample\",\r\n"
				+ "\t\"phone_Number\"=(+1) 555-0100,\r\n"
				+ "\t\"address\":\"100 Example Street\",\r\n"
				+ "\t\"types\":[\"Home\"],\r\n"
				+ "\t\"website\": \"NA\",\r\n"
				+ "\t\"language\"=\"Marathi\"\r\n"
				+ "}").when().post("maps/api/place/add/json").then().log().all().assertThat().statusCode(200);
	}

}
