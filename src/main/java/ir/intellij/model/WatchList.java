package ir.intellij.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "watchList", uniqueConstraints = @UniqueConstraint(columnNames = {"movie_id", "user_id"}))

public class WatchList {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private boolean userWatched;
    private String userCommentOnMovie;
    private int rate;
    private Date movieAddToWatchList;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "movie_id", nullable = false)
    private Movie movie;

    public WatchList(User user, Movie movie) {
    }
}
