package com.cuentasbancarias.clientes_cuentas.infraestructura.controlador.dto;

import lombok.Data;

/**
 * DTO para recibir el nuevo saldo en una actualización.
 */
@Data
public class ActualizarSaldoDTO{
    private Double total;
}
