package fa25.SE190573.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "manufacturers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class manufacturers {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "manufacturer_id")
    private int manufacturer_id;

    @Column(name = "manufacturer_name", length = 100, nullable = false, unique = true)
    private String manufacturer_name;

    @Column(name = "country", length = 100)
    private String country;

    public manufacturers(String manufacturer_name, String country) {
        this.manufacturer_name = manufacturer_name;
        this.country = country;
    }

    @OneToMany(mappedBy = "manufacturers_id")
    private List<computers> manu = new ArrayList<>();
}
