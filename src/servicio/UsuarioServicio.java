package servicio;

import java.nio.file.Path;

    public class UsuarioServicio {

        private final Path usuariosFile;
        private final Path usuariosFolder;

        public UsuarioServicio(Path usuariosFile, Path usuariosFolder){
            this.usuariosFile = usuariosFile;
            this.usuariosFolder = usuariosFolder;
        }
    }

