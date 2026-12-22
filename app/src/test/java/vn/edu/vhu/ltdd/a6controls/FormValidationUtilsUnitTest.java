package vn.edu.vhu.ltdd.a6controls;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class FormValidationUtilsUnitTest {

    @Test
    public void testValidMssvTenDigits() {
        assertTrue(FormValidationUtils.isValidMssv("2310010521"));
        assertTrue(FormValidationUtils.isValidMssv("  2201234567  "));
    }

    @Test
    public void testInvalidMssvCases() {
        assertFalse(FormValidationUtils.isValidMssv(null));
        assertFalse(FormValidationUtils.isValidMssv(""));
        assertFalse(FormValidationUtils.isValidMssv("12345"));
        assertFalse(FormValidationUtils.isValidMssv("12345678901"));
        assertFalse(FormValidationUtils.isValidMssv("22012345ab"));
    }

    @Test
    public void testCountSelectedSessions() {
        assertEquals(0, FormValidationUtils.demSoBuoi(false, false, false));
        assertEquals(1, FormValidationUtils.demSoBuoi(true, false, false));
        assertEquals(2, FormValidationUtils.demSoBuoi(true, false, true));
        assertEquals(3, FormValidationUtils.demSoBuoi(true, true, true));
    }
}
