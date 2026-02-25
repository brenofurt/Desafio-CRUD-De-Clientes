package com.devsuperior.crudDeClientes.dto;

import com.devsuperior.crudDeClientes.entities.Client;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class ClientDTO {
    private Long id;
    @Size(min = 3, max = 80, message = "Nome precisa ter de 3 a 80 caracteres")
    @NotBlank(message = "Campo requirido")
    private String name;
    @NotBlank(message = "Campo requirido")
    private String cpf;
    @NotNull(message = "Campo requirido")
    @Positive(message = "Renda deve ser positiva")
    private Double income;
    @NotNull(message = "Campo requirido")
    @PastOrPresent(message = "Data não pode ser futura")
    private LocalDate birthDate;
    @PositiveOrZero(message = "Quantidade de filhos não pode ser negativa")
    @NotNull(message = "Campo requirido")
    private Integer children;

    public ClientDTO() {}

    public ClientDTO(Long id, String name, String cpf, Double income, LocalDate birthDate, Integer children) {
        this.id = id;
        this.name = name;
        this.cpf = cpf;
        this.income = income;
        this.birthDate = birthDate;
        this.children = children;
    }

    public ClientDTO(Client client) {
        id = client.getId();
        name = client.getName();
        cpf = client.getCpf();
        income = client.getIncome();
        birthDate = client.getBirthDate();
        children = client.getChildren();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCpf() {
        return cpf;
    }

    public Double getIncome() {
        return income;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public Integer getChildren() {
        return children;
    }
}
