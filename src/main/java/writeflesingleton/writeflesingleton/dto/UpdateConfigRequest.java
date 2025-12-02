package writeflesingleton.writeflesingleton.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateConfigRequest {
    private String key;
    private String value;
}
