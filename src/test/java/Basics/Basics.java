package Basics;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import files.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class Basics {

	// add place
    public static void main(String[] args) {

        RestAssured.baseURI = "https://rahulshettyacademy.com";

       System.out.println("======== API call to add the address==========");
       String response =
        given()
            .log().all()
            .queryParam("key", "qaclick123")
            .header("Content-Type", "application/json")
            .body(payload.AddPlace())

        .when()
            .post("/maps/api/place/add/json")

        .then()
            .log().all()
            .assertThat()
            .statusCode(200)
            .body("scope", equalTo("APP"))
            .body("status", equalTo("OK"))
            .body("place_id", notNullValue())
            .header("Server", containsString("Apache"))

         .extract().response().asString();

      // System.out.println("api response = "+ response);
       JsonPath js = new JsonPath(response); //parsing json
       String placeid = js.getString("place_id");
       System.out.println(placeid);

       //update place
       System.out.println("======== API call to triger the update api ========");
       given()
       .log().all()
       .queryParam("key", "qaclick123")
       .header("Content-Type", "application/json")
       .body("{\n"
               + "\"place_id\":\""+placeid+"\",\n"
               + "\"address\":\"123 Example Street, Test City\",\n"
               + "\"key\":\"qaclick123\"\n"
               + "}")

       .when().put("maps/api/place/update/json")

       .then().assertThat().log().all().statusCode(200).body("msg", equalTo("Address successfully updated"));

       //GeT place
       System.out.println("======== Api call to get the updated place========");
       given()
       .log().all()
       .queryParam("key", "qaclick123")
       .header("place_id",placeid)

       .when()
       .get("maps/api/place/get/json")

       .then().assertThat().log().all().statusCode(200);

       System.out.println("===== delete api call ======");
    }


}