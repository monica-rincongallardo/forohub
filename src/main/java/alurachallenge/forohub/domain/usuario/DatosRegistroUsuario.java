package alurachallenge.forohub.domain.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record DatosRegistroUsuario(
        @NotBlank String login,
        @NotBlank String password,
        @NotBlank String nombre,
        @NotBlank @Email String email
) {
}
