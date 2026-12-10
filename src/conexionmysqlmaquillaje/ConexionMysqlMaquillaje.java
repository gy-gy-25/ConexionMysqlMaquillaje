/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package conexionmysqlmaquillaje;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

/**
 *
 * @author Angela's-PC
 */
public class ConexionMysqlMaquillaje {

    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String CONECTOR = "jdbc:mysql://localhost/maquillaje?useSSL=false&serverTimezone=Europe/Madrid";

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n --- MENÚ ---");
            System.out.println("1. Listar productos");
            System.out.println("2. Nuevo producto");
            System.out.println("3. Modificar producto");
            System.out.println("4. Eliminar producto");

            System.out.println("5. Listado de categorias");
            System.out.println("6. Nueva categoria");
            System.out.println("7. Modificar categoría");
            System.out.println("8. Borrar categoría");

            System.out.println("9. Listado de ventas");
            System.out.println("10. Nueva venta");
            System.out.println("11. Modificar venta");
            System.out.println("12. Borrar venta");

            System.out.println("13. Listado de productos por categoría");

            System.out.println("0. Salir");
            System.out.println("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 ->
                    listarProducto();
                case 2 ->
                    nuevoProducto(sc);
                case 3 ->
                    modificarProducto(sc);
                case 4 ->
                    eliminarProducto(sc);
                case 5 ->
                    listarCategoria();
                case 6 ->
                    nuevoCategoria(sc);
                case 7 ->
                    modificarCategoria(sc);
                case 8 ->
                    eliminarCategoria(sc);
                case 9 ->
                    listarVentas();
                case 10 ->
                    nuevaVenta(sc);
                case 11 ->
                    modificarVenta(sc);
                case 12 ->
                    eliminarVenta(sc);
                case 13 ->
                    listarProductosXCategoria(sc);
                case 0 -> {
                    System.out.println("Bye bye! ¡Nos vemos pronto!.");
                }
                default -> {
                    System.out.println("Opción no válida. Prueba otra vez, por favor.");
                }
            }

        } while (opcion != 0);
    }

    private static void listarProducto() {
        try {
            // Cargar el driver
            Class.forName(DRIVER);

            // Establecer la conexión con la BD
            Connection c = DriverManager.getConnection(CONECTOR, "root", "root");

            // Preparar la consulta
            Statement s = c.createStatement();
            ResultSet r = s.executeQuery("SELECT * FROM productos");

            // Recorremos la respuesta para visualizar cada fila
            while (r.next()) {
                System.out.println(r.getString("id") + " | " + r.getString("nombre") + " | " + r.getString("marca") + " | "
                        + r.getString("tono") + " | " + r.getString("precio") + " | " + r.getString("stock"));
            }

            r.close();
            s.close();
            c.close();

        } catch (ClassNotFoundException cnfE) {
            cnfE.printStackTrace();
        } catch (SQLException sqlE) {
            System.err.println("\nHubo problemas con la base de datos:");
            System.err.println("Mensaje:\t" + sqlE.getMessage());
            System.err.println("Estado SQL:\t" + sqlE.getSQLState());
            System.err.println("Codigo Error:\t" + sqlE.getErrorCode());
        }
    }

    private static void nuevoProducto(Scanner sc) {
        sc.nextLine(); // Buffer

        int id, stock, categoria_id;
        String nombre, marca, tono;
        double precio;

        Connection c;
        PreparedStatement ps;
        sc.nextLine();

        System.out.println("Introduce una nueva id del producto: ");
        id = sc.nextInt();

        sc.nextLine(); // Buffer

        System.out.println("Introduce un nuevo nombre del producto: ");
        nombre = sc.nextLine();
        System.out.println("Introduce una nueva marca del producto: ");
        marca = sc.nextLine();
        System.out.println("Introduce un nuevo tono del producto: ");
        tono = sc.nextLine();
        System.out.println("Introduce un nuevo precio del producto (X.XX €): ");
        precio = sc.nextDouble();
        System.out.println("Introduce un nuevo stock del producto: ");
        stock = sc.nextInt();
        System.out.println("Introduce la id de la categoría a la que corresponda el nuevo producto: ");
        categoria_id = sc.nextInt();

        try {
            // Cargar el driver
            Class.forName(DRIVER);

            // Establecer la conexión con la BD
            c = DriverManager.getConnection(CONECTOR, "root", "root");
            ps = c.prepareStatement("INSERT INTO productos (id,nombre,marca,tono,precio,stock, categoria_id) VALUES (?,?,?,?,?,?,?)");

            ps.setInt(1, id);
            ps.setString(2, nombre);
            ps.setString(3, marca);
            ps.setString(4, tono);
            ps.setDouble(5, precio);
            ps.setInt(6, stock);
            ps.setInt(7, categoria_id);
            ps.executeUpdate();

            System.out.println("Insertado correctamente");

            ps.close();
            c.close();

        } catch (ClassNotFoundException ex) {
            System.getLogger(ConexionMysqlMaquillaje.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (SQLException ex) {
            System.out.println("Hubo problemas con la base de datos:");
            System.out.println("Mensaje:\t" + ex.getMessage());
            System.out.println("Estado SQL:\t" + ex.getSQLState());
            System.out.println("Codigo Error:\t" + ex.getErrorCode());
        }
    }

    private static void modificarProducto(Scanner sc) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void eliminarProducto(Scanner sc) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void listarCategoria() {
        try {
            // Cargar el driver
            Class.forName(DRIVER);

            // Establecer la conexión con la BD
            Connection c = DriverManager.getConnection(CONECTOR, "root", "root");

            // Preparar la consulta
            Statement s = c.createStatement();
            ResultSet r = s.executeQuery("SELECT * FROM categorias");

            // Recorremos la respuesta para visualizar cada fila
            while (r.next()) {
                System.out.println(r.getString("id") + " | " + r.getString("nombre") + " | " + r.getString("descripcion"));
            }

            r.close();
            s.close();
            c.close();

        } catch (ClassNotFoundException cnfE) {
            cnfE.printStackTrace();
        } catch (SQLException sqlE) {
            System.err.println("\nHubo problemas con la base de datos:");
            System.err.println("Mensaje:\t" + sqlE.getMessage());
            System.err.println("Estado SQL:\t" + sqlE.getSQLState());
            System.err.println("Codigo Error:\t" + sqlE.getErrorCode());
        }
    }

    private static void nuevoCategoria(Scanner sc) {
        sc.nextLine(); // Buffer

        int id;
        String nombre, descripcion;

        Connection c;
        PreparedStatement ps;
        sc.nextLine();

        System.out.println("Introduce una nueva id del producto: ");
        id = sc.nextInt();

        sc.nextLine(); // Buffer

        System.out.println("Introduce un nuevo nombre del producto: ");
        nombre = sc.nextLine();
        System.out.println("Introduce una nueva descripción del producto: ");
        descripcion = sc.nextLine();

        try {
            // Cargar el driver
            Class.forName(DRIVER);

            // Establecer la conexión con la BD
            c = DriverManager.getConnection(CONECTOR, "root", "root");
            ps = c.prepareStatement("INSERT INTO categorias (id,nombre,descripcion) VALUES (?,?,?)");

            ps.setInt(1, id);
            ps.setString(2, nombre);
            ps.setString(3, descripcion);
            ps.executeUpdate();

            System.out.println("Insertado correctamente");

            ps.close();
            c.close();

        } catch (ClassNotFoundException ex) {
            System.getLogger(ConexionMysqlMaquillaje.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (SQLException ex) {
            System.out.println("Hubo problemas con la base de datos:");
            System.out.println("Mensaje:\t" + ex.getMessage());
            System.out.println("Estado SQL:\t" + ex.getSQLState());
            System.out.println("Codigo Error:\t" + ex.getErrorCode());
        }
    }

    private static void modificarCategoria(Scanner sc) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void eliminarCategoria(Scanner sc) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void listarVentas() {
        try {
            // Cargar el driver
            Class.forName(DRIVER);

            // Establecer la conexión con la BD
            Connection c = DriverManager.getConnection(CONECTOR, "root", "root");

            // Preparar la consulta
            Statement s = c.createStatement();
            ResultSet r = s.executeQuery("SELECT * FROM ventas");

            // Recorremos la respuesta para visualizar cada fila
            while (r.next()) {
                System.out.println(r.getString("id") + " | " + r.getString("producto_id") + " | " + r.getString("cantidad") + " | "
                        + r.getString("total") + " | " + r.getString("fecha_venta"));
            }

            r.close();
            s.close();
            c.close();

        } catch (ClassNotFoundException cnfE) {
            cnfE.printStackTrace();
        } catch (SQLException sqlE) {
            System.err.println("\nHubo problemas con la base de datos:");
            System.err.println("Mensaje:\t" + sqlE.getMessage());
            System.err.println("Estado SQL:\t" + sqlE.getSQLState());
            System.err.println("Codigo Error:\t" + sqlE.getErrorCode());
        }
    }

    private static void nuevaVenta(Scanner sc) {
        sc.nextLine(); // Buffer

        int id, producto_id, cantidad;
        String fecha_venta;
        double total;

        Connection c;
        PreparedStatement ps;
        sc.nextLine();

        System.out.println("Introduce una nueva id de la nueva venta: ");
        id = sc.nextInt();
        System.out.println("Introduce la nueva id del producto de la venta: ");
        producto_id = sc.nextInt();
        System.out.println("Introduce una nueva descripción del producto: ");
        descripcion = sc.nextLine();

        try {
            // Cargar el driver
            Class.forName(DRIVER);

            // Establecer la conexión con la BD
            c = DriverManager.getConnection(CONECTOR, "root", "root");
            ps = c.prepareStatement("INSERT INTO categorias (id,nombre,descripcion) VALUES (?,?,?)");

            ps.setInt(1, id);
            ps.setString(2, nombre);
            ps.setString(3, descripcion);
            ps.executeUpdate();

            System.out.println("Insertado correctamente");

            ps.close();
            c.close();

        } catch (ClassNotFoundException ex) {
            System.getLogger(ConexionMysqlMaquillaje.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (SQLException ex) {
            System.out.println("Hubo problemas con la base de datos:");
            System.out.println("Mensaje:\t" + ex.getMessage());
            System.out.println("Estado SQL:\t" + ex.getSQLState());
            System.out.println("Codigo Error:\t" + ex.getErrorCode());
        }
    }

    private static void modificarVenta(Scanner sc) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void eliminarVenta(Scanner sc) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static void listarProductosXCategoria(Scanner sc) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
