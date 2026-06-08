package dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CaseRequest {
        private String description;
        private String preconditions;
        private String postconditions;
        private String title;
        private Integer severity;
        private Integer priority;
        private Integer type;
        private Integer layer;
        private Integer is_flaky;
        private Integer suite_id;
        private String steps_type;
        private List<Step> steps;
        private List<String> tags;
}