package com.cuentasbancarias.clientes_cuentas.infraestructura.persistencia;

import com.cuentasbancarias.clientes_cuentas.dominio.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/****
 *  Interfaz que provee las funciones de acceso a datos de la tabla CLIENTES
 ****/
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, String> {
}
