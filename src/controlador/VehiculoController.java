
package controlador;
import conexion.Conexion;
import modelo.Vehiculo;
import java.sql.*;
/**
 *
 * @author EDVIER
 */
public class VehiculoController {
    
    //metodo para registrar el ingreso de un vehiculo
    public boolean guardar(Vehiculo objeto){
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        
        
        try{
         
            PreparedStatement consulta = cn.prepareStatement("insert into tb_vehiculo values (?,?,?,?,?,?,?,?)");
            consulta.setInt(1, 0);//id
            consulta.setString(2,objeto.getPlaca());
            consulta.setString(3,objeto.getPropietario());
            consulta.setString(4,objeto.getTipoVehiculo());
            consulta.setString(5,objeto.getHoraEntrada());
            consulta.setString(6,objeto.getHoraSalida());
            consulta.setDouble(7,objeto.getValorPagado());
            consulta.setString(8,objeto.getEstado());
            
            if (consulta.executeUpdate() > 0){
              respuesta = true;
            }
        
        }catch (SQLException e){
          System.out.println("Error al registar ingreso de vehiculo"+e);
        
        }
           return respuesta;
        
    }
    
}
