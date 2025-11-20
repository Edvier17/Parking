
package modelo;

/**
 *
 * @author EDVIER
 */
public class usuario {
    private int idusuario;
    private String usuario;
    private String contraseña;
    private String estado;

    
    public usuario(){
        this.idusuario = 0;
        this.usuario = "";
        this.contraseña = "";
        this.estado ="";
    }

    public int getIdusuario() {
        return idusuario;
    }

    public void setIdusuario(int idusuario) {
        this.idusuario = idusuario;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "usuario{" + "idusuario=" + idusuario + ", usuario=" + usuario + ", contrase\u00f1a=" + contraseña + ", estado=" + estado + '}';
    }
    
            






}
