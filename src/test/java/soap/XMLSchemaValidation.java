package soap;

import io.restassured.http.ContentType;
import org.apache.commons.io.IOUtils;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileInputStream;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static io.restassured.matcher.RestAssuredMatchers.matchesXsdInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasXPath;

public class XMLSchemaValidation {

    @Test
    public void validationXmlAgainstSchema() throws Exception {

        File file = new File("./Soaprequest/add.xml");
        if (file.exists()) System.out.println("File exists.");

        String reqbody = IOUtils.toString(new FileInputStream(file), "UTF-8");
        baseURI = "http://www.dneonline.com";

        given()
                .contentType("text/xml")
                .accept(ContentType.XML)
                .body(reqbody)
                .when()
                .post("/calculator.asmx")
                .then()
                .statusCode(200)
                .log().all()
                .body(hasXPath("//*[local-name()='AddResult']", equalTo("7")));

//        given()
//                .contentType("text/xml")
//                .accept(ContentType.XML)
//                .body(reqbody)
//                .when()
//                .post("/calculator.asmx")
//                .then()
//                .statusCode(200)
//                .log().all()
//                .body(hasXPath("//*[local-name()='AddResult']", equalTo("7")))
//                .assertThat().body(matchesXsdInClasspath("calculator.xsd"));
    }

//@Test
//    public void  validationXmlAgainstSchema() throws Exception {
//
//
//
//        File file = new File("./Soaprequest/add.xml");
//
//        if (file.exists())
//            System.out.println("..Yes! file exsists.");
//
//        FileInputStream fileInputStream = new FileInputStream(file);
//
//        String reqbody = IOUtils.toString(fileInputStream,"UTF-8");
//        baseURI ="http://www.dneonline.com";
//          given()
//            .contentType("text/xml")
//            .accept(ContentType.XML)
//                  .body(reqbody)
//                  .when()
//            .post("/calculator.asmx")
//            .then()
//            .statusCode(200)
//            .log().all()
//                  .and()
//
//                  .body(hasXPath("//*[local-name()='AddResult']", equalTo("7")))
//            .and()
//            .assertThat().body(matchesXsdInClasspath("calculator.xsd"));
//


//    given()
//            .contentType("text/xml")
//            .accept(ContentType.XML)
//            .header("SOAPAction", "http://tempuri.org/Add")
//            .body(reqbody)
//            .when()
//            .post("/calculator.asmx")
//            .then()
//            .statusCode(200)
//            .body("**.AddResult", equalTo("7"))
//            .log().all();
}




