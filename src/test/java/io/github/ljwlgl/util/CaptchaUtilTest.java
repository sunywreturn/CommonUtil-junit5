package io.github.ljwlgl.util;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.image.BufferedImage;
import java.util.regex.Pattern;

import org.junit.jupiter.api.Test;

public class CaptchaUtilTest {

    private static final Pattern CAPTCHA_PATTERN = Pattern.compile("^[A-Z0-9]+$");

    @Test
    void genCaptcha_ReturnsNonNullString_WhenCountIsValid() {
        String result = CaptchaUtil.genCaptcha(4);
        assertNotNull(result);
    }

    @Test
    void genCaptcha_ReturnsCorrectLength_WhenCountIsFour() {
        String result = CaptchaUtil.genCaptcha(4);
        assertEquals(4, result.length());
    }

    @Test
    void genCaptcha_ReturnsCorrectLength_WhenCountIsOne() {
        String result = CaptchaUtil.genCaptcha(1);
        assertEquals(1, result.length());
    }

    @Test
    void genCaptcha_ReturnsCorrectLength_WhenCountIsTen() {
        String result = CaptchaUtil.genCaptcha(10);
        assertEquals(10, result.length());
    }

    @Test
    void genCaptcha_ReturnsEmptyString_WhenCountIsZero() {
        String result = CaptchaUtil.genCaptcha(0);
        assertEquals(0, result.length());
        assertEquals("", result);
    }

    @Test
    void genCaptcha_ContainsOnlyValidCharacters_WhenCountIsFour() {
        String result = CaptchaUtil.genCaptcha(4);
        assertTrue(CAPTCHA_PATTERN.matcher(result).matches(),
            "Captcha should only contain A-Z and 0-9");
    }

    @Test
    void genCaptcha_GeneratesDifferentValues_WhenCalledMultipleTimes() {
        String result1 = CaptchaUtil.genCaptcha(4);
        String result2 = CaptchaUtil.genCaptcha(4);
        assertNotEquals(result1, result2, "Captcha should generate different values on each call");
    }

    @Test
    void genCaptchaImg_ReturnsNonNullBufferedImage_WhenCaptchaIsValid() {
        BufferedImage result = CaptchaUtil.genCaptchaImg("ABCD");
        assertNotNull(result);
    }

    @Test
    void genCaptchaImg_ReturnsCorrectWidth_WhenCaptchaLengthIsFour() {
        BufferedImage result = CaptchaUtil.genCaptchaImg("ABCD");
        int expectedWidth = (80 + 20) * 4 + 20;
        assertEquals(expectedWidth, result.getWidth());
    }

    @Test
    void genCaptchaImg_ReturnsCorrectHeight_WhenCaptchaLengthIsFour() {
        BufferedImage result = CaptchaUtil.genCaptchaImg("ABCD");
        int expectedHeight = (int) (80 * 1.2);
        assertEquals(expectedHeight, result.getHeight());
    }

    @Test
    void genCaptchaImg_ReturnsCorrectWidth_WhenCaptchaLengthIsSix() {
        BufferedImage result = CaptchaUtil.genCaptchaImg("ABCDEF");
        int expectedWidth = (80 + 20) * 6 + 20;
        assertEquals(expectedWidth, result.getWidth());
    }

    @Test
    void genCaptchaImg_ReturnsCorrectWidth_WhenCaptchaLengthIsOne() {
        BufferedImage result = CaptchaUtil.genCaptchaImg("A");
        int expectedWidth = (80 + 20) * 1 + 20;
        assertEquals(expectedWidth, result.getWidth());
    }

    @Test
    void genCaptchaImg_ReturnsCorrectImageType() {
        BufferedImage result = CaptchaUtil.genCaptchaImg("ABCD");
        assertEquals(BufferedImage.TYPE_INT_RGB, result.getType());
    }

    @Test
    void genCaptchaImg_ReturnsImageWithPixels_WhenCaptchaIsValid() {
        BufferedImage result = CaptchaUtil.genCaptchaImg("ABCD");
        int pixel = result.getRGB(0, 0);
        assertNotNull(pixel);
    }
}
