package io.github.ljwlgl.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

// 测试类定义
public class BigDecimalUtilTest {

    /**
     * 测试正常场景：两个正数相减
     * 预期结果：返回正确的相减结果
     */
    @Test
    @DisplayName("测试正常场景：两个正数相减")
    public void testSubtract_NormalPositiveNumbers() {
        double x = 10.5;
        double y = 5.2;

        double result = BigDecimalUtil.subtract(x, y);

        assertEquals(5.3, result, 0.001);
    }

    /**
     * 测试正常场景：一个正数和一个负数相减
     * 预期结果：返回正确的相减结果
     */
    @Test
    @DisplayName("测试正常场景：一个正数和一个负数相减")
    public void testSubtract_PositiveAndNegativeNumbers() {
        double x = 10.5;
        double y = -5.2;

        double result = BigDecimalUtil.subtract(x, y);

        assertEquals(15.7, result, 0.001);
    }

    /**
     * 测试正常场景：两个负数相减
     * 预期结果：返回正确的相减结果
     */
    @Test
    @DisplayName("测试正常场景：两个负数相减")
    public void testSubtract_NegativeNumbers() {
        double x = -10.5;
        double y = -5.2;

        double result = BigDecimalUtil.subtract(x, y);

        assertEquals(-5.3, result, 0.001);
    }

    /**
     * 测试边界条件：两个相同的数相减
     * 预期结果：返回0.0
     */
    @Test
    @DisplayName("测试边界条件：两个相同的数相减")
    public void testSubtract_SameNumbers() {
        double x = 10.5;
        double y = 10.5;

        double result = BigDecimalUtil.subtract(x, y);

        assertEquals(0.0, result, 0.001);
    }

    /**
     * 测试边界条件：一个数为0
     * 预期结果：返回另一个数
     */
    @Test
    @DisplayName("测试边界条件：一个数为0")
    public void testSubtract_OneNumberZero() {
        double x = 0.0;
        double y = 5.2;

        double result = BigDecimalUtil.subtract(x, y);

        assertEquals(-5.2, result, 0.001);
    }

    /**
     * 测试异常处理：输入为NaN
     * 预期结果：抛出ArithmeticException
     */
    @Test
    @DisplayName("测试异常处理：输入为NaN")
    public void testSubtract_NaNInput() {
        double x = Double.NaN;
        double y = 5.2;

        assertThrows(ArithmeticException.class, () -> {
            BigDecimalUtil.subtract(x, y);
        });
    }

    /**
     * 测试异常处理：输入为无穷大
     * 预期结果：抛出ArithmeticException
     */
    @Test
    @DisplayName("测试异常处理：输入为无穷大")
    public void testSubtract_InfinityInput() {
        double x = Double.POSITIVE_INFINITY;
        double y = 5.2;

        assertThrows(ArithmeticException.class, () -> {
            BigDecimalUtil.subtract(x, y);
        });
    }

    /**
     * 测试边界条件：两个非常小的数相减
     * 预期结果：返回正确的相减结果
     */
    @Test
    @DisplayName("测试边界条件：两个非常小的数相减")
    public void testSubtract_VerySmallNumbers() {
        double x = 0.0000001;
        double y = 0.0000002;

        double result = BigDecimalUtil.subtract(x, y);

        assertEquals(-0.0000001, result, 0.0000000001);
    }

    /**
     * 测试边界条件：两个非常大的数相减
     * 预期结果：返回正确的相减结果
     */
    @Test
    @DisplayName("测试边界条件：两个非常大的数相减")
    public void testSubtract_VeryLargeNumbers() {
        double x = 999999999.9999999;
        double y = 999999998.9999999;

        double result = BigDecimalUtil.subtract(x, y);

        assertEquals(1.0, result, 0.0000001);
    }

    /**
     * 测试边界条件：浮点数精度问题
     * 预期结果：返回正确的相减结果（避免浮点数精度问题）
     */
    @Test
    @DisplayName("测试边界条件：浮点数精度问题")
    public void testSubtract_FloatingPointPrecision() {
        double x = 0.1;
        double y = 0.2;

        double result = BigDecimalUtil.subtract(x, y);

        assertEquals(-0.1, result, 0.0000000001);
    }
}