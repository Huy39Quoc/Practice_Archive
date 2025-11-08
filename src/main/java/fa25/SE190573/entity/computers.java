package fa25.SE190573.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "computers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class computers {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "computer_id")
    private int computer_id;

    @Column(name = "computer_model", length = 100, nullable = false)
    private String computer_model;

    @Column(name = "type", length = 50, nullable = false)
    private String type;

    @Column(name = "production_year")
    private int production_year;

    @Column(name = "price")
    private double price;

    @ManyToOne
    @JoinColumn(name = "manufacturer_id")
    private manufacturers manufacturers_id;

    public computers(String computer_model, String type, int production_year, double price, manufacturers manufacturers_id) {
        this.computer_model = computer_model;
        this.type = type;
        this.production_year = production_year;
        this.price = price;
        this.manufacturers_id = manufacturers_id;
    }
}
