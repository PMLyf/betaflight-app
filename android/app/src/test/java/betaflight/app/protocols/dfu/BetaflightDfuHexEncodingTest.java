package betaflight.app.protocols.dfu;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class BetaflightDfuHexEncodingTest {

    @Test
    public void byteArrayToHexString_emptyArray_returnsEmptyString() {
        assertEquals("", BetaflightDfuPlugin.byteArrayToHexString(new byte[0]));
    }

    @Test
    public void byteArrayToHexString_preservesLeadingZeroNibblesAndLowercaseHex() {
        byte[] input = new byte[] {0x00, 0x01, 0x0a, 0x0f, 0x10, (byte) 0xab, (byte) 0xff};
        assertEquals("00010a0f10abff", BetaflightDfuPlugin.byteArrayToHexString(input));
    }

    @Test
    public void byteArrayToHexString_allByteValues_matchTwoCharLowercaseHex() {
        byte[] allBytes = new byte[256];
        StringBuilder expected = new StringBuilder(512);
        for (int i = 0; i < 256; i++) {
            allBytes[i] = (byte) i;
            expected.append(String.format("%02x", i));
        }
        assertEquals(expected.toString(), BetaflightDfuPlugin.byteArrayToHexString(allBytes));
    }
}
