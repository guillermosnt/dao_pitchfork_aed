package org.example;

public class Reviews {

    private final int reviewid;
    private final String url;
    private final String author;
    private final String authorType;
    private final String pubDate;
    private final int pubWeekday;
    private final int pubDay;
    private final int pubMonth;
    private final int pubYear;
    private String title;
    private String artist;
    private double score;
    private boolean bestNewMusic;

    public Reviews(int reviewid, String title, String artist, String url, double score,
                   boolean bestNewMusic, String author, String authorType,
                   String pubDate, int pubWeekday, int pubDay, int pubMonth, int pubYear) {
        this.reviewid = reviewid;
        this.title = title;
        this.artist = artist;
        this.url = url;
        this.score = score;
        this.bestNewMusic = bestNewMusic;
        this.author = author;
        this.authorType = authorType;
        this.pubDate = pubDate;
        this.pubWeekday = pubWeekday;
        this.pubDay = pubDay;
        this.pubMonth = pubMonth;
        this.pubYear = pubYear;
    }

    @Override
    public String toString() {
        return "Reviews{" +
                "reviewid=" + reviewid +
                ", url='" + url + '\'' +
                ", author='" + author + '\'' +
                ", authorType='" + authorType + '\'' +
                ", pubDate='" + pubDate + '\'' +
                ", pubWeekday=" + pubWeekday +
                ", pubDay=" + pubDay +
                ", pubMonth=" + pubMonth +
                ", pubYear=" + pubYear +
                ", title='" + title + '\'' +
                ", artist='" + artist + '\'' +
                ", score=" + score +
                ", bestNewMusic=" + bestNewMusic +
                '}';
    }
}
