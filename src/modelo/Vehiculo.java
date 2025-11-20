
package modelo;

/**
 *
 * @author EDVIER
 */
public class Vehiculo {
    private int idVehiculo;
    private String placa;
    private String propietario;
    private String tipoVehiculo;
    private String horaEntrada;
    private String horaSalida;
    private String estado;
    private double ValorPagado;
       
    
    public Vehiculo(){
      this.idVehiculo = 0;
      this.placa = "";
      this.propietario = "";
      this.tipoVehiculo = "";
      this.horaEntrada = "";
      this.horaSalida = "";
      this.ValorPagado = 0;
      this.estado = "";
      
      
    
    }

    public int getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(int idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getPropietario() {
        return propietario;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    public String getTipoVehiculo() {
        return tipoVehiculo;
    }

    public void setTipoVehiculo(String tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    public String getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(String horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(String horaSalida) {
        this.horaSalida = horaSalida;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getValorPagado() {
        return ValorPagado;
    }

    public void setValorPagado(double ValorPagado) {
        this.ValorPagado = ValorPagado;
    }

    @Override
    public String toString() {
        return "Vehiculo{" + "idVehiculo=" + idVehiculo + ", placa=" + placa + ", propietario=" + propietario + ", tipoVehiculo=" + tipoVehiculo + ", horaEntrada=" + horaEntrada + ", horaSalida=" + horaSalida + ", estado=" + estado + ", ValorPagado=" + ValorPagado + '}';
    }
    
    
}
