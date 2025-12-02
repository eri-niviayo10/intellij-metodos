package Calculos;
import java.util.Scanner;
public class CalculosEnvios {
    // --- 1. FUNCIÓN: validarPeso(double peso) ---
    // Verifica que el peso sea > 0 y <= 50 kg[cite: 1, 13, 14].
    public static boolean validarPeso(double peso) {
        return peso > 0 && peso <= 50;
    }

    // --- 2. FUNCIÓN: calcularTarifaBase(double peso) ---
    // Determina la tarifa inicial según el rango de peso[cite: 18, 20, 21].
    // Se usa if/else porque los rangos son mutuamente excluyentes[cite: 26].
    public static double calcularTarifaBase(double peso) {
        if (peso <= 1.0) { // 0-1 kg, 5 USD [cite: 22]
            return 5.0;
        } else if (peso <= 5.0) { // 1-5 kg, 10 USD [cite: 23]
            return 10.0;
        } else if (peso <= 20.0) { // 5-20 kg, 20 USD [cite: 24]
            return 20.0;
        } else { // 20-50 kg, 50 USD [cite: 25]
            return 50.0;
        }
    }

    // --- 3. FUNCIÓN: calcularRecargoDistancia(int km) ---
    // Agrega recargo según la distancia del envío[cite: 27, 28].
    public static double calcularRecargoDistancia(int km) {
        // Se usa if/else para decidir el rango[cite: 33].
        if (km < 10) { // < 10 km, 0 recargo [cite: 29]
            return 0.0;
        } else if (km <= 50) { // 10-50 km, 5 recargo [cite: 30]
            return 5.0;
        } else if (km <= 200) { // 50-200 km, 15 recargo [cite: 31]
            return 15.0;
        } else { // > 200 km, 30 recargo [cite: 32]
            return 30.0;
        }
    }

    // --- 4. FUNCIÓN: calcularRecargoTipo(String tipo) ---
    // Determina un recargo según el tipo de envío[cite: 34, 35].
    public static double calcularRecargoTipo(String tipo) {
        // Se usa switch porque son casos exactos[cite: 40].
        switch (tipo.toLowerCase()) {
            case "normal": // 0 recargo [cite: 37]
                return 0.0;
            case "express": // 15 recargo [cite: 38]
                return 15.0;
            case "prioritario": // 30 recargo [cite: 39]
                return 30.0;
            default: // Valor inválido para el control en main
                return -1.0;
        }
    }

    // --- 5. FUNCIÓN: generarResumen(...) ---
    // Construye un texto final con todos los cálculos y retorna un String[cite: 41, 50].
    public static String generarResumen(double tarifaBase, double recargoDistancia, double recargoTipo) {
        double totalFinal = tarifaBase + recargoDistancia + recargoTipo;

        // Generar la línea separadora (30 guiones) usando un for[cite: 51, 52].
        String separador = "";
        for (int i = 0; i < 30; i++) {
            separador += "-";
        }

        // Concatenar todos los valores de forma clara[cite: 53].
        String resumen = separador + "\n";
        resumen += "RESUMEN DEL CÁLCULO DE ENVÍO\n";
        resumen += separador + "\n";
        resumen += String.format("Tarifa Base por Peso:          $%.2f USD\n", tarifaBase); // Debe incluir tarifa base [cite: 45]
        resumen += String.format("Recargo por Distancia:         $%.2f USD\n", recargoDistancia); // Debe incluir recargo por distancia [cite: 46]
        resumen += String.format("Recargo por Tipo de Envío:     $%.2f USD\n", recargoTipo); // Debe incluir recargo por tipo [cite: 47]
        resumen += separador + "\n";
        resumen += String.format("TOTAL FINAL DEL ENVÍO:         $%.2f USD\n", totalFinal); // Debe incluir total final [cite: 48]
        resumen += separador;

        return resumen;
    }

    // --- 6. LÓGICA DEL MAIN (Controlador de Flujo) ---
    // El main solo debe pedir datos y llamar al cálculo final[cite: 7, 55, 66].
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Pedir peso y Validar usando do-while [cite: 56, 57]
        double peso = 0;
        do {
            System.out.print("Ingrese el peso del paquete (kg, máx 50): ");
            if (scanner.hasNextDouble()) {
                peso = scanner.nextDouble();
                if (!validarPeso(peso)) { // Repetir hasta que validar Peso() dé true [cite: 58]
                    System.out.println("ERROR: El peso debe ser > 0 y <= 50 kg.");
                }
            } else {
                System.out.println("ERROR: Ingrese un valor numérico válido para el peso.");
                scanner.next();
                peso = -1; // Fuerza la repetición
            }
        } while (!validarPeso(peso));

        // 2. Pedir distancia [cite: 59]
        int distancia = 0;
        do {
            System.out.print("Ingrese la distancia de entrega (km, entero positivo): ");
            if (scanner.hasNextInt()) {
                distancia = scanner.nextInt();
                if (distancia < 1) { // Puede ser cualquier entero positivo[cite: 60].
                    System.out.println("ERROR: La distancia debe ser un número entero positivo.");
                }
            } else {
                System.out.println("ERROR: Ingrese un número entero válido para la distancia.");
                scanner.next();
                distancia = 0;
            }
        } while (distancia < 1);
        scanner.nextLine();

        // 3. Pedir tipo de envío y Validar con do-while [cite: 61]
        String tipoEnvio;
        double recargoTipo = 0;
        do {
            System.out.print("Ingrese el tipo de envío (normal, express, prioritario): ");
            tipoEnvio = scanner.nextLine();
            recargoTipo = calcularRecargoTipo(tipoEnvio);
            if (recargoTipo == -1.0) { // Repetir hasta que calcularRecargoTipo() no retorne un valor inválido[cite: 62].
                System.out.println("ERROR: Tipo de envío inválido. Por favor, use 'normal', 'express' o 'prioritario'.");
            }
        } while (recargoTipo == -1.0);

        // --- CÁLCULOS INTERMEDIOS ---
        double tarifaBase = calcularTarifaBase(peso);
        double recargoDistancia = calcularRecargoDistancia(distancia);

        // 4. Llamar a generarResumen(...) y Guardar el resultado en una variable[cite: 63, 64].
        String resumenFinal = generarResumen(tarifaBase, recargoDistancia, recargoTipo);

        // 5. Imprimir el resumen final[cite: 65].
        System.out.println("\n" + resumenFinal);

        scanner.close();
    }
}
