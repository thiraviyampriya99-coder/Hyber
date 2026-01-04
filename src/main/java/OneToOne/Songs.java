package OneToOne;
import jakarta.persistence.*;


@Entity

@Table(name="Songs")

public class Songs {

@Id

@GeneratedValue(strategy=GenerationType.IDENTITY)

private int song_id;

@Column(name="song_name")
private String song_name;

@Column(name="singer")

private String singer;

@Column(name="musicDirector")

private String musicDirector;


@OneToOne
@JoinColumn(name="movie_id")

private Movies mn;

public int getSong_id() {
 return song_id;
}

public void setSong_id(int song_id) {
 this.song_id = song_id;
}

public String getSong_name() {
 return song_name;
}

public void setSong_name(String song_name) {
 this.song_name = song_name;
}

public String getSinger() {
 return singer;
}

public void setSinger(String singer) {
 this.singer = singer;
}

public String getMusicDirector() {
 return musicDirector;
}

public void setMusicDirector(String musicDirector) {
 this.musicDirector = musicDirector;
}

public Movies getMn() {
 return mn;
}

public void setMn(Movies mn) {
 this.mn = mn;
}
}

