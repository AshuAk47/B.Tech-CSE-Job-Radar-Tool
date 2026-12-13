package com.csradar.jobs;

import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.springframework.stereotype.Component;

/** Matches only B.Tech/B.E. Computer Science or CSE qualifications from source eligibility text. */
@Component
public class CseEligibilityMatcher {
    private static final List<Pattern> BTECH_OR_BE_PATTERNS = List.of(
            Pattern.compile("\\bb\\s*\\.?\\s*tech\\b"),
            Pattern.compile("\\bb\\s*\\.?\\s*e\\s*\\.?\\b"));

    private static final List<Pattern> CS_SPECIALIZATION_PATTERNS = List.of(
            Pattern.compile("\\bcomputer\\s+science(?:\\s*(?:&|and)\\s*engineering)?\\b"),
            Pattern.compile("\\bcomputer\\s+science\\s+engineering\\b"),
            Pattern.compile("\\bcomputer\\s+engineering\\b"),
            Pattern.compile("\\bc\\s*\\.?\\s*s\\s*\\.?\\s*e\\s*\\.?\\b"));

    public boolean matches(String text) {
        String normalized = normalize(text);
        return containsAny(normalized, BTECH_OR_BE_PATTERNS) && containsAny(normalized, CS_SPECIALIZATION_PATTERNS);
    }

    public String normalize(String text) {
        return text == null ? "" : text.toLowerCase(Locale.ROOT).replaceAll("\\s+", " ");
    }

    private boolean containsAny(String text, List<Pattern> patterns) {
        return patterns.stream().anyMatch(pattern -> pattern.matcher(text).find());
    }
}
