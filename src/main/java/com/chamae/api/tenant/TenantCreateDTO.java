package com.chamae.api.tenant;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;



public record TenantCreateDTO(
                              @NotBlank(message = "obrigatório e não pode ser vazio/espaços em branco.")
                              String name ,

                              @NotBlank(message = "obrigatório e não pode ser vazio/espaços em branco.")
                              String slug,

                              @NotNull(message = "O ticket médio é obrigatório.")
                              @Positive(message = "O ticket médio deve ser maior que zero.")
                              BigDecimal averageTicket,

                              @NotNull(message = "obrigatório.")
                              BusinessSegment segment,

                              @NotNull(message = "obrigatório.")
                              ToneOfVoice toneOfVoice,

                              @Size(max = 2000, message = "Passou limite maximo de caracteres o limite maximo são 2 mil ")
                              String businessRules ) { }
