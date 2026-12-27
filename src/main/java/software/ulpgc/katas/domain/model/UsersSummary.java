package software.ulpgc.katas.domain.model;

import java.util.List;

public record UsersSummary(List<String> names, int total) {
}