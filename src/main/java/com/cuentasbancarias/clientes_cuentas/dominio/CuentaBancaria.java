package com.cuentasbancarias.clientes_cuentas.dominio;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
        import lombok.*;

/****
 *  Entidad JPA relacionada con la tabla CUENTAS_BANCARIAS de BD
 ****/
@Entity
@Table(name = "CUENTAS_BANCARIAS")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CuentaBancaria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipoCuenta;
    private Double total;


    @ManyToOne
    @JoinColumn(name = "dni_cliente")
    @JsonIgnoreProperties("cuentas")
    private Cliente cliente;
}
