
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

    public Flower() {}

    public Flower(String name, int qtdFlowers, String type) {
        this.name = name;
        this.qtdFlowers = qtdFlowers;
        this.type = type;
    }
}