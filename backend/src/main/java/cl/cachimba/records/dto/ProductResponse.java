package cl.cachimba.records.dto;
import java.util.List;
public record ProductResponse(
    String id, String title, String artist, String genre,
    Integer price, String image, List<String> images,
    String description, List<String> tracks,
    boolean featured, boolean isNew, boolean isOffer
) { }
