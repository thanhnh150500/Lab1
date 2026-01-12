package service;

import model.NumberModel;
import util.MathUtil;
import util.NumberParser;
import util.PrimeUtil;

import java.util.*;
import java.util.stream.Collectors;

public class NumberLogic {

    public NumberModel process(String input, boolean distinct, boolean desc) {
        NumberParser.ParsedNumbers parsed = NumberParser.parseIntList(input);

        List<Integer> original = parsed.numbers();
        if (original.isEmpty()) {
            throw new IllegalArgumentException("Dãy số rỗng. Hãy nhập ít nhất 1 số.");
        }

        // distinct option
        List<Integer> working = new ArrayList<>(original);
        if (distinct) {
            working = working.stream().distinct().collect(Collectors.toList());
        }

        // sorted
        List<Integer> sortedList = new ArrayList<>(working);
        sortedList.sort(desc ? Comparator.reverseOrder() : Comparator.naturalOrder());

        // reversed (đảo ngược thứ tự dãy gốc)
        List<Integer> reversedList = new ArrayList<>(working);
        Collections.reverse(reversedList);

        // primes
        List<Integer> primesList = working.stream()
                .filter(PrimeUtil::isPrime)
                .collect(Collectors.toList());

        // min max
        int min = working.stream().min(Integer::compareTo).orElseThrow();
        int max = working.stream().max(Integer::compareTo).orElseThrow();

        // gcd / lcm cho cả dãy (theo giá trị tuyệt đối)
        int gcd = MathUtil.gcdOfList(working);

        // lcm có thể overflow => dùng Long, có check
        OptionalLong lcmOpt = MathUtil.lcmOfListSafe(working);

        String lcmText = lcmOpt.isPresent() ? String.valueOf(lcmOpt.getAsLong())
                : "Overflow (quá lớn)";

        String note = "Tách số theo dấu cách / , / ; / tab. Hỗ trợ số âm. Prime chỉ tính cho n > 1.";

        return new NumberModel(
                parsed.normalizedInput(),
                join(original),
                join(sortedList),
                join(reversedList),
                primesList.isEmpty() ? "(không có)" : join(primesList),
                min,
                max,
                gcd,
                lcmText,
                note
        );
    }

    private String join(List<Integer> nums) {
        return nums.stream().map(String::valueOf).collect(Collectors.joining(" "));
    }
}
