package Models;

import java.util.Arrays;

public enum Dificuldade {
    FACIL(1),
    MEDIA(2),
    DIFICIL(3);

    private final int codigo;

    Dificuldade(int codigo) {
        this.codigo = codigo;
    }

    public static Dificuldade fromCodigo(int codigo) {
        return Arrays.stream(values())
                .filter(d -> d.codigo == codigo)
                .findFirst()
                .orElseThrow();
    }
}

