package models;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import java.util.List;
@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class ProjectResult {
    private int total;
    private int filtered;
    private int count;
    private List<ProjectEntity> entities;
    private String code;
    private String title;
}