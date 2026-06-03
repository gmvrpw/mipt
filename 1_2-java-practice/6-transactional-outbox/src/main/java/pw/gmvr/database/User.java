package pw.gmvr.database;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import pw.gmvr.dto.UserDto;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User {
    @Id
    private String login;
    private String password;
    public User(UserDto userDto) {
        this.login = userDto.login();
        this.password = userDto.password();
    }
}