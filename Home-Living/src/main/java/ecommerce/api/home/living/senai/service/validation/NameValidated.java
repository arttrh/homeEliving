package ecommerce.api.home.living.senai.service.validation;

import java.util.List;

public final class NameValidated {
    private final int NAME_MIN = 2;
    private List<String> caracterSpecial = List.of("@",
            "!",
            "#",
            "$",
            "%",
            "¨¨",
            "&",
            "*",
            "(",
            ")",
            "-",
            "=",
            "+",
            ",",
            ".");

    public void validarName(String name) {
        boolean nameMin = name.trim().length() <= NAME_MIN;
        if (!nameMin) {
            throw new RuntimeException("Nome invalido");
        }
        boolean nameEmpty = name.isEmpty();
        if (!nameEmpty) {
            throw new RuntimeException("Name é vazio");
        }
        boolean nameIsNull = name.isBlank();
        if (nameIsNull) {
            throw new RuntimeException("Nome é nulo");
        }
        boolean caracterEspecialProibido =
                caracterSpecial.stream().anyMatch(name::contains);
        if (caracterEspecialProibido) {
            throw new RuntimeException("Caracter especial");
        }
    }
}
