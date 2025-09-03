package dashboard.Dashboard.models;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table
@Entity
public class Play {

    @Id
    private int id;

    @Column(name = "date_time")
    private String dateTine;

    @Column(name = "player_kills")
    private int kills;

    @Column(name = "player_deaths")
    private int deaths;

    @Column(name = "player_assists")
    private int assists;

    @Column(name = "player_score")
    private String score;

    @Column(name = "participation")
    private String participation;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDateTine() {
        return dateTine;
    }

    public void setDateTine(String dateTine) {
        this.dateTine = dateTine;
    }

    public int getKills() {
        return kills;
    }

    public void setKills(int kills) {
        this.kills = kills;
    }

    public int getDeaths() {
        return deaths;
    }

    public void setDeaths(int deaths) {
        this.deaths = deaths;
    }

    public int getAssists() {
        return assists;
    }

    public void setAssists(int assists) {
        this.assists = assists;
    }

    public String getScore() {
        return score;
    }

    public void setScore(String score) {
        this.score = score;
    }

    public String getParticipation() {
        return participation;
    }

    public void setParticipation(String participation) {
        this.participation = participation;
    }
}
