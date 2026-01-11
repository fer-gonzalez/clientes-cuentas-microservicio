package com.cuentasbancarias.clientes_cuentas.aplicacion;

import com.cuentasbancarias.clientes_cuentas.dominio.Cliente;
import com.cuentasbancarias.clientes_cuentas.dominio.CuentaBancaria;
import com.cuentasbancarias.clientes_cuentas.infraestructura.persistencia.ClienteRepository;
import com.cuentasbancarias.clientes_cuentas.infraestructura.persistencia.CuentaBancariaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/****
 * Servicio principal que gestiona la lógica de negocio para Clientes y Cuentas.
 ****/
@Service
@RequiredArgsConstructor
public class BancoService {

    private final ClienteRepository clienteRepository;
    private final CuentaBancariaRepository cuentaRepository;

    /****
     * Obtiene el listado completo de clientes registrados.
     * @return Lista de clientes con sus cuentas asociadas.
     ****/
    public List<Cliente> obtenerClientes() {
        return clienteRepository.findAll();
    }

    /**
     * Devuelve solo los clientes que son mayores de 18 años.
     * @return Lista de clientes mayores de edad.
     */
    public List<Cliente> obtenerClientesMayoresDeEdad() {
        return clienteRepository.findAll().stream()
                .filter(c -> {
                    int edad = Period.between(c.getFechaNacimiento(), LocalDate.now()).getYears();
                    return edad >= 18;
                })
                .collect(Collectors.toList());
    }

    /**
     * Devuelve solo los clientes cuyo saldo de la cuenta bancaria es superior a una cantidad dada.
     * @param cantidad Cantidad mínima que debe tener la cuenta
     * @return Lista de clientes cuya cuenta es superior a la cantidad dada.
     */
    public List<Cliente> obtenerClientesPorCuentaSuperior(Double cantidad) {
        return clienteRepository.findAll().stream()
                .filter(cliente -> {
                    double sumaTotal = cliente.getCuentas().stream()
                            .mapToDouble(CuentaBancaria::getTotal)
                            .sum();
                    return sumaTotal > cantidad;
                })
                .collect(Collectors.toList());
    }

    /****
     * Obtiene el cliente con el DNI indicado.
     * @param dni DNI por el que se filtra el cliente
     * @return Cliente (si existe) con el DNI indicado
     ****/
    public Optional<Cliente> obtenerClientePorDni(String dni) {
        return clienteRepository.findById(dni);
    }

    /****
     * Crea una cuenta bancaria nueva para un cliente.
     * @param dni DNI del cliente propietario de la cuenta.
     * @param tipoCuenta Tipo de la cuenta.
     * @param total Saldo de la cuenta.
     * @return Cuenta bancaria creada.
     ****/
    public CuentaBancaria crearCuenta(String dni, String tipoCuenta, Double total) {
        Cliente cliente = clienteRepository.findById(dni)
                .orElseGet(() -> {
                    Cliente nuevo = Cliente.builder()
                            .dni(dni)
                            .nombre("")
                            .apellido1("")
                            .fechaNacimiento(null)
                            .build();
                    return clienteRepository.save(nuevo);
                });

        CuentaBancaria nuevaCuenta = CuentaBancaria.builder()
                .cliente(cliente)
                .tipoCuenta(tipoCuenta)
                .total(total)
                .build();

        return cuentaRepository.save(nuevaCuenta);
    }

    /****
     * Actualiza el saldo de una cuenta.
     * @param idCuenta Identificador de la cuenta a actualizar.
     * @param nuevoTotal Nuevo saldo de la cuenta.
     * @return Cuenta bancaria con el saldo actualizado.
     ****/
    public Optional<CuentaBancaria> actualizarSaldo(Long idCuenta, Double nuevoTotal) {
        return cuentaRepository.findById(idCuenta).map(cuenta -> {
            cuenta.setTotal(nuevoTotal);
            return cuentaRepository.save(cuenta);
        });
    }
}