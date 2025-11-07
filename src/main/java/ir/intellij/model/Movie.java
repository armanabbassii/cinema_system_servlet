package ir.intellij.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@ToString
@Table(name = "movies")

public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long MovieId;
    private String title;
    private String genre;
    private Double duration;
    private LocalDate releaseDate;
    private double rating;

    @Lob
    private byte[] moviePicture;

    @ToString.Exclude
    @OneToMany(mappedBy = "movie", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    private List<WatchList> watchLists = new ArrayList<>();

    public String getProfilePictureBase64() {
        if (moviePicture != null && moviePicture.length > 0) {
            return Base64.getEncoder().encodeToString(moviePicture);
        }
        return null;

//    @ManyToMany(mappedBy = "watchlist", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
//    private List<User> users = new ArrayList<>();
    }
}
