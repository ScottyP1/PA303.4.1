import java.util.*;

public class TaxCalculator {

    enum FilingStatus {
        SINGLE("Single"),
        MARRIED_JOINT("Married Filing Jointly"),
        MARRIED_SEPARATE("Married Filing Separately"),
        HEAD("Head of Household");

        final String label;

        FilingStatus(String label) {
            this.label = label;
        }
    }

    record TaxBracket(int maxIncome, int rate) {
    }

    static final Map<Integer, FilingStatus> OPTIONS = Map.of(
            1, FilingStatus.SINGLE,
            2, FilingStatus.MARRIED_JOINT,
            3, FilingStatus.MARRIED_SEPARATE,
            4, FilingStatus.HEAD
    );

    static final Map<FilingStatus, List<TaxBracket>> TAX_TABLE = Map.of(
            FilingStatus.SINGLE, List.of(
                    new TaxBracket(8_350, 10),
                    new TaxBracket(33_950, 15),
                    new TaxBracket(82_250, 25),
                    new TaxBracket(171_550, 28),
                    new TaxBracket(372_950, 33),
                    new TaxBracket(Integer.MAX_VALUE, 35)
            ),
            FilingStatus.MARRIED_JOINT, List.of(
                    new TaxBracket(16_700, 10),
                    new TaxBracket(67_900, 15),
                    new TaxBracket(137_050, 25),
                    new TaxBracket(208_850, 28),
                    new TaxBracket(372_950, 33),
                    new TaxBracket(Integer.MAX_VALUE, 35)
            ),
            FilingStatus.MARRIED_SEPARATE, List.of(
                    new TaxBracket(8_350, 10),
                    new TaxBracket(33_950, 15),
                    new TaxBracket(68_525, 25),
                    new TaxBracket(104_425, 28),
                    new TaxBracket(186_475, 33),
                    new TaxBracket(Integer.MAX_VALUE, 35)
            ),
            FilingStatus.HEAD, List.of(
                    new TaxBracket(11_950, 10),
                    new TaxBracket(45_500, 15),
                    new TaxBracket(117_450, 25),
                    new TaxBracket(190_200, 28),
                    new TaxBracket(372_950, 33),
                    new TaxBracket(Integer.MAX_VALUE, 35)
            )
    );

    static int getTaxRate(FilingStatus status, int income) {
        for (TaxBracket bracket : TAX_TABLE.get(status)) {
            if (income <= bracket.maxIncome()) {
                return bracket.rate();
            }
        }
        throw new IllegalStateException("No tax bracket found");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number for filing type:");
        OPTIONS.forEach((k, v) -> System.out.println("  " + k + ": " + v.label));

        int choice = sc.nextInt();
        FilingStatus status = OPTIONS.get(choice);

        if (status == null) {
            System.out.println("Invalid selection");
            return;
        }

        System.out.print("Enter your income: ");
        int income = sc.nextInt();

        int rate = getTaxRate(status, income);
        System.out.println("You're filing: " + status.label);
        System.out.println("Tax rate: " + rate + "%");

        sc.close();
    }
}
