/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package etiquetartejava.dao;

import etiquetartejavas.ConexionBD;   // 👈 ahora apunta al paquete correcto
import etiquetartejava.model.Cliente;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public int insertar(Cliente c) {
        String sql = "INSERT INTO Clientes (nombre_cliente, correo, telefono, direccion) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getNombreCliente());
            ps.setString(2, c.getCorreo());
            ps.setString(3, c.getTelefono());
            ps.setString(4, c.getDireccion());
            int filas = ps.executeUpdate();
            if (filas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) c.setIdCliente(rs.getInt(1));
                }
            }
            return filas;
        } catch (SQLException e) {
            System.out.println("❌ Error insertar cliente: " + e.getMessage());
            return 0;
        }
    }

    public List<Cliente> obtenerTodos() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT id_cliente, nombre_cliente, correo, telefono, direccion FROM Clientes ORDER BY id_cliente";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Cliente c = new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getString("nombre_cliente"),
                        rs.getString("correo"),
                        rs.getString("telefono"),
                        rs.getString("direccion")
                );
                lista.add(c);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error listar clientes: " + e.getMessage());
        }
        return lista;
    }

    public int actualizar(Cliente c) {
        String sql = "UPDATE Clientes SET nombre_cliente=?, correo=?, telefono=?, direccion=? WHERE id_cliente=?";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getNombreCliente());
            ps.setString(2, c.getCorreo());
            ps.setString(3, c.getTelefono());
            ps.setString(4, c.getDireccion());
            ps.setInt(5, c.getIdCliente());
            return ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("❌ Error actualizar cliente: " + e.getMessage());
            return 0;
        }
    }

    public int eliminar(int idCliente) {
        String sql = "DELETE FROM Clientes WHERE id_cliente=?";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            return ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("❌ Error eliminar cliente: " + e.getMessage());
            return 0;
        }
    }
}

