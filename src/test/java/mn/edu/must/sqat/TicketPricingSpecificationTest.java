package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TicketPricingSpecificationTest {

    private final TicketPricing tp = new TicketPricing();

    @Test
    @DisplayName("T01: нас -1 хүчингүй")
    void ageMinusOne() {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(-1));
    }

    @Test
    @DisplayName("T02: нас 0")
    void ageZero() {
        assertEquals(0, tp.basePrice(0));
    }

    @Test
    @DisplayName("T03: нас 1")
    void ageOne() {
        assertEquals(0, tp.basePrice(1));
    }

    @Test
    @DisplayName("T04: нас 4")
    void ageFour() {
        assertEquals(0, tp.basePrice(4));
    }

    @Test
    @DisplayName("T05: нас 5")
    void ageFive() {
        assertEquals(0, tp.basePrice(5));
    }

    @Test
    @DisplayName("T06: нас 6")
    void ageSix() {
        assertEquals(5000, tp.basePrice(6));
    }

    @Test
    @DisplayName("T07: нас 7")
    void ageSeven() {
        assertEquals(5000, tp.basePrice(7));
    }

    @Test
    @DisplayName("T08: нас 16")
    void ageSixteen() {
        assertEquals(5000, tp.basePrice(16));
    }

    @Test
    @DisplayName("T09: нас 17")
    void ageSeventeen() {
        assertEquals(5000, tp.basePrice(17));
    }

    @Test
    @DisplayName("T10: нас 18")
    void ageEighteen() {
        assertEquals(10000, tp.basePrice(18));
    }

    @Test
    @DisplayName("T11: нас 19")
    void ageNineteen() {
        assertEquals(10000, tp.basePrice(19));
    }

    @Test
    @DisplayName("T12: нас 63")
    void ageSixtyThree() {
        assertEquals(10000, tp.basePrice(63));
    }

    @Test
    @DisplayName("T13: нас 64")
    void ageSixtyFour() {
        assertEquals(10000, tp.basePrice(64));
    }

    @Test
    @DisplayName("T14: нас 65")
    void ageSixtyFive() {
        assertEquals(4000, tp.basePrice(65));
    }

    @Test
    @DisplayName("T15: нас 66")
    void ageSixtySix() {
        assertEquals(4000, tp.basePrice(66));
    }

    @Test
    @DisplayName("T16: нас 119")
    void age119() {
        assertEquals(4000, tp.basePrice(119));
    }

    @Test
    @DisplayName("T17: нас 120")
    void age120() {
        assertEquals(4000, tp.basePrice(120));
    }

    @Test
    @DisplayName("T18: нас 121 хүчингүй")
    void age121() {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(121));
    }

    @Test
    @DisplayName("T19: бүлгийн хэмжээ -1")
    void negativeGroup() {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(30, false, -1));
    }

    @Test
    @DisplayName("T20: бүлгийн хэмжээ 0")
    void zeroGroup() {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(30, false, 0));
    }

    @Test
    @DisplayName("T21: бүлгийн хэмжээ 1")
    void groupOne() {
        assertEquals(10000, tp.finalPrice(30, false, 1));
    }

    @Test
    @DisplayName("T22: бүлгийн хэмжээ 2")
    void groupTwo() {
        assertEquals(10000, tp.finalPrice(30, false, 2));
    }

    @Test
    @DisplayName("T23: бүлгийн хэмжээ 8")
    void groupEight() {
        assertEquals(10000, tp.finalPrice(30, false, 8));
    }

    @Test
    @DisplayName("T24: бүлгийн хэмжээ 9")
    void groupNine() {
        assertEquals(10000, tp.finalPrice(30, false, 9));
    }

    @Test
    @DisplayName("T25: бүлгийн хэмжээ 10")
    void groupTen() {
        assertEquals(8500, tp.finalPrice(30, false, 10));
    }

    @Test
    @DisplayName("T26: бүлгийн хэмжээ 11")
    void groupEleven() {
        assertEquals(8500, tp.finalPrice(30, false, 11));
    }

    @Test
    @DisplayName("T27: амралтын өдөр 20 хувь нэмэгдэнэ")
    void weekendExactPrice() {
        assertEquals(12000, tp.finalPrice(30, true, 1));
    }

    @Test
    @DisplayName("T28: том хүн, амралтын өдөр, бүлэг")
    void adultWeekendGroup() {
        assertEquals(10200, tp.finalPrice(30, true, 10));
    }

    @Test
    @DisplayName("T29: хүүхэд, амралтын өдөр, бүлэг")
    void childWeekendGroup() {
        assertEquals(5100, tp.finalPrice(12, true, 10));
    }

    @Test
    @DisplayName("T30: ахмад, амралтын өдөр, бүлэг")
    void seniorWeekendGroup() {
        assertEquals(4080, tp.finalPrice(70, true, 10));
    }

    @Test
    @DisplayName("T31: багачууд, амралтын өдөр, бүлэг")
    void toddlerWeekendGroup() {
        assertEquals(0, tp.finalPrice(3, true, 10));
    }

    @Test
    @DisplayName("T32: эцсийн үнэ, сөрөг нас")
    void finalPriceNegativeAge() {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(-1, false, 1));
    }

    @Test
    @DisplayName("T33: эцсийн үнэ, нас 121")
    void finalPriceInvalidAge() {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(121, false, 1));
    }
}
