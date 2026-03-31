package tests;

import dto.PokemonDto;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PokemonTest {

    private static String token;

    int pokemonId = 1327970;
    // Выносим базовый URL в общую настройку
    @BeforeAll
    public static void setup() throws IOException {
        // Загружаем конфиг из файла
        Properties props = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
        props.load(fis);

        // Устанавливаем базовые параметры
        RestAssured.baseURI = props.getProperty("base.url");
        token = props.getProperty("trainer.token");
    }

    @Test
    void getPokemonById() {

        given()
                .header("Content-Type", "application/json")
                .header("trainer_token", token)
                .when()
                .get("/v2/pokemons/" + pokemonId) // Выполняем GET запрос
                .then()
                .log().all() // Вывод ответа в консоль для отладки
                .statusCode(200) // Проверка статус-кода
                // Проверки полей JSON
                .body("id", equalTo(pokemonId))
                .body("name", equalTo("minim tempor"))
                .body("trainer_id", equalTo("51990"));
    }

    @Test
    void verifyPokemonFullData() {

        given()
                .header("Content-Type", "application/json")
                .header("trainer_token", token)
                .when()
                .get("v2/pokemons/" + pokemonId)
                .then()
                .log().body() // Выведет JSON в консоль для проверки
                .statusCode(200)
                // Проверка каждого поля из вашего примера:
                .body("id", equalTo(pokemonId))
                .body("name", equalTo("minim tempor"))
                .body("stage", equalTo("1"))
                .body("photo_id", equalTo(5))
                .body("attack", equalTo(2))
                .body("trainer_id", equalTo("51990"))
                .body("status", equalTo(0))
                .body("in_pokeball", equalTo(0));
    }

    @Test
    void verifyPokemonWithDto() {
        PokemonDto pokemon = given()
                .header("Content-Type", "application/json")
                .header("trainer_token", token)
                .when()
                .get("/v2/pokemons/" + pokemonId)
                .then()
                .statusCode(200)
                .extract()
                .as(PokemonDto.class); // Превращаем JSON в объект

        // Теперь проверяем через обычные Assertions (JUnit 5)
        assertEquals("1327970", pokemon.getId());
        assertEquals("minim tempor", pokemon.getName());
        assertEquals(2, pokemon.getAttack());
        assertEquals("51990", pokemon.getTrainerId());
    }
}