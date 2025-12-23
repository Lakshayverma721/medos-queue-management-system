import java.time.LocalDateTime;

@Entity
@Table(
    name = "patients",
    uniqueConstraints = @UniqueConstraint(columnNames = "phone")
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String phone;

    private String email;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
