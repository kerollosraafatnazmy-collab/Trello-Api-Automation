package Trello;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;

public class CreateBoard {

    @Test
    public void createBoard(){
        given().baseUri("https://api.trello.com")
                .queryParam("name","Demo Testing Board")
                .queryParam("key","98e8862792c6822b2f6d7a21ba8a9a2f")
                .queryParam("token","ATTA71260546951c29ef9f9e0d34bb1268e7c0854284918630a416f12d07e75f385007F23DE9")
                .when().post("/1/boards")
                .then().statusCode(200);
    }

    @Test
    public void createBoard2(){
        given().baseUri("https://api.trello.com");

    }
}
