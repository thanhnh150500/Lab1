package util;

import java.util.ArrayList;
import java.util.List;

public class NumberParser {

    public record ParsedNumbers(String normalizedInput, List<Integer> numbers) {

    }

    public static ParsedNumbers parseIntList(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Bạn chưa nhập dãy số.");
        }

        String trimmed = input.trim();
        String[] tokens = trimmed.split("[,;\\s]+");

        List<Integer> nums = new ArrayList<>();
        for (String t : tokens) {
            if (t == null || t.isBlank()) {
                continue;
            }
            try {
                nums.add(Integer.parseInt(t));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Giá trị không hợp lệ: '" + t + "'. Vui lòng chỉ nhập số nguyên.");
            }
        }

        String normalized = String.join(" ", tokens);

        return new ParsedNumbers(normalized, nums);
    }
}
