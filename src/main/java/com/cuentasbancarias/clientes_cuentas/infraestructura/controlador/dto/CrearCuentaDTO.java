package com.cuentasbancarias.clientes_cuentas.infraestructura.controlador.dto;

import lombok.Data;

/**
 * DTO para recibir los datos de creación de una cuenta.
 */
@Data
public class CrearCuentaDTO {
    private String dniCliente;
    private String tipoCuenta;
    private Double total;
}
