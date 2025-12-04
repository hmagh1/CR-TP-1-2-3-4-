package ma.formations.graphql.dtos.user;

import lombok.Data;

@Data
public class UserDto {

    private Long id;
    private String email;
    private String password;
    private String role;
}
