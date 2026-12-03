/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2;

import javax.swing.JOptionPane;

/**
 *
 * @author lucianaulloa
 */
public class Habitacion {

    // atributos de cada habitacion
    private int numeroHabitacion = 0;
    private TipoHabitacion tipo;
    private int precioHabitacion = 0;
    private EstadoHabitacion estado;
    private PisoHabitacion piso;

    // constructor vacio
    public Habitacion() {
    }

    // constructor con parametros
    public Habitacion(int numeroHabitacion, TipoHabitacion tipo, int precioHabitacion, EstadoHabitacion estado, PisoHabitacion piso) {
        this.numeroHabitacion = numeroHabitacion;
        this.tipo = tipo;
        this.precioHabitacion = precioHabitacion;
        this.estado = estado;
        this.piso = piso;
    }

    // getters y setters
    public int getNumeroHabitacion() {
        return numeroHabitacion;
    }

    public void setNumeroHabitacion(int numeroHabitacion) {
        this.numeroHabitacion = numeroHabitacion;
    }

    public TipoHabitacion getTipo() {
        return tipo;
    }

    public void setTipo(TipoHabitacion tipo) {
        this.tipo = tipo;
    }

    public int getPrecioHabitacion() {
        return precioHabitacion;
    }

    public void setPrecioHabitacion(int precioHabitacion) {
        this.precioHabitacion = precioHabitacion;
    }

    public EstadoHabitacion getEstado() {
        return estado;
    }

    public void setEstado(EstadoHabitacion estado) {
        this.estado = estado;
    }

    public PisoHabitacion getPiso() {
        return piso;
    }

    public void setPiso(PisoHabitacion piso) {
        this.piso = piso;
    }

    // arranca la precarga y el menu principal
    public void iniciarSistema() {
        Habitacion[][] habitaciones = new Habitacion[3][3];
        precargarHabitaciones(habitaciones);
        mostrarMenu(habitaciones);
    }

    // precarga las habitaciones organizadas por piso y numeradas secuencialmente
    public void precargarHabitaciones(Habitacion[][] habitaciones) {
        
        for (int fila = 0; fila < habitaciones.length; fila++) {
            PisoHabitacion pisoActual = PisoHabitacion.A;
            
            if (fila == 1) {
                pisoActual = PisoHabitacion.B;
            } else if (fila >= 2) {
                pisoActual = PisoHabitacion.C;
            }

            for (int col = 0; col < habitaciones[fila].length; col++) {
                int numHab = (fila + 1) * 100 + (col + 1);

                TipoHabitacion tipoHab = TipoHabitacion.SIMPLE;
                int precioHab = 40;
                if (col % 2 != 0) {
                    tipoHab = TipoHabitacion.DOBLE;
                    precioHab = 60;
                }

                EstadoHabitacion estadoHab = EstadoHabitacion.LIMPIA;
                if (fila == 0 && col == 2) {
                    estadoHab = EstadoHabitacion.OCUPADA;
                } else if (col == habitaciones[fila].length - 1) {
                    estadoHab = EstadoHabitacion.SUCIA;
                }

                habitaciones[fila][col] = new Habitacion(numHab, tipoHab, precioHab, estadoHab, pisoActual);
            }
        }
    }

    // menu principal del sistema
    public void mostrarMenu(Habitacion[][] habitaciones) {
        int respuesta = 0;

        do {
            respuesta = Integer.parseInt(JOptionPane.showInputDialog(
                    "bienvenido al sistema administrador del hotel\n"
                    + "digite\n"
                    + "1 - ver habitaciones\n"
                    + "2 - modificar habitacion\n"
                    + "3 - resumen del hotel\n"
                    + "4 - salir del sistema"
            ));

            switch (respuesta) {
                case 1:
                    JOptionPane.showMessageDialog(null, "ingresando al modulo de mostrar habitacion...");
                    mostrarHabitacion(habitaciones);
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, "ingresando al modulo de modificar habitacion...");
                    modificarHabitacion(habitaciones);
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "ingresando al modulo del resumen del hotel...");
                    mostrarResumen(habitaciones);
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null, "saliendo del sistema...");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "opcion digitada es incorrecta...");
                    break;
            }
        } while (respuesta != 4);
    }

    // muestra todas las habitaciones con su numero, tipo, precio y estado
    public void mostrarHabitacion(Habitacion[][] habitaciones) {
        String reporte = "estado de habitaciones del hotel\n\n";

        for (int fila = 0; fila < habitaciones.length; fila++) {
            reporte = reporte + "--- piso " + (fila + 1) + " ---\n";
            for (int col = 0; col < habitaciones[fila].length; col++) {
                Habitacion h = habitaciones[fila][col];
                reporte = reporte
                        + "hab " + h.getNumeroHabitacion()
                        + " | tipo: " + h.getTipo()
                        + " | precio: $" + h.getPrecioHabitacion()
                        + " | estado: " + h.getEstado()
                        + "\n";
            }
            reporte = reporte + "\n";
        }

        JOptionPane.showMessageDialog(null, reporte);
    }

    // modifica estado, tipo y precio de una habitacion buscada por numero
    public void modificarHabitacion(Habitacion[][] habitaciones) {
        int numeroBuscado = Integer.parseInt(JOptionPane.showInputDialog("digite el numero de habitacion a modificar:"));
        boolean encontrada = false;

        for (int fila = 0; fila < habitaciones.length; fila++) {
            for (int col = 0; col < habitaciones[fila].length; col++) {
                Habitacion h = habitaciones[fila][col];
                if (h.getNumeroHabitacion() == numeroBuscado) {
                    encontrada = true;

                    int opEstado = Integer.parseInt(JOptionPane.showInputDialog(
                            "nuevo estado para hab " + numeroBuscado + ":\n1 - LIMPIA\n2 - OCUPADA\n3 - SUCIA"
                    ));
                    if (opEstado == 1) {
                        h.setEstado(EstadoHabitacion.LIMPIA);
                    } else if (opEstado == 2) {
                        h.setEstado(EstadoHabitacion.OCUPADA);
                    } else if (opEstado == 3) {
                        h.setEstado(EstadoHabitacion.SUCIA);
                    }

                    int opTipo = Integer.parseInt(JOptionPane.showInputDialog(
                            "nuevo tipo para hab " + numeroBuscado + ":\n1 - SIMPLE\n2 - DOBLE"
                    ));
                    if (opTipo == 2) {
                        h.setTipo(TipoHabitacion.DOBLE);
                    } else {
                        h.setTipo(TipoHabitacion.SIMPLE);
                    }

                    int nuevoPrecio = Integer.parseInt(JOptionPane.showInputDialog(
                            "nuevo precio por noche para hab " + numeroBuscado + ":"
                    ));
                    h.setPrecioHabitacion(nuevoPrecio);

                    JOptionPane.showMessageDialog(null, "habitacion " + numeroBuscado + " actualizada con exito.");
                }
            }
        }

        if (encontrada == false) {
            JOptionPane.showMessageDialog(null, "no se encontro la habitacion numero " + numeroBuscado);
        }
    }

    // calcula cantidades, porcentajes por estado y ganancia de habitaciones ocupadas
    public void mostrarResumen(Habitacion[][] habitaciones) {
        int libres = 0;
        int ocupadas = 0;
        int sucias = 0;
        int gananciaActual = 0;
        int totalHabitaciones = 0;

        for (int fila = 0; fila < habitaciones.length; fila++) {
            for (int col = 0; col < habitaciones[fila].length; col++) {
                Habitacion h = habitaciones[fila][col];
                totalHabitaciones = totalHabitaciones + 1;

                if (h.getEstado() == EstadoHabitacion.LIMPIA) {
                    libres = libres + 1;
                } else if (h.getEstado() == EstadoHabitacion.OCUPADA) {
                    ocupadas = ocupadas + 1;
                    gananciaActual = gananciaActual + h.getPrecioHabitacion();
                } else if (h.getEstado() == EstadoHabitacion.SUCIA) {
                    sucias = sucias + 1;
                }
            }
        }

        double porcentajeLibres = 0.0;
        double porcentajeOcupadas = 0.0;
        double porcentajeSucias = 0.0;

        if (totalHabitaciones > 0) {
            porcentajeLibres = (libres * 100.0) / totalHabitaciones;
            porcentajeOcupadas = (ocupadas * 100.0) / totalHabitaciones;
            porcentajeSucias = (sucias * 100.0) / totalHabitaciones;
        }

        String resumen = "resumen general del hotel\n\n"
                + "total habitaciones: " + totalHabitaciones + "\n"
                + "libres (LIMPIA): " + libres + " (" + porcentajeLibres + "%)\n"
                + "ocupadas (OCUPADA): " + ocupadas + " (" + porcentajeOcupadas + "%)\n"
                + "sucias (SUCIA): " + sucias + " (" + porcentajeSucias + "%)\n\n"
                + "ganancia actual (habitaciones ocupadas): $" + gananciaActual;

        JOptionPane.showMessageDialog(null, resumen);
    }
}

