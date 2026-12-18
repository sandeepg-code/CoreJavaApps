package rnd.bigdecimal;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class AddingBigDecimal {
    public static void main(String[] args) {
        System.out.println(" --- Adding BigDecimal --- ");
        BigDecimal specificCharge = new BigDecimal(5.00).setScale(2, RoundingMode.HALF_UP);
        BigDecimal aggregateCharge = new BigDecimal(5.00).setScale(2, RoundingMode.HALF_UP);
        BigDecimal archAdminCharge = new BigDecimal(10.00).setScale(2, RoundingMode.HALF_UP);
        BigDecimal specificChargePct = specificCharge.divide(BigDecimal.valueOf(100));
        BigDecimal aggregateChargePct = specificCharge.divide(BigDecimal.valueOf(100));
        BigDecimal archAdminChargePct = specificCharge.divide(BigDecimal.valueOf(100));

        List<BigDecimal> values = new ArrayList<>();
        values.add(specificCharge);
        values.add(aggregateCharge);
        values.add(archAdminCharge);

        System.out.println("BigDecimal Values: " + values);
        System.out.println("==> Sum: " + values.stream().mapToDouble(BigDecimal::doubleValue).sum());

        BigDecimal atInceptionDollar = specificCharge.add(aggregateCharge).add(archAdminCharge).setScale(2,RoundingMode.HALF_UP);
        System.out.println("==> atInceptionDollar: " + atInceptionDollar);
        System.out.println("==> atInceptionDollar %s: " + atInceptionDollar.divide(BigDecimal.valueOf(100)));
        System.out.println("--------------------------------------------------");
        BigDecimal atInceptionDollarPct = specificChargePct.add(aggregateChargePct).add(archAdminChargePct);
        System.out.println("==> SUM(atInceptionDollar %s): " + atInceptionDollarPct);
        System.out.println("==> 1 - SUM(atInceptionDollar %s): " + (BigDecimal.valueOf(1).subtract(atInceptionDollarPct)));
        System.out.println("==> (1 - SUM(atInceptionDollar %s)) * pdePremium=10: " + (BigDecimal.valueOf(1).subtract(atInceptionDollarPct)).multiply(BigDecimal.valueOf(10)));
    }
}
