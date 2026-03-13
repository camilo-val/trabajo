package com.atuendos.util;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public final class InputUtils {
    private InputUtils() {
    }

    public static String readRequired(Scanner scanner, String label) {
        while (true) {
            System.out.print(label);
            String value = scanner.nextLine().trim();
            if (!value.isBlank()) {
                return value;
            }
            System.out.println("Este campo es obligatorio.");
        }
    }

    public static int readInt(Scanner scanner, String label) {
        while (true) {
            try {
                System.out.print(label);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número entero.");
            }
        }
    }

    public static double readDouble(Scanner scanner, String label) {
        while (true) {
            try {
                System.out.print(label);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número válido.");
            }
        }
    }

    public static boolean readBoolean(Scanner scanner, String label) {
        while (true) {
            System.out.print(label + " (S/N): ");
            String value = scanner.nextLine().trim().toUpperCase();
            if ("S".equals(value)) return true;
            if ("N".equals(value)) return false;
            System.out.println("Respuesta inválida. Use S o N.");
        }
    }

    public static LocalDate readDate(Scanner scanner, String label) {
        while (true) {
            try {
                System.out.print(label + " (yyyy-MM-dd): ");
                return LocalDate.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Fecha inválida. Use el formato yyyy-MM-dd.");
            }
        }
    }
}
