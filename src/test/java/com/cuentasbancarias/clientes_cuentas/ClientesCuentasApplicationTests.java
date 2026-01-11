package com.cuentasbancarias.clientes_cuentas;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.cuentasbancarias.clientes_cuentas.infraestructura.controlador.dto.ActualizarSaldoDTO;
import com.cuentasbancarias.clientes_cuentas.infraestructura.controlador.dto.CrearCuentaDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.*;
		import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
		import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class BancoControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	//Validamos GET /clientes
	@Test
	@DisplayName("GET /clientes -> Devuelve lista con 5 clientes")
	void obtenerTodosLosClientes() throws Exception {
		mockMvc.perform(get("/clientes"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(5)))  //Debería haber 5 clientes añadidos
				.andExpect(jsonPath("$[0].dni", is("11111111A"))); // Verificamos que el primero es Juan
	}

	//Validamos GET /clientes/mayores-de-edad
	@Test
	@DisplayName("GET /clientes/mayores-de-edad -> Devuelve solo los adultos")
	void obtenerMayoresDeEdad() throws Exception {
		// Elena (2010) es menor de edad. Los otros 4 son mayores.
		mockMvc.perform(get("/clientes/mayores-de-edad"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(4))); // 5 total - 1 menor = 4
	}

	//Validamos GET /clientes/con-cuenta-superior-a/{cantidad}
	@Test
	@DisplayName("GET /clientes/saldo-superior -> Filtra correctamente por suma total")
	void obtenerClientesConSaldoSuperior() throws Exception {
		// Si filtramos por > 100,000, deberían salir 2 clientes.
		mockMvc.perform(get("/clientes/con-cuenta-superior-a/100000"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(2)));
	}

	//Validamos POST /cuentas (Cliente existente)
	@Test
	@DisplayName("POST /cuentas -> Crea cuenta para cliente existente")
	void crearCuentaClienteExistente() throws Exception {
		CrearCuentaDTO request = new CrearCuentaDTO();
		request.setDniCliente("11111111A");
		request.setTipoCuenta("AHORRO_TEST");
		request.setTotal(500.0);

		mockMvc.perform(post("/cuentas")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.tipoCuenta", is("AHORRO_TEST")))
				.andExpect(jsonPath("$.total", is(500.0)));
	}

	//Validamos POST /cuentas (Cliente Nuevo - Debe crearse automático)
	@Test
	@DisplayName("POST /cuentas -> Crea cuenta y cliente nuevo si no existe")
	void crearCuentaClienteNuevo() throws Exception {
		String dniNuevo = "99999999Z";

		CrearCuentaDTO request = new CrearCuentaDTO();
		request.setDniCliente(dniNuevo);
		request.setTipoCuenta("NUEVA_CUENTA");
		request.setTotal(1000.0);

		mockMvc.perform(post("/cuentas")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.cliente.dni", is(dniNuevo))) // Verificamos que el cliente se creó
				.andExpect(jsonPath("$.total", is(1000.0)));
	}

	//Validamos PUT /cuentas/{id}
	@Test
	@DisplayName("PUT /cuentas/{id} -> Actualiza el saldo")
	void actualizarSaldo() throws Exception {
		// Actualizamos la cuenta ID 1
		ActualizarSaldoDTO request = new ActualizarSaldoDTO();
		request.setTotal(999999.0);

		mockMvc.perform(put("/cuentas/1")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id", is(1)))
				.andExpect(jsonPath("$.total", is(999999.0)));
	}

	//Validamos GET /clientes/{dni}
	@Test
	@DisplayName("GET /clientes/{dni} -> Encuentra cliente específico")
	void obtenerClientePorDni() throws Exception {
		mockMvc.perform(get("/clientes/11111111A"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.nombre", is("Juan")));
	}

	// Validamos 404 si el cliente no existe
	@Test
	@DisplayName("GET /clientes/{dni} -> 404 si no existe")
	void obtenerClienteNoExistente() throws Exception {
		mockMvc.perform(get("/clientes/DNI_FALSO"))
				.andExpect(status().isNotFound());
	}
}
