package files;

public class payload {

    public static String AddPlace() {

        return "{\n"
                + "    \"location\": {\n"
                + "        \"lat\": -38.383494,\n"
                + "        \"lng\": 33.427362\n"
                + "    },\n"
                + "    \"accuracy\": 50,\n"
                + "    \"name\": \"Test User\",\n"
                + "    \"phone_number\": \"+1-202-555-0100\",\n"
                + "    \"address\": \"123 Example Street, Test City\",\n"
                + "    \"types\": [\"Home\"],\n"
                + "    \"website\": \"https://example.com\",\n"
                + "    \"language\": \"Marathi\"\n"
                + "}";
    }
}