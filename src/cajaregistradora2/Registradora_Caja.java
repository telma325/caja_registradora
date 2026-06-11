package cajaregistradora2;

import javax.sound.sampled.*;
import java.io.*;
import java.util.*;

public class Registradora_Caja {

    // Método para reproducir sonido
    public static void reproducirSonido(String nombre) {
        try {
            InputStream is = Registradora_Caja.class.getResourceAsStream("/" + nombre);
            if (is == null) {
                System.out.println("⚠️ Sonido no encontrado: " + nombre);
                return;
            }
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(new BufferedInputStream(is));
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
            clip.drain();
        } catch (Exception e) {
            System.out.println("⚠️ Error al reproducir sonido: " + e.getMessage());
        }
    }

    // Clase interna para productos
    static class Producto {
        String nombre;
        double precio;
        String categoria;

        public Producto(String nombre, double precio, String categoria) {
            this.nombre = nombre;
            this.precio = precio;
            this.categoria = categoria;
        }
    }

    // Método principal
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Catálogo amplio y variado
        Map<Integer, Producto> catalogo = new LinkedHashMap<>();
        catalogo.put(101, new Producto("Pan", 0.50, "Alimentos"));
        catalogo.put(102, new Producto("Leche", 1.25, "Alimentos"));
        catalogo.put(103, new Producto("Huevos", 2.75, "Alimentos"));
        catalogo.put(104, new Producto("Queso", 3.40, "Alimentos"));
        catalogo.put(105, new Producto("Café", 2.10, "Bebidas"));
        catalogo.put(106, new Producto("Refresco Cola", 1.75, "Bebidas"));
        catalogo.put(107, new Producto("Agua Purificada", 0.60, "Bebidas"));
        catalogo.put(108, new Producto("Chocolate", 1.20, "Snacks"));
        catalogo.put(109, new Producto("Galletas", 1.10, "Snacks"));
        catalogo.put(110, new Producto("Pizza Congelada", 5.50, "Comida rápida"));
        catalogo.put(111, new Producto("Helado", 2.80, "Postres"));
        catalogo.put(112, new Producto("Arroz", 0.80, "Alimentos"));
        catalogo.put(113, new Producto("Frijoles", 1.50, "Alimentos"));
        catalogo.put(114, new Producto("Aceite", 4.00, "Alimentos"));
        catalogo.put(115, new Producto("Jabón", 0.90, "Limpieza"));
        catalogo.put(116, new Producto("Shampoo", 3.25, "Limpieza"));
        catalogo.put(117, new Producto("Laptop", 450.00, "Tecnología"));
        catalogo.put(118, new Producto("Teléfono Celular", 299.99, "Tecnología"));
        catalogo.put(119, new Producto("Audífonos", 25.00, "Tecnología"));
        catalogo.put(120, new Producto("Mouse Inalámbrico", 15.00, "Tecnología"));

        List<String> detalleCompra = new ArrayList<>();
        double subtotal = 0;
        boolean continuar = true;

        System.out.println("===== 🛒 SIMULADOR DE CAJA REGISTRADORA =====");

        while (continuar) {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Ver catálogo completo");
            System.out.println("2. Agregar producto al carrito");
            System.out.println("3. Finalizar compra");
            System.out.print("Seleccione una opción: ");

            if (!entrada.hasNextInt()) {
                System.out.println("⚠️ Entrada inválida. Intente de nuevo.");
                entrada.next();
                continue;
            }

            int opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("\n📦 Catálogo de productos:");
                    for (int codigo : catalogo.keySet()) {
                        Producto p = catalogo.get(codigo);
                        System.out.printf("%d - %-20s ($%.2f) [%s]%n", codigo, p.nombre, p.precio, p.categoria);
                    }
                    break;

                case 2:
                    System.out.print("\nIngrese el código del producto: ");
                    if (!entrada.hasNextInt()) {
                        System.out.println("⚠️ Código inválido.");
                        entrada.next();
                        break;
                    }
                    int codigo = entrada.nextInt();

                    if (catalogo.containsKey(codigo)) {
                        System.out.print("Cantidad: ");
                        if (!entrada.hasNextInt()) {
                            System.out.println("⚠️ Cantidad inválida.");
                            entrada.next();
                            break;
                        }
                        int cantidad = entrada.nextInt();

                        if (cantidad <= 0) {
                            System.out.println("⚠️ La cantidad debe ser mayor a 0.");
                            break;
                        }

                        Producto p = catalogo.get(codigo);
                        double totalProducto = p.precio * cantidad;
                        subtotal += totalProducto;

                        detalleCompra.add(p.nombre + " x" + cantidad + " = $" + String.format("%.2f", totalProducto));
                        System.out.println("✅ Agregado: " + p.nombre + " x" + cantidad + " = $" + String.format("%.2f", totalProducto));

                        reproducirSonido("cash.wav"); // 🔊 sonido
                    } else {
                        System.out.println("⚠️ Código inválido. Producto no encontrado.");
                    }
                    break;

                case 3:
                    double iva = subtotal * 0.13;
                    double total = subtotal + iva;

                    System.out.println("\n===== 🧾 FACTURA =====");
                    for (String linea : detalleCompra) {
                        System.out.println(linea);
                    }
                    System.out.println("Subtotal: $" + String.format("%.2f", subtotal));
                    System.out.println("IVA (13%): $" + String.format("%.2f", iva));
                    System.out.println("Total a pagar: $" + String.format("%.2f", total));

                    System.out.println("\nSeleccione método de pago:");
                    System.out.println("1. Efectivo");
                    System.out.println("2. Tarjeta");
                    System.out.println("3. Transferencia");
                    System.out.print("Opción: ");

                    if (!entrada.hasNextInt()) {
                        System.out.println("⚠️ Método inválido.");
                        entrada.next();
                        break;
                    }

                    int metodo = entrada.nextInt();
                    double pago = 0;
                    double cambio = 0;

                    switch (metodo) {
                        case 1:
                            System.out.print("Ingrese el monto entregado: ");
                            if (!entrada.hasNextDouble()) {
                                System.out.println("⚠️ Monto inválido.");
                                entrada.next();
                                break;
                            }
                            pago = entrada.nextDouble();
                            cambio = pago - total;
                            if (cambio < 0) {
                                System.out.println("⚠️ Monto insuficiente. Faltan $" + String.format("%.2f", Math.abs(cambio)));
                            } else {
                                System.out.println("💵 Cambio a devolver: $" + String.format("%.2f", cambio));
                            }
                            break;

                        case 2:
                            System.out.println("💳 Pago con tarjeta procesado exitosamente.");
                            pago = total;
                            break;

                        case 3:
                            System.out.println("🏦 Transferencia confirmada.");
                            pago = total;
                            break;

                        default:
                            System.out.println("⚠️ Método inválido. Se asume pago exacto.");
                            pago = total;
                    }

                    System.out.println("\n===== 🎟️ TICKET =====");
                    for (String linea : detalleCompra) {
                        System.out.println(linea);
                    }
                    System.out.println("Subtotal: $" + String.format("%.2f", subtotal));
                    System.out.println("IVA: $" + String.format("%.2f", iva));
                    System.out.println("Total: $" + String.format("%.2f", total));
                    System.out.println("Pago: $" + String.format("%.2f", pago));
                    System.out.println("Cambio: $" + String.format("%.2f", cambio));
                    System.out.println("🎉 ¡Gracias por su compra!");

                    reproducirSonido("cash.wav"); // 🔊 sonido

                    System.out.print("\n¿Desea realizar otra compra? (s/n): ");
                    String respuesta = entrada.next();
                    if (respuesta.equalsIgnoreCase("s")) {
                        detalleCompra.clear();
                        subtotal = 0;
                    } else {
                        System.out.println("👋 Saliendo del sistema. ¡Hasta luego!");
                        continuar = false;
                    }
                    break;

                default:
                    System.out.println("⚠️ Opción inválida. Intente de nuevo.");
            }
        }
        entrada.close();
    }
}
