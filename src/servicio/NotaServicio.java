package servicio;

import java.nio.file.Path;

public class NotaServicio {

    private final Path notasFile;

    public NotaService(Path notasFile) {
        this.notasFile = notasFile;
    }
}
