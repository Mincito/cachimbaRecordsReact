package cl.cachimba.records.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "products", schema = "public")
public class Product {
    @Id
    @Column(nullable = false, length = 120)
    private String id;

    @Column(nullable = false)
    private String title;
    @Column(nullable = false)
    private String artist;
    @Column(nullable = false)
    private String genre;
    @Column(nullable = false)
    private Integer price;
    @Column(nullable = false)
    private String image;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(nullable = false)
    private String[] images = new String[0];

    @Column(nullable = false)
    private String description = "";

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(nullable = false)
    private String[] tracks = new String[0];

    @Column(nullable = false)
    private Boolean featured = false;
    @Column(name = "is_new", nullable = false)
    private Boolean isNew = false;
    @Column(name = "is_offer", nullable = false)
    private Boolean isOffer = false;

    protected Product() { }
    public Product(String id) { this.id = id; }
    public String getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getArtist() { return artist; }
    public void setArtist(String artist) { this.artist = artist; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public Integer getPrice() { return price; }
    public void setPrice(Integer price) { this.price = price; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public String[] getImages() { return images; }
    public void setImages(String[] images) { this.images = images; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String[] getTracks() { return tracks; }
    public void setTracks(String[] tracks) { this.tracks = tracks; }
    public Boolean getFeatured() { return featured; }
    public void setFeatured(Boolean featured) { this.featured = featured; }
    public Boolean getIsNew() { return isNew; }
    public void setIsNew(Boolean isNew) { this.isNew = isNew; }
    public Boolean getIsOffer() { return isOffer; }
    public void setIsOffer(Boolean isOffer) { this.isOffer = isOffer; }
}
