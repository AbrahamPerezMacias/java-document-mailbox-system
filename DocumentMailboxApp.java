class Usuario {
    private int idUsuario;
    private String nombre;

    public Usuario(int id, String nom) {
        this.idUsuario = id;
        this.nombre = nom;
        System.out.println(">> Usuario creado: " + nombre);
    }
}

class Documento {
    private int idDocumento;
    private String titulo;

    public Documento(int id, String tit) {
        this.idDocumento = id;
        this.titulo = tit;
        System.out.println(">> Documento listo: " + titulo);
    }
}

class Buzon {
    private int idBuzon;
    private Documento documento; 

    public Buzon(int id) {
        this.idBuzon = id;
        System.out.println(">> Buzón abierto con id: " + idBuzon);
    }

    public void guardarDocumento(Documento doc) {
        this.documento = doc;
        System.out.println(">> Documento guardado en buzón " + idBuzon);
    }
}

public class BuzonDeDocumentos {
    public static void main(String[] args) {
        Usuario u = new Usuario(1, "Jaquelina");
        Documento d = new Documento(101, "Mi primer documento");
        Buzon b = new Buzon(5001);

        b.guardarDocumento(d);
    }
}
