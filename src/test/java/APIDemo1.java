import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import io.restassured.http.ContentType;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class APIDemo1 {

    @Test(priority = 2)
    void get_demo1() {

        given()

                .header("content-type","application/json")
                .get("https://dogapi.dog/api/v2/breeds")
                .then()
                .statusCode(200)
                .log().all()
                .body("data[3].attributes.name", equalTo("Akita"))
                .body("data.attributes.name", hasItems("Afghan Hound", "Akita", "Alaskan Klee Kai"));
    }
    @Test(priority = 1)
    void post_demo1()
    {

//        Map<String, Object> payload = new HashMap<>();
//        payload.put("title", "foo");
//        payload.put("body", "bar");
//        payload.put("userid", 1);

        JSONObject req = new JSONObject();
        req.put("title", "fo1o");
        req.put("body", "ba1r");
        req.put("userid", 3);
        System.out.println(req.toJSONString());

        given()
                .header("Content-Type","application/Json")
                .contentType(ContentType.JSON)
                .body(req.toJSONString())
                .when()
                .post("https://jsonplaceholder.typicode.com/posts")
                .then()
                .statusCode(201)
                .log().all();





    }
    @Test(priority = 3)
    void put_Demo1(){


        JSONObject req = new JSONObject();

        req.put("title", "fahh");
        req.put("body", "boar");
        System.out.println(req.toJSONString());

        given()
                .header("Content-Type","application/json")
                .contentType(ContentType.JSON)
                .body(req.toJSONString())
                .when()
                .put("https://jsonplaceholder.typicode.com/posts/3")
                .then()
                .statusCode(200)
                .log().all();
    }
    @Test(priority =4 )
    void patch_demo1(){

        JSONObject req = new JSONObject();
        req.put("title", "fahhhhhhh");
        req.put("body", "boaring");
        System.out.println(req.toJSONString());

        given()
                .header("Content-Type","application/Json")
                .contentType(ContentType.JSON)
                .body(req.toJSONString())

                .when()
                .patch("https://jsonplaceholder.typicode.com/posts/3")
                .then()
                .statusCode(200)
                .log().all();
    }

    @Test (priority = 5)
    void delete_demo1(){
        when()
                .delete("https://jsonplaceholder.typicode.com/posts/3")
                .then()
                .statusCode(200)
                .log().all();
    }




   /*     given()
                .header("Content-Type", "application/json")
                .body(payload)
                .when()
                .post("https://jsonplaceholder.typicode.com/posts")
                .then()
                .statusCode(201)
                .log().all();

    }
/*
    @Test
     void setup put_demo1(){

        Map<String,Object> payload = new HashMap<>();
        payload.put("title","Update Title");
        payload.put("body","Update Body");
        payload.put("userid",1);

        given()
                .header("content -type", "application/json")
                .body(payload)
        .when()
                .put("https://jsonplaceholder.typicode.com/posts/1")
                .then()
                .statusCode(200)




    }*/

}