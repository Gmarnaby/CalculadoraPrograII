/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculadoradeintegrales;

/**
 *
 * @author Usuario
 */
public class CalculadoraMatematica {
    // Método para calcular la derivada simple (ej. ax^n)
    // El resultado es un String porque la derivada es otra expresión (ej. 2x^2 -> 4x)
    public String derivarPolinomioSimple(double coeficiente, int exponente, String variable) {
        if (exponente == 0) {
            return "0"; // Derivada de una constante es 0
        }
        
        // Nueva derivada: (coeficiente * exponente) * variable^(exponente - 1)
        double nuevoCoeficiente = coeficiente * exponente;
        int nuevoExponente = exponente - 1;
        
        // Formato de salida
        if (nuevoExponente == 0) {
            return String.valueOf(nuevoCoeficiente); // Si el exponente es 0, solo retorna el coeficiente (ej. 4x^1 -> 4)
        } else if (nuevoExponente == 1) {
            return nuevoCoeficiente + variable; // Si el exponente es 1, no se muestra (ej. 2x)
        } else {
            return nuevoCoeficiente + variable + "^" + nuevoExponente;
        }
    }

    // Método para calcular la integral indefinida (ej. ax^n)
    public String integrarPolinomioIndefinido(double coeficiente, int exponente, String variable) {
        // Nueva integral: (coeficiente / (exponente + 1)) * variable^(exponente + 1) + C
        int nuevoExponente = exponente + 1;
        double nuevoCoeficiente = coeficiente / nuevoExponente;
        
        // Formato de salida
        if (nuevoExponente == 1) {
             return nuevoCoeficiente + variable + " + C"; // Si el exponente es 1
        } else {
            return nuevoCoeficiente + variable + "^" + nuevoExponente + " + C";
        }
    }
    
    // Método para calcular la integral definida (ej. integral de ax^n de a hasta b)
    // Usaremos el Teorema Fundamental del Cálculo (F(b) - F(a))
    public double integrarPolinomioDefinido(double coeficiente, int exponente, double limiteInferior, double limiteSuperior) {
        // El nuevo exponente es siempre (exponente + 1)
        int nuevoExponente = exponente + 1;
        double nuevoCoeficiente = coeficiente / nuevoExponente;
        
        // F(x) = nuevoCoeficiente * x^nuevoExponente
        
        // F(b)
        double resultadoSuperior = nuevoCoeficiente * Math.pow(limiteSuperior, nuevoExponente);
        
        // F(a)
        double resultadoInferior = nuevoCoeficiente * Math.pow(limiteInferior, nuevoExponente);
        
        // F(b) - F(a)
        return resultadoSuperior - resultadoInferior;
    }
    
    public static void main(String args[]) {
        /* * Esto asegura que la GUI se cree y muestre de forma segura
         * en el Event Dispatch Thread (EDT) de Swing.
         */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // Crea e inicializa el objeto de tu formulario y lo hace visible
                new CalculadoraGUI().setVisible(true);
            }
        });
    }
}