package io.github.ljwlgl.util;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

// 测试类定义
public class CoordinateTransformUtilTest {

    /**
     * 测试正常场景：经度和纬度为正常值
     * 预期结果：返回正确的转换后的经度值
     */
    @Test
    public void testTransformlng_NormalScenario() {
        // 模拟输入经度和纬度
        double lng = 120.0;
        double lat = 30.0;

        // 调用被测方法
        double result = CoordinateTransformUtil.transformlng(lng, lat);

        // 验证结果
        assertEquals(360.0, result, 0.001);
    }

    /**
     * 测试边界条件：经度和纬度为零
     * 预期结果：返回正确的转换后的经度值
     */
    @Test
    public void testTransformlng_ZeroValues() {
        // 模拟输入经度和纬度
        double lng = 0.0;
        double lat = 0.0;

        // 调用被测方法
        double result = CoordinateTransformUtil.transformlng(lng, lat);

        // 验证结果
        assertEquals(300.0, result, 0.001);
    }

    /**
     * 测试边界条件：经度和纬度为负值
     * 预期结果：返回正确的转换后的经度值
     */
    @Test
    public void testTransformlng_NegativeValues() {
        // 模拟输入经度和纬度
        double lng = -120.0;
        double lat = -30.0;

        // 调用被测方法
        double result = CoordinateTransformUtil.transformlng(lng, lat);

        // 验证结果
        assertEquals(240.0, result, 0.001);
    }

    /**
     * 测试边界条件：经度为最大值，纬度为最小值
     * 预期结果：返回正确的转换后的经度值
     */
    @Test
    public void testTransformlng_MaxLngMinLat() {
        // 模拟输入经度和纬度
        double lng = 180.0;
        double lat = -90.0;

        // 调用被测方法
        double result = CoordinateTransformUtil.transformlng(lng, lat);

        // 验证结果
        assertEquals(450.0, result, 0.001);
    }

    /**
     * 测试边界条件：经度为最小值，纬度为最大值
     * 预期结果：返回正确的转换后的经度值
     */
    @Test
    public void testTransformlng_MinLngMaxLat() {
        // 模拟输入经度和纬度
        double lng = -180.0;
        double lat = 90.0;

        // 调用被测方法
        double result = CoordinateTransformUtil.transformlng(lng, lat);

        // 验证结果
        assertEquals(150.0, result, 0.001);
    }

    /**
     * 测试异常处理：经度为NaN
     * 预期结果：返回NaN
     */
    @Test
    public void testTransformlng_NaNLng() {
        // 模拟输入经度和纬度
        double lng = Double.NaN;
        double lat = 30.0;

        // 调用被测方法
        double result = CoordinateTransformUtil.transformlng(lng, lat);

        // 验证结果
        assertTrue(Double.isNaN(result));
    }

    /**
     * 测试异常处理：纬度为NaN
     * 预期结果：返回NaN
     */
    @Test
    public void testTransformlng_NaNLat() {
        // 模拟输入经度和纬度
        double lng = 120.0;
        double lat = Double.NaN;

        // 调用被测方法
        double result = CoordinateTransformUtil.transformlng(lng, lat);

        // 验证结果
        assertTrue(Double.isNaN(result));
    }

    /**
     * 测试异常处理：经度和纬度均为NaN
     * 预期结果：返回NaN
     */
    @Test
    public void testTransformlng_NaNBoth() {
        // 模拟输入经度和纬度
        double lng = Double.NaN;
        double lat = Double.NaN;

        // 调用被测方法
        double result = CoordinateTransformUtil.transformlng(lng, lat);

        // 验证结果
        assertTrue(Double.isNaN(result));
    }
}
