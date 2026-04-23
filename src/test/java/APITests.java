import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class APITests {
    @Test
    void test1(){

       Response res =  get("https://dogapi.dog/api/v2/breeds");

        System.out.println(" Response "+ res.statusCode());
        //System.out.println("Response body is" +res.getBody().asString());
        System.out.println("Time take" +res.getTime());

        int statuscode = res.getStatusCode();
        Assert.assertEquals(statuscode, 200);

    }
    @Test
            void test2(){
        given().get("https://dogapi.dog/api/v2/breeds").then().statusCode(200);

    }
}
