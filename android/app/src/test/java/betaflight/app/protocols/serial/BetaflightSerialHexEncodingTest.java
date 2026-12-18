package betaflight.app.protocols.serial;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class BetaflightSerialHexEncodingTest {

    @Test
    public void byteArrayToHexString_emptyArray_returnsEmptyString() {
        assertEquals("", BetaflightSerialPlugin.byteArrayToHexString(new byte[0]));
    }

    @Test
    public void byteArrayToHexString_matchesMspFrameExample() {
        byte[] mspFrame = new byte[] {0x24, 0x58, 0x00, 0x00, (byte) 0xfb};
        assertEquals("24580000fb", BetaflightSerialPlugin.byteArrayToHexString(mspFrame));
    }

    @Test
    public void byteArrayToHexString_allByteValues_matchTwoCharLowercaseHex() {
        byte[] allBytes = new byte[256];
        StringBuilder expected = new StringBuilder(512);
        for (int i = 0; i < 256; i++) {
            allBytes[i] = (byte) i;
            expected.append(String.format("%02x", i));
        }
        assertEquals(expected.toString(), BetaflightSerialPlugin.byteArrayToHexString(allBytes));
    }
}
