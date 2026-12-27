package software.ulpgc.katas.domain;

import software.ulpgc.katas.domain.model.User;
import software.ulpgc.katas.domain.model.UsersSummary;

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