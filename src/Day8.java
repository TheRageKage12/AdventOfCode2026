import java.math.BigInteger;

public class Day8 {
    private static final BigInteger TARGET_1E14 = BigInteger.valueOf(100000000000000L);

    public String part1(final String seed, final int start, final int length) {
        if (seed.length() < 2) {
            return seed;
        }

        final StringBuilder sb = new StringBuilder(start + length + 1);
        sb.append(seed);

        int step = 0;
        while (sb.length() < start + length) {
            sb.append(new StringBuilder(sb.subSequence(step, step + step + 1)).reverse());
            step++;
        }

        return sb.substring(start - 1, start + length - 1);
    }

    public String part2(final String seed, final int start, final int length) {
        if (seed.length() < 2) {
            return seed;
        }

        final StringBuilder sb = new StringBuilder();

        for (int i = 0; i < length; i++) {
            BigInteger target = TARGET_1E14.add(BigInteger.valueOf(start + i));
            BigInteger offset;
            BigInteger step;

            while (target.compareTo(BigInteger.valueOf(seed.length())) > 0) {
                step = this.findStep(target.subtract(BigInteger.valueOf(seed.length())));
                offset = target.subtract(step.multiply(step.subtract(BigInteger.ONE)).divide(BigInteger.TWO));
                target = step.multiply(BigInteger.TWO).subtract(offset).add(BigInteger.valueOf(seed.length()));
            }

            sb.append(seed.charAt(target.intValue() - 1));
        }

        return sb.toString();
    }

    public BigInteger findStep(final BigInteger target) {
        BigInteger step = target.multiply(BigInteger.TWO).sqrt();
        while (step.multiply(step.subtract(BigInteger.ONE)).divide(BigInteger.TWO).compareTo(target) > 0) {
            step = step.subtract(BigInteger.ONE);
        }

        while (step.multiply(step.add(BigInteger.ONE)).divide(BigInteger.TWO).compareTo(target) < 0) {
            step = step.add(BigInteger.ONE);
        }
        return step;
    }

    public static void main(String[] args) {
        Day8 d = new Day8();
        //System.out.println(d.part2("abcde", 60, 8));
        System.out.println(d.part2("wsgmctdp", 1568, 16));
    }
}
