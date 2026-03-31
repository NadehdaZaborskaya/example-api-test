package dto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data // Генерирует геттеры, сеттеры, toString, equals и hashCode
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true) // Чтобы тест не падал, если в JSON появятся новые поля
public class PokemonDto {
    private String id;
    private String name;
    private String stage;

    @JsonProperty("photo_id") // Указываем точное имя поля из JSON
    private int photoId;

    private int attack;

    @JsonProperty("trainer_id")
    private String trainerId;

    private int status;

    @JsonProperty("in_pokeball")
    private int inPokeball;
}