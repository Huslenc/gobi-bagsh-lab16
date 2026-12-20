package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/** PR #2 — бүх хүчинтэй насыг EP-ийн үнийн хүснэгтээр давтан шалгана. */
class TicketPricingMutationTest {

    private final TicketPricing pricing = new TicketPricing();

    @ParameterizedTest(name = "ages {0}–{1}")
    @CsvSource({
        "0, 5, 0, 0, 0, 0",
        "6, 17, 5000, 6000, 4250, 5100",
        "18, 64, 10000, 12000, 8500, 10200",
        "65, 120, 4000, 4800, 3400, 4080"
    })
    void allValidAgesAndGroupClasses(int minAge, int maxAge, int base,
            int weekendPrice, int groupPrice, int weekendGroupPrice) {
        for (int age = minAge; age <= maxAge; age++) {
            assertEquals(base, pricing.basePrice(age));
            for (int groupSize : new int[] {1, 9}) {
                assertEquals(base, pricing.finalPrice(age, false, groupSize));
                assertEquals(weekendPrice, pricing.finalPrice(age, true, groupSize));
            }
            for (int groupSize : new int[] {10, Integer.MAX_VALUE}) {
                assertEquals(groupPrice, pricing.finalPrice(age, false, groupSize));
                assertEquals(weekendGroupPrice, pricing.finalPrice(age, true, groupSize));
            }
        }
    }

    @ParameterizedTest
    @ValueSource(ints = {Integer.MIN_VALUE, Integer.MAX_VALUE})
    void extremeAgesAreRejected(int age) {
        assertThrows(IllegalArgumentException.class, () -> pricing.basePrice(age));
        assertThrows(IllegalArgumentException.class, () -> pricing.finalPrice(age, false, 1));
    }

    @Test
    void smallestGroupIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> pricing.finalPrice(30, true, Integer.MIN_VALUE));
    }
}
