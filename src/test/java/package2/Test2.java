package package2;

import io.restassured.response.Response;

import java.util.concurrent.TimeUnit;

import static io.restassured.RestAssured.*;
import static org.hamcrest.CoreMatchers.equalTo;

public class Test2 {


    public static void main(String[] args) {
        Response getresponse = given()
                .param("page","2")
                .auth().none()
                .when()
                .get("http://localhost:3000/");
//                .then().statusCode(200).body(
//                        "page",equalTo(2));

        getresponse.getTime();
        getresponse.getTimeIn(TimeUnit.SECONDS);
        getresponse.time();
        getresponse.timeIn(TimeUnit.SECONDS);
        System.out.println("getresponse"+getresponse.getTime());
        System.out.println("getresponse"+getresponse.getTimeIn(TimeUnit.SECONDS));
        System.out.println("getresponse"+getresponse.time());
        System.out.println("getresponse"+getresponse.timeIn(TimeUnit.SECONDS));




    }
}
