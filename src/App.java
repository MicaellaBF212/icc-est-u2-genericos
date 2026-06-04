
import models.Caja;
import models.Par;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("-------Practica de clases genericas ------");
        System.out.println("-----CAJA-----");
        Caja<String> caja = new Caja<>();
        caja.guardar("Hola Mundo");
        Caja<Integer> caja2 = new Caja<>();
        caja2.guardar(100);
        Caja<Double> caja3 = new Caja<>();
        caja3.guardar(9.75);

        System.out.println("Caja de texto: " + caja.obtener());
        System.out.println("Caja de entero: "+ caja2.obtener());
        System.out.println("Caja de decimal: " + caja3.obtener());

        System.out.println("-----Par-----");
        Par<Integer, String> par = new Par<>();
        par.establecerClave(1);
        par.establecerValor("Juan Perez");
        Par<String, Integer> par2 = new Par<>();
        par2.establecerClave("Edad");
        par2.establecerValor(20);
        Par<String, Double> par3 = new Par<>();
        par3.establecerClave("Promedio");
        par3.establecerValor(20.67);

        System.out.println("Clave: " + par.obtenerClave() + "Valor: " + par.obtenerValor());
        System.out.println("Clave: " + par2.obtenerClave() + "Valor: " + par2.obtenerValor());
        System.out.println("Clave: " + par3.obtenerClave() + "Valor: " + par3.obtenerValor());
    }
}
