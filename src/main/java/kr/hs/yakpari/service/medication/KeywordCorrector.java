package kr.hs.yakpari.service.medication;

import org.apache.commons.text.similarity.JaroWinklerSimilarity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class KeywordCorrector {

    private static final double THRESHOLD = 0.75;

    private static final List<String> DICTIONARY = List.of(
            "타이레놀", "타세놀", "게보린", "펜잘", "이지엔6",
            "부루펜", "이부프로펜", "낙센", "탁센",
            "지르텍", "알레그라", "씨잘", "클라리틴", "코메키나",
            "후시딘", "마데카솔", "베나치오", "활명수",
            "겔포스", "베아제", "훼스탈", "정로환",
            "판콜에이", "판피린", "콘택600",
            "우루사", "박카스"
    );

    private final JaroWinklerSimilarity similarity = new JaroWinklerSimilarity();

    public Optional<String> correct(String input) {
        if (input == null || input.isBlank()) {
            return Optional.empty();
        }
        String trimmed = input.trim();
        if (DICTIONARY.contains(trimmed)) {
            return Optional.empty();
        }

        String best = null;
        double bestScore = THRESHOLD;
        for (String candidate : DICTIONARY) {
            double score = similarity.apply(trimmed, candidate);
            if (score > bestScore) {
                bestScore = score;
                best = candidate;
            }
        }
        return Optional.ofNullable(best);
    }
}
