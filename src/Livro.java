import java.util.ArrayList;
import java.util.List;

public class Livro {
    private String titulo;
    private String status;
    private int id;

    public Livro (String titulo, String status, int id){
        this.titulo = titulo;
        this.status = status;
        this.id = id;
    }

    public String getTitulo(){
        return titulo;
    }

    public String getStatus(){
        return status;
    }
    public int getId(){
        return id;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
