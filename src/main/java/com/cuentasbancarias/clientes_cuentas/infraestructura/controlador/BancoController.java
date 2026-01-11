package com.cuentasbancarias.clientes_cuentas.infraestructura.controlador;

import com.cuentasbancarias.clientes_cuentas.aplicacion.BancoService;
import com.cuentasbancarias.clientes_cuentas.dominio.Cliente;
import com.cuentasbancarias.clientes_cuentas.dominio.CuentaBancaria;
import com.cuentasbancarias.clientes_cuentas.infraestructura.controlador.dto.ActualizarSaldoDTO;
import com.cuentasbancarias.clientes_cuentas.infraestructura.controlador.dto.CrearCuentaDTO;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/****
 * Controlador REST que expone los endpoints de la API..
 ****/
@RestController
@RequestMapping
@RequiredArgsConstructor
public class BancoController {

    private final BancoService bancoService;

    /****
     * Funcion de la API que obtiene la lista de todos los clientes.
     * Metodo HTTP: GET /clientes
     * @return Lista de clientes.
     ****/
    @GetMapping("/clientes")
    public ResponseEntity<List<Cliente>> getClientes() {
        return ResponseEntity.ok(bancoService.obtenerClientes());
    }

    /****
     * Funcion de la API que obtiene la lista de los clientes mayores de edad.
     * Metodo HTTP: GET /clientes/mayores-de-edad
     * @return Lista de clientes mayores de edad.
     ****/
    @GetMapping("/clientes/mayores-de-edad")
    public ResponseEntity<List<Cliente>> getClientesMayoresDeEdad() {
        return ResponseEntity.ok(bancoService.obtenerClientesMayoresDeEdad());
    }

    /****
     * Función de la API que obtiene la lista de los clientes cuyo saldo en cuenta sea superior a una canidad dada.
     * Metodo HTTP: GET /clientes/con-cuenta-superior-a/{cantidad}
     * @param cantidad  Cantidad minima de los clientes listados.
     * @return Lista de clientes cuyo saldo en cuenta es superior a la cantidad dada.
     ****/
    @GetMapping("/clientes/con-cuenta-superior-a/{cantidad}")
    public ResponseEntity<List<Cliente>> getClientesPorCuentaSuperior(@PathVariable Double cantidad) {
        return ResponseEntity.ok(bancoService.obtenerClientesPorCuentaSuperior(cantidad));
    }

    /****
     * Función de la API que crea una cuenta. Si el cliente existe, se le asocia la nueva cuenta.
     * Si no, se crea el cliente automáticamente y se le asocia la cuenta.
     * Metodo HTTP: POST /cuentas
     * @param request JSON con dniCliente, tipoCuenta y total.
     * @return Cuenta creada.
     ****/
    @PostMapping("/cuentas")
    public ResponseEntity<CuentaBancaria> crearCuenta(@RequestBody CrearCuentaDTO request) {
        CuentaBancaria cuenta = bancoService.crearCuenta(
                request.getDniCliente(),
                request.getTipoCuenta(),
                request.getTotal()
        );
        return ResponseEntity.ok(cuenta);
    }

    /****
     * Función de la API que devuelve un cliente con el DNI indicado.
     * Metodo HTTP: GET /clientes/{dni}
     * @param dni DNI por el que se quiere buscar al cliente.
     * @return El cliente con el DNI indicado (si existe).
     ****/
    @GetMapping("/clientes/{dni}")
    public ResponseEntity<Cliente> getClientePorDni(@PathVariable String dni) {
        return bancoService.obtenerClientePorDni(dni)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /****
     * Función de la API que actualiza el saldo de una cuenta bancaria existente.
     * Metodo HTTP: PUT /cuentas/{idCuenta}
     * @param idCuenta Identificador de la cuenta a modificar.
     * @param request JSON con el nuevo saldo.
     * @return Cuenta bancaria con el saldo actualizado.
     ****/
    @PutMapping("/cuentas/{idCuenta}")
    public ResponseEntity<CuentaBancaria> actualizarSaldo(@PathVariable Long idCuenta, @RequestBody ActualizarSaldoDTO request) {
        return bancoService.actualizarSaldo(idCuenta, request.getTotal())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}
