import java.util.Arrays;

public class GridIntegrity {
    static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {
        Object[][] sheet1 = {
            {"John", 20, 85.5},
            {"Alice", 21, new Object[]{"Java", "Python"}}
        };

        Object[][] sheet2 = {
            {"John", 20, 85.5},
            {"Alice", 21, new Object[]{"Java", "Python"}}
        };

        System.out.println(areSheetsEqual(sheet1, sheet2));

        System.out.println(sheetDigest(sheet1));
        System.out.println(sheetDigest(sheet2));
    }
}
