/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package etiquetartejava.app;

import etiquetartejava.dao.ClienteDAO;
import etiquetartejava.model.Cliente;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;

public class EtiquetarteApp {
    public static void main(String[] args) throws UnsupportedEncodingException {
        // 👇 Forzar salida UTF-8 en la consola
        System.setOut(new PrintStream(System.out, true, "UTF-8"));

        ClienteDAO dao = new ClienteDAO();

        // CREATE
        Cliente nuevo = new Cliente("Maria Gomez", "maria@correo.com", "3015557788", "Cra 50 #10-20");
        int filasInsert = dao.insertar(nuevo);
        System.out.println("➡️ Insertados: " + filasInsert + " | Nuevo ID: " + nuevo.getIdCliente());

        // READ
        System.out.println("📋 Clientes actuales:");
        dao.obtenerTodos().forEach(System.out::println);

        // UPDATE
        nuevo.setNombreCliente("María Gómez Actualizada");
        int filasUpd = dao.actualizar(nuevo);
        System.out.println("✏️ Actualizados: " + filasUpd);

        // READ otra vez
        System.out.println("📋 Clientes después de actualizar:");
        dao.obtenerTodos().forEach(System.out::println);

        // DELETE
        int filasDel = dao.eliminar(nuevo.getIdCliente());
        System.out.println("🗑️ Eliminados: " + filasDel);

        // READ final
        System.out.println("📋 Clientes finales:");
        dao.obtenerTodos().forEach(System.out::println);
    }
}
