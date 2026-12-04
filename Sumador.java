/**
 * Clase que implementa un sumador de dos números enteros.
 * @author Daniel
 * @version 1.0
 */
class Sumador
{
    public static void main(String[] args)
    {
        System.out.println("la suma de 15 y 36 es: " + suma(15, 36));
    }
    /**
     * Suma dos números enteros.
     * @param PrimerNumero el primer número a sumar
     * @param SegundoNumero el segundo número a sumar
     * @return la suma de los dos números
     */
    public static int suma(int PrimerNumero, int SegundoNumero)
    {
        return PrimerNumero + SegundoNumero;
    }
}