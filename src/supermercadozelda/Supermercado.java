package supermercadozelda;

import javax.swing.JOptionPane;

/**
 * esta clase representa el supermercado, tiene todos los productos y se encarga
 * de pedir los datos, generar las ventas al azar y hacer los calculos que pide
 * el ejercicio: total por producto, el dia que mas vendio y el producto que mas
 * se vendio
 * <p>
 * toda la entrada y salida se hace con JOptionPane
 *
 * @author jafeth
 */
public class Supermercado {

    // productos que tiene el supermercado
    private Producto[] productos;

    public Supermercado(int cantidadProductos) {
        this.productos = new Producto[cantidadProductos];
    }

    /**
     * pregunta con un dialogo cuantos productos tiene el supermercado y crea el
     * supermercado con esa cantidad, se hace asi para que la clase principal no
     * tenga que manejar esa logica
     */
    public static Supermercado crearDesdeEntrada() {
        String texto = JOptionPane.showInputDialog(
                null,
                "Ingrese la cantidad de productos que maneja el supermercado:",
                "Supermercado Zelda",
                JOptionPane.QUESTION_MESSAGE);
        int cantidad = Integer.parseInt(texto.trim());
        return new Supermercado(cantidad);
    }

    /**
     * pide con dialogos el nombre de cada producto
     */
    public void ingresarProductos() {
        for (int i = 0; i < productos.length; i++) {
            String nombre = JOptionPane.showInputDialog(
                    null,
                    "Ingrese el nombre del producto " + (i + 1) + ":",
                    "Supermercado Zelda",
                    JOptionPane.QUESTION_MESSAGE);
            productos[i] = new Producto(nombre.trim());
        }
    }

    /**
     * genera las ventas de la semana de todos los productos al azar
     */
    public void generarVentasAleatorias() {
        for (Producto producto : productos) {
            producto.generarVentasAleatorias();
        }
    }

    /**
     * suma las ventas de todos los productos en un dia especifico
     *
     * @param dia el dia que se quiere sumar
     */
    public int calcularTotalDia(Dia dia) {
        int total = 0;
        for (Producto producto : productos) {
            total += producto.getVentaDia(dia);
        }
        return total;
    }

    /**
     * busca cual fue el dia con mas ventas de toda la semana
     */
    public Dia obtenerDiaMayorVenta() {
        Dia diaMax = Dia.values()[0];
        int totalMax = calcularTotalDia(diaMax);
        for (Dia dia : Dia.values()) {
            int total = calcularTotalDia(dia);
            if (total > totalMax) {
                totalMax = total;
                diaMax = dia;
            }
        }
        return diaMax;
    }

    /**
     * busca cual fue el producto mas vendido de toda la semana
     */
    public Producto obtenerProductoMasVendido() {
        Producto max = productos[0];
        for (Producto producto : productos) {
            if (producto.getTotalVentas() > max.getTotalVentas()) {
                max = producto;
            }
        }
        return max;
    }

    /**
     * arma el texto de la matriz de ventas de la semana, con los productos como
     * encabezado de columna y los dias como filas
     */
    public String construirTextoMatrizVentas() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-12s", "Día"));
        for (Producto producto : productos) {
            sb.append(String.format("%-12s", producto.getNombre()));
        }
        sb.append("\n");

        for (Dia dia : Dia.values()) {
            sb.append(String.format("%-12s", dia.getNombre()));
            for (Producto producto : productos) {
                sb.append(String.format("%-12d", producto.getVentaDia(dia)));
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    /**
     * arma el texto con el resumen de resultados
     */
    public String construirTextoResultados() {
        StringBuilder sb = new StringBuilder();

        sb.append("Total de ventas por producto:\n");
        for (Producto producto : productos) {
            sb.append("  - ").append(producto.getNombre())
                    .append(": ").append(producto.getTotalVentas()).append("\n");
        }

        Dia diaMax = obtenerDiaMayorVenta();
        sb.append("\nEl día con mayores ventas totales es ").append(diaMax.getNombre())
                .append(" (con un total de ").append(calcularTotalDia(diaMax)).append(" ventas).\n");

        Producto prodMax = obtenerProductoMasVendido();
        sb.append("\nEl producto más vendido es ").append(prodMax.getNombre())
                .append(", con ").append(prodMax.getTotalVentas()).append(" unidades.");

        return sb.toString();
    }

    /**
     * muestra en un dialogo la matriz de ventas de la semana
     */
    public void mostrarMatrizVentas() {
        JOptionPane.showMessageDialog(
                null,
                construirTextoMatrizVentas(),
                "Matriz de ventas semanales",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * muestra en un dialogo el resumen de resultados
     */
    public void mostrarResultados() {
        JOptionPane.showMessageDialog(
                null,
                construirTextoResultados(),
                "Resultados",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public Producto[] getProductos() {
        return productos;
    }
}
