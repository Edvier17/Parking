package controlador;

import conexion.Conexion;
import modelo.usuario;
import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author EDVIER
 */
public class UsuarioController {

    public boolean login(usuario objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        String sql = "select usuario,contraseña from tb_usuario where usuario = '" + objeto.getUsuario()
                + "' and contraseña = '" + objeto.getContraseña() + "'";

        Statement st;

        try {

            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                respuesta = true;
            }

        } catch (SQLException e) {
            System.out.println("Error al iniciar sesion");
            JOptionPane.showMessageDialog(null, "Error al iniciar sesion");
        }
        return respuesta;
    }
}
