package software.ulpgc.katas.domain.model;

import java.util.List;

public class UserSummarizer {
    public static UsersSummary summarize(List<User> users) {
        List<String> names = users.stream()
                .map(User::name)
                .sorted()
                .toList();
        return new UsersSummary(names, names.size());
    }
}