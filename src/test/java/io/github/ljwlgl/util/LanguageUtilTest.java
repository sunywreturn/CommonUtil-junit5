package io.github.ljwlgl.util;
import java.util.regex.Pattern;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

// 测试类定义
public class LanguageUtilTest {

    /**
     * 测试正常场景：包含中文和数字的字符串
     * 预期结果：返回true
     * 目的：验证方法能够正确识别包含中文和数字的字符串
     */
    @Test
    public void testIsChineseAndNumber_NormalScenario() {
        // 模拟输入字符串
        String input = "你好12345";

        // 调用被测方法
        boolean result = LanguageUtil.isChineseAndNumber(input);

        // 验证结果
        assertTrue(result);
    }

    /**
     * 测试正常场景：仅包含数字的字符串
     * 预期结果：返回true
     * 目的：验证方法能够正确识别仅包含数字的字符串
     */
    @Test
    public void testIsChineseAndNumber_OnlyNumbers() {
        // 模拟输入字符串
        String input = "1234567890";

        // 调用被测方法
        boolean result = LanguageUtil.isChineseAndNumber(input);

        // 验证结果
        assertTrue(result);
    }

    /**
     * 测试正常场景：仅包含中文的字符串
     * 预期结果：返回true
     * 目的：验证方法能够正确识别仅包含中文的字符串
     */
    @Test
    public void testIsChineseAndNumber_OnlyChinese() {
        // 模拟输入字符串
        String input = "你好世界";

        // 调用被测方法
        boolean result = LanguageUtil.isChineseAndNumber(input);

        // 验证结果
        assertTrue(result);
    }

    /**
     * 测试边界条件：空字符串
     * 预期结果：返回false
     * 目的：验证方法能够正确处理空字符串的情况
     */
    @Test
    public void testIsChineseAndNumber_EmptyString() {
        // 模拟输入字符串
        String input = "";

        // 调用被测方法
        boolean result = LanguageUtil.isChineseAndNumber(input);

        // 验证结果
        assertFalse(result);
    }

    /**
     * 测试边界条件：包含其他字符的字符串
     * 预期结果：返回false
     * 目的：验证方法能够正确识别包含其他字符的字符串
     */
    @Test
    public void testIsChineseAndNumber_WithOtherCharacters() {
        // 模拟输入字符串
        String input = "你好12345!";

        // 调用被测方法
        boolean result = LanguageUtil.isChineseAndNumber(input);

        // 验证结果
        assertFalse(result);
    }

    /**
     * 测试边界条件：包含空格的字符串
     * 预期结果：返回true
     * 目的：验证方法能够正确识别包含空格的字符串
     */
    @Test
    public void testIsChineseAndNumber_WithSpaces() {
        // 模拟输入字符串
        String input = "你好 12345";

        // 调用被测方法
        boolean result = LanguageUtil.isChineseAndNumber(input);

        // 验证结果
        assertTrue(result);
    }

    /**
     * 测试异常处理：输入为null
     * 预期结果：返回false
     * 目的：验证方法能够正确处理null输入的情况
     */
    @Test
    public void testIsChineseAndNumber_NullInput() {
        // 模拟输入字符串
        String input = null;

        // 调用被测方法
        boolean result = LanguageUtil.isChineseAndNumber(input);

        // 验证结果
        assertFalse(result);
    }
}
