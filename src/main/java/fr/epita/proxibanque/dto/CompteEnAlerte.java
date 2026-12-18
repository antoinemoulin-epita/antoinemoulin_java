package fr.epita.proxibanque.dto;

import java.math.BigDecimal;

public record CompteEnAlerte(String numero, String titulaire, BigDecimal solde) {
}
