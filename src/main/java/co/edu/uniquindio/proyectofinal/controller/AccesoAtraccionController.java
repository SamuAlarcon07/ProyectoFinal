package co.edu.uniquindio.proyectofinal.controller;

import co.edu.uniquindio.proyectofinal.model.Atraccion;
import co.edu.uniquindio.proyectofinal.model.Visitante;

public class AccesoAtraccionController {

    public String validarAcceso(Atraccion a, Visitante v) {

        if (a.getEstado() != co.edu.uniquindio.proyectofinal.model.EstadoAtraccion.ACTIVA) {
            return "❌ Atracción no está activa";
        }

        if (v.getEdad() < a.getEdadMinima()) {
            return "❌ No cumple edad mínima";
        }

        if (v.getEstatura() < a.getAlturaMinima()) {
            return "❌ No cumple estatura mínima";
        }

        if (v.getSaldoVirtual() < a.getCostoAdicional()) {
            return "❌ Saldo insuficiente";
        }

        return "✅ Acceso permitido";
    }
}