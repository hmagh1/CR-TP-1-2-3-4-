package ma.formation.data.rest.tpdatarest.service.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Article {

    @Id
    @GeneratedValue
    private Long id;

    private String description;

    private Double price;

    private Double quantity;

    @ManyToOne
    @JoinColumn(name = "categorie_id")
    private Categorie categorie;
}
