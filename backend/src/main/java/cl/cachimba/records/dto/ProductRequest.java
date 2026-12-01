package cl.cachimba.records.dto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.List;

public record ProductRequest(
    @NotBlank @Pattern(regexp="[a-z0-9-]{2,120}") String id,
    @NotBlank @Size(max=200) String title,
    @NotBlank @Size(max=200) String artist,
    @NotBlank @Size(max=120) String genre,
    @NotNull @Min(0) Integer price,
    @NotNull String image,
    List<String> images,
    String description,
    List<String> tracks,
    Boolean featured,
    Boolean isNew,
    Boolean isOffer
) { }
