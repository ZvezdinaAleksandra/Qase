package models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Counts {
    private int cases;
    private int suites;
    private int milestones;
    private Runs runs;
    private Defects defects;

    @Data
    public static class Runs {
        private int total;
        private int active;
    }

    @Data
    public static class Defects {
        private int total;
        private int open;
    }
}