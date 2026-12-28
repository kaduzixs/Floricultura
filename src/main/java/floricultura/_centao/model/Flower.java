package floricultura._centao.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "flower")
@Getter
@Setter
public class Flower {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "qtd_flowers")
    private int qtdFlowers;

    @Column(name = "type")
    private String type;

    public Flower() {
    }

    public Flower(String name, int qtdFlowers, String type) {
        this.name = name;
        this.qtdFlowers = qtdFlowers;
        this.type = type;
    }
}
