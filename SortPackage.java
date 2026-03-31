package job;

// Using java 17
public class SortPackage {
    private static final int BULKY_DIMENSION_LIMIT_CM = 150;
    private static final int BULKY_VOLUME_LIMIT_CM3 = 1_000_000;
    private static final int HEAVY_MASS_LIMIT_KG = 20;

    public static String sort(int width, int height, int length, int mass) {
        long volume = width * height * length;
        boolean isBulky = volume >= BULKY_VOLUME_LIMIT_CM3
                || width >= BULKY_DIMENSION_LIMIT_CM
                || height >= BULKY_DIMENSION_LIMIT_CM
                || length >= BULKY_DIMENSION_LIMIT_CM;
        boolean isHeavy = mass >= HEAVY_MASS_LIMIT_KG;

        if (isBulky && isHeavy) {
            return "REJECTED";
        }
        if (isBulky || isHeavy) {
            return "SPECIAL";
        }
        return "STANDARD";
    }

    public static void main(String[] args) {
        // STANDARD: neither bulky nor heavy
        System.out.println("Example 1 -> " + sort(30, 30, 30, 10));

        // SPECIAL: bulky only (one dimension >= 150)
        System.out.println("Example 2 -> " + sort(150, 10, 10, 5));

        // REJECTED: both bulky (volume >= 1,000,000) and heavy (mass >= 20)
        System.out.println("Example 3 -> " + sort(100, 100, 100, 25));
    }
}
