import java.util.Stack;

public class Pila {


    public boolean estaBalanceado(String codigo) {
        Stack<Character> pilaSimbolos = new Stack<>();

        for (char simboloActual : codigo.toCharArray()) {
            if (simboloActual == '(' || simboloActual == '{' || simboloActual == '[') {
                pilaSimbolos.push(simboloActual); // Guardamos apertura
            } else if (simboloActual == ')' || simboloActual == '}' || simboloActual == ']') {
                if (pilaSimbolos.isEmpty()) return false; // Cierre sin apertura
                char simboloTope = pilaSimbolos.pop(); // Sacamos el tope
                if ((simboloActual == ')' && simboloTope != '(') ||
                        (simboloActual == '}' && simboloTope != '{') ||
                        (simboloActual == ']' && simboloTope != '[')) {
                    return false; // No coincide → código no balanceado
                }
            }
        }

        return pilaSimbolos.isEmpty(); // Si pila vacía → código balanceado
    }


    public int contarAperturas(String codigo, char simboloApertura) {
        int contador = 0;
        for (char simboloActual : codigo.toCharArray()) {
            if (simboloActual == simboloApertura) contador++;
        }
        return contador;
    }
}
