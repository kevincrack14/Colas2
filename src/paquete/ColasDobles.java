
package paquete;


import javax.swing.JOptionPane;



public class ColasDobles {
    public static void main(String[] args) {
        Nodo frente = null; // inicio de la cola
        Nodo fin = null;    // final de la cola
        byte op = 0;

        while (op != 5) {
            op = Byte.parseByte(JOptionPane.showInputDialog("""
                    Digite una opción:
                    1. Insertar (Encolar)
                    2. Eliminar (Desencolar)
                    3. Mostrar
                    4. Insertar en medio de dos valores
                    5. Salir
                    """));

            switch (op) {
                case 1 -> {
                    String valor = JOptionPane.showInputDialog("Digite el valor (String):");
                    Nodo nuevo = new Nodo(valor);
                    if (frente == null) {
                        // Si la cola está vacía
                        frente = nuevo;
                        fin = nuevo;
                    } else {
                        // Enlazar el nuevo nodo al final
                        fin.sig = nuevo;
                        nuevo.ant = fin;
                        fin = nuevo;
                    }
                }

                case 2 -> {
                    if (frente != null) {
                        JOptionPane.showMessageDialog(null, "Se eliminó: " + frente.dato);
                        frente = frente.sig;
                        if (frente != null) {
                            frente.ant = null; // el nuevo frente no tiene anterior
                        } else {
                            fin = null; // la cola quedó vacía
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Underflow - cola vacía");
                    }
                }

                case 3 -> {
                    if (frente != null) {
                        Nodo aux = frente;
                        String salida = "Recorrido hacia adelante (sig):\n";
                        while (aux != null) {
                            salida += "[" + aux.dato + "]";
                            if (aux.sig != null) salida += " ⇄ ";
                            aux = aux.sig;
                        }

                        salida += "\n\nRecorrido hacia atrás (ant):\n";
                        aux = fin;
                        while (aux != null) {
                            salida += "[" + aux.dato + "]";
                            if (aux.ant != null) salida += " ⇄ ";
                            aux = aux.ant;
                        }

                        JOptionPane.showMessageDialog(null, salida);
                    } else {
                        JOptionPane.showMessageDialog(null, "Cola vacía");
                    }
                }

                case 4 -> {
                    if (frente == null || frente.sig == null) {
                        JOptionPane.showMessageDialog(null, "No hay suficientes elementos para insertar en medio.");
                    } else {
                        String valor1 = JOptionPane.showInputDialog("Ingrese el primer valor de referencia:");
                        String valor2 = JOptionPane.showInputDialog("Ingrese el segundo valor de referencia:");
                        String nuevoValor = JOptionPane.showInputDialog("Ingrese el valor a insertar en medio:");

                        Nodo aux = frente;
                        boolean insertado = false;

                        while (aux != null && aux.sig != null) {
                            if (aux.dato.equals(valor1) && aux.sig.dato.equals(valor2)) {
                                Nodo nuevo = new Nodo(nuevoValor);

                                // Enlazar el nuevo nodo
                                nuevo.sig = aux.sig;
                                nuevo.ant = aux;
                                aux.sig.ant = nuevo;
                                aux.sig = nuevo;

                                insertado = true;
                                break;
                            }
                            aux = aux.sig;
                        }

                        if (insertado) {
                            JOptionPane.showMessageDialog(null, "Se insertó " + nuevoValor + " entre " + valor1 + " y " + valor2);
                        } else {
                            JOptionPane.showMessageDialog(null, "No se encontró esa posición (valores consecutivos no encontrados).");
                        }
                    }
                }

                case 5 -> JOptionPane.showMessageDialog(null, "Gracias, programa finalizado");

                default -> JOptionPane.showMessageDialog(null, "Opción no válida");
            }
        }
    }
}
