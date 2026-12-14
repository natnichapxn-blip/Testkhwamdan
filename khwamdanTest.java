import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class khwamdanTest {
    private Khwamdan bp;

    @Before
    public void setUp() {
        bp = new Khwamdan();
    }

    @Test(expected = IllegalArgumentException.class)
    public void tc01_systolicBelowMinThrows() {
        bp.classify(69, 50);
    }

    @Test(expected = IllegalArgumentException.class)
    public void tc02_systolicAboveMaxThrows() {
        bp.classify(251, 80);
    }

    @Test(expected = IllegalArgumentException.class)
    public void tc03_diastolicBelowMinThrows() {
        bp.classify(100, 39);
    }

    @Test(expected = IllegalArgumentException.class)
    public void tc04_diastolicAboveMaxThrows() {
        bp.classify(160, 151);
    }

    @Test(expected = IllegalArgumentException.class)
    public void tc05_systolicNotGreaterThanDiastolicThrows() {
        bp.classify(100, 100);
    }

    @Test
    public void tc06_highBloodPressure() {
        assertEquals("HIGH", bp.classify(140, 85));
        assertEquals(103.3, bp.calculateMap(140, 85), 0.01);
    }

    @Test
    public void tc07_lowBloodPressure() {
        assertEquals("LOW", bp.classify(89, 70));
        assertEquals(76.3, bp.calculateMap(89, 70), 0.01);
    }

    @Test
    public void tc08_atRiskBySystolic() {
        assertEquals("AT_RISK", bp.classify(120, 75));
        assertEquals(90.0, bp.calculateMap(120, 75), 0.01);
    }

    @Test
    public void tc09_atRiskByDiastolic() {
        assertEquals("AT_RISK", bp.classify(119, 80));
        assertEquals(93.0, bp.calculateMap(119, 80), 0.01);
    }

    @Test
    public void tc10_normalBloodPressure() {
        assertEquals("NORMAL", bp.classify(119, 79));
        assertEquals(92.3, bp.calculateMap(119, 79), 0.01);
    }
}