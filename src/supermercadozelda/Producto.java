package supermercadozelda;

import java.util.Random;

/**
 * esta clase representa un producto del supermercado, con su nombre y las
 * ventas que tuvo cada dia de la semana
 *
 * @author jafeth
 */
public class Producto {

    // cantidad de dias de la semana, sale del enum Dia
    private static final int DIAS_SEMANA = Dia.values().length;

    // nombre del producto
    private String nombre;

    // ventas de cada dia, van en el mismo orden que el enum Dia
    private int[] ventasDiarias;

    /**
     * crea un producto con el nombre que se le pasa y las ventas en 0
     *
     * @param nombre nombre del producto
     */
    public Producto(String nombre) {
        this.nombre = nombre;
        this.ventasDiarias = new int[DIAS_SEMANA];
    }

    /**
     * genera de forma random las ventas de cada dia, con numeros entre 0 y 9
     */
    public void generarVentasAleatorias() {
        Random random = new Random();
        for (int i = 0; i < DIAS_SEMANA; i++) {
            ventasDiarias[i] = random.nextInt(10);
        }
    }

    /**
     * trae la venta de un dia en especifico
     *
     * @param dia el dia que se quiere consultar
     */
    public int getVentaDia(Dia dia) {
        return ventasDiarias[dia.ordinal()];
    }

    /**
     * suma todas las ventas de la semana de este producto
     */
    public int getTotalVentas() {
        int total = 0;
        for (int venta : ventasDiarias) {
            total += venta;
        }
        return total;
    }

    /**
     * devuelve el nombre del producto
     */
    public String getNombre() {
        return nombre;
    }
}
