package micro.example.gateway.dto.user;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Set;

@Data
public class UserDTO {

    @NotNull(message = "El usuario es requerido.")
    @NotEmpty(message = "El usuario es requerido.")
    private String username;

    @NotNull(message = "La contraseña requerida.")
    @NotEmpty(message = "La contraseña es requerida.")
    private String password;

    @NotNull(message = "Los roles son requeridos.")
    @NotEmpty(message = "Los roles son requeridos.")
    private Set<String> authorities;}

