package org.cours.backendejb.dto.pos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO pour les informations de session de caisse
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CaisseSessionDTO {
    
    // Informations de l'association
    private Integer idConnexion;
    private Integer idCaisse;
    private String heurdebut;
    private String heurfin;
    private BigDecimal montantinitial;
    private BigDecimal montantfinal;
    private LocalDate date;
    
    // Informations de la caisse
    private String statutCaisse;
    private LocalDate dateouverture;
    private LocalDate datefermeture;
    
    // Informations de la boutique
    private Integer idBoutique;
    private String nomBoutique;
    private String codeBoutique;
}
