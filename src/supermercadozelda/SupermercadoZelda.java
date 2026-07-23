/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package supermercadozelda;

/**
 * clase principal del ejercicio del supermercado, no tiene logica de negocio,
 * solo crea el objeto Supermercado y le delega todo: pedir los productos,
 * generar las ventas al azar, hacer los calculos y mostrar los resultados con
 * JOptionPane
 *
 * @author jafeth
 */
public class SupermercadoZelda {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Supermercado supermercado = Supermercado.crearDesdeEntrada();
        supermercado.ingresarProductos();
        supermercado.generarVentasAleatorias();

        supermercado.mostrarMatrizVentas();
        supermercado.mostrarResultados();

        System.exit(0);
    }

}
