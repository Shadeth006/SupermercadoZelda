package supermercadozelda;

/**
 * clase que representa los dias de la semana, van en el mismo orden
 * que se registran las ventas, de lunes a domingo
 *
 * @author jafeth
 */
public enum Dia {
    LUNES("Lunes"),
    MARTES("Martes"),
    MIERCOLES("Miércoles"),
    JUEVES("Jueves"),
    VIERNES("Viernes"),
    SABADO("Sábado"),
    DOMINGO("Domingo");

    // nombre del dia que se va a mostrar en pantalla
    private final String nombre;

    Dia(String nombre) {
        this.nombre = nombre;
    }

    /**
     * devuelve el nombre del dia para mostrarlo en pantalla
     */
    public String getNombre() {
        return nombre;
    }
}