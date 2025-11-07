package ir.intellij.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)

    private Long id;
    private String username;
    private String password;
    private String email;
    private String passwordHash;

    @Enumerated (EnumType.STRING)
    private Role role;

    @Lob
    private byte[] profileUrl;


    @ToString.Exclude
    @OneToMany(mappedBy = "user", cascade = CascadeType.PERSIST)
    private List<WatchList> watchlist = new ArrayList<>();

    public String getProfilePictureBase64() {
        if (profileUrl != null && profileUrl.length > 0) {
            return Base64.getEncoder().encodeToString(profileUrl);
        }
        return null;
    }
//    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
//    @JoinTable(
//            name = "watchlist",
//            joinColumns = @JoinColumn(name = "user_id"),
//            inverseJoinColumns = @JoinColumn(name = "movie_id")
//    )
//    private List<Movie> watchlist = new ArrayList<>();


}
