package com.cuentasbancarias.clientes_cuentas.infraestructura.persistencia;

import com.cuentasbancarias.clientes_cuentas.dominio.CuentaBancaria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/****
 *  Interfaz que provee las funciones de acceso a datos de la tabla CUENTAS_BANCARIAS
 ****/
@Repository
public interface CuentaBancariaRepository extends JpaRepository<CuentaBancaria, Long> {
}