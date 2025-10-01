/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package etiquetartejava.model;

public class Cliente {
    private int idCliente;
    private String nombreCliente;
    private String correo;
    private String telefono;
    private String direccion;

    public Cliente() {}

    public Cliente(int idCliente, String nombreCliente, String correo, String telefono, String direccion) {
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
        this.correo = correo;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public Cliente(String nombreCliente, String correo, String telefono, String direccion) {
        this(0, nombreCliente, correo, telefono, direccion);
    }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }
    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    @Override
    public String toString() {
        return idCliente + " - " + nombreCliente + " - " + correo + " - " + telefono + " - " + direccion;
    }
}
