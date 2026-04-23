package soap;

import io.restassured.http.ContentType;
import org.apache.commons.io.IOUtils;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class SoapAPITest {

    @Test
    public void validateSOAPResponse() throws Exception {

        // Step 1: Read XML request file
        File file = new File("./Soaprequest/add.xml");

        if (!file.exists()) {
            throw new RuntimeException("File not found!");
        }

        FileInputStream fis = new FileInputStream(file);
        String requestBody = IOUtils.toString(fis, StandardCharsets.UTF_8);

        // Step 2: Set base URI
        baseURI = "http://www.dneonline.com";

        // Step 3: Send SOAP request + validate response
        given()
                .contentType("text/xml")
                .accept(ContentType.XML)
                .header("SOAPAction", "http://tempuri.org/Add")
                .body(requestBody)
                .when()
                .post("/calculator.asmx")
                .then()
                .statusCode(200)
                .log().all()
                // 🔥 Key validation (important)
                .body("**.AddResult", equalTo("7"));
    }
}