package io.github.ljwlgl.util;
import org.apache.commons.lang3.StringUtils;
import java.security.MessageDigest;
import java.util.Base64;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.mockito.Mockito;
import java.nio.charset.StandardCharsets;


// 测试类定义
public class EncodeDecodeUtilTest {

    /**
     * 测试正常场景：解码包含特殊字符的URL
     * 预期结果：返回解码后的字符串
     * 该测试用例验证了方法在处理包含特殊字符的URL时是否能够正确解码。
     */
    @Test
    public void testDecodeUrl_NormalScenario() {
        // 模拟输入字符串
        String input = "https%3A%2F%2Fexample.com%2Fpath%3Fquery%3Dvalue";

        // 调用被测方法
        String result = EncodeDecodeUtil.decodeUrl(input);

        // 验证结果
        assertEquals("https://example.com/path?query=value", result);
    }

    /**
     * 测试正常场景：解码不包含特殊字符的URL
     * 预期结果：返回原字符串
     * 该测试用例验证了方法在处理不包含特殊字符的URL时是否能够正确返回原字符串。
     */
    @Test
    public void testDecodeUrl_NoSpecialCharacters() {
        // 模拟输入字符串
        String input = "https://example.com/path?query=value";

        // 调用被测方法
        String result = EncodeDecodeUtil.decodeUrl(input);

        // 验证结果
        assertEquals("https://example.com/path?query=value", result);
    }

    /**
     * 测试边界条件：空字符串
     * 预期结果：返回null
     * 该测试用例验证了方法在处理空字符串时是否能够正确返回null。
     */
    @Test
    public void testDecodeUrl_EmptyString() {
        // 模拟输入字符串
        String input = "";

        // 调用被测方法
        String result = EncodeDecodeUtil.decodeUrl(input);

        // 验证结果
        assertNull(result);
    }

    /**
     * 测试边界条件：仅包含空格的字符串
     * 预期结果：返回null
     * 该测试用例验证了方法在处理仅包含空格的字符串时是否能够正确返回null。
     */
    @Test
    public void testDecodeUrl_OnlySpaces() {
        // 模拟输入字符串
        String input = "   ";

        // 调用被测方法
        String result = EncodeDecodeUtil.decodeUrl(input);

        // 验证结果
        assertNull(result);
    }

    /**
     * 测试边界条件：输入为null
     * 预期结果：返回null（StringUtils.isBlank(null)返回true）
     * 该测试用例验证了方法在处理null输入时是否能够正确返回null。

     */
    @Test
    public void testDecodeUrl_NullInput() {
        // 模拟输入字符串
        String input = null;

        // 调用被测方法
        String result = EncodeDecodeUtil.decodeUrl(input);

        // 验证结果
        assertNull(result);

    }

    /**
     * 测试异常处理：解码过程中抛出异常
     * 预期结果：抛出RuntimeException
     * 该测试用例验证了方法在处理解码过程中抛出异常时是否能够正确捕获并抛出RuntimeException。
     */
    @Test
    public void testDecodeUrl_DecodingException() {
        // 模拟输入字符串
        String input = "%";

        // 验证异常
        assertThrows(RuntimeException.class, () -> {
            EncodeDecodeUtil.decodeUrl(input);
        });
    }

    @Test
    public void testEncodeWithMD5_NormalInput() {
        String input = "hello";
        String result = EncodeDecodeUtil.encodeWithMD5(input);
        assertNotNull(result);
        assertEquals(32, result.length());
    }

    @Test
    public void testEncodeWithMD5_EmptyString() {
        String input = "";
        String result = EncodeDecodeUtil.encodeWithMD5(input);
        assertNotNull(result);
        assertEquals(32, result.length());
    }

    @Test
    public void testEncodeWithMD5_NullInput() {
        String input = null;
        String result = EncodeDecodeUtil.encodeWithMD5(input);
        assertNull(result);
    }

    @Test
    public void testEncodeWithSHA1_NormalInput() {
        String input = "hello";
        String result = EncodeDecodeUtil.encodeWithSHA1(input);
        assertNotNull(result);
        assertEquals(40, result.length());
    }

    @Test
    public void testEncodeWithSHA1_EmptyString() {
        String input = "";
        String result = EncodeDecodeUtil.encodeWithSHA1(input);
        assertNotNull(result);
        assertEquals(40, result.length());
    }

    @Test
    public void testEncodeWithSHA1_NullInput() {
        String input = null;
        String result = EncodeDecodeUtil.encodeWithSHA1(input);
        assertNull(result);
    }

    @Test
    public void testEncodeWithSHA256_NormalInput() {
        String input = "hello";
        String result = EncodeDecodeUtil.encodeWithSHA256(input);
        assertNotNull(result);
        assertEquals(64, result.length());
    }

    @Test
    public void testEncodeWithSHA256_EmptyString() {
        String input = "";
        String result = EncodeDecodeUtil.encodeWithSHA256(input);
        assertNotNull(result);
        assertEquals(64, result.length());
    }

    @Test
    public void testEncodeWithSHA256_NullInput() {
        String input = null;
        String result = EncodeDecodeUtil.encodeWithSHA256(input);
        assertNull(result);
    }

    @Test
    public void testEncode_ValidAlgorithm() {
        String input = "hello";
        String result = EncodeDecodeUtil.encode("MD5", input);
        assertNotNull(result);
        assertEquals(32, result.length());
    }

    @Test
    public void testEncode_NullInput() {
        String result = EncodeDecodeUtil.encode("MD5", null);
        assertNull(result);
    }

    @Test
    public void testEncode_InvalidAlgorithm() {
        String input = "hello";
        assertThrows(RuntimeException.class, () -> {
            EncodeDecodeUtil.encode("INVALID", input);
        });
    }

    @Test
    public void testEncodeBase64_NormalInput() {
        String input = "hello world";
        String result = EncodeDecodeUtil.encodeBase64(input);
        assertEquals("aGVsbG8gd29ybGQ=", result);
    }

    @Test
    public void testEncodeBase64_EncodingException() {
        Base64.Encoder mockEncoder = Mockito.mock(Base64.Encoder.class);
        Mockito.when(mockEncoder.encodeToString(Mockito.any(byte[].class)))
                .thenThrow(new RuntimeException("Encoding failed"));
        
        Base64.Encoder originalEncoder = Base64.getEncoder();
        try {
            // Use reflection to replace the encoder temporarily
            java.lang.reflect.Field field = Base64.class.getDeclaredField("encoder");
            field.setAccessible(true);
            field.set(null, mockEncoder);
            
            String input = "test";
            assertThrows(RuntimeException.class, () -> {
                EncodeDecodeUtil.encodeBase64(input);
            });
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            try {
                java.lang.reflect.Field field = Base64.class.getDeclaredField("encoder");
                field.setAccessible(true);
                field.set(null, originalEncoder);
            } catch (Exception e) {
                // ignore
            }
        }
    }

    @Test

    public void testEncodeBase64_EmptyString() {
        String input = "";
        String result = EncodeDecodeUtil.encodeBase64(input);
        assertNull(result);
    }

    @Test
    public void testEncodeBase64_OnlySpaces() {
        String input = "   ";
        String result = EncodeDecodeUtil.encodeBase64(input);
        assertNull(result);
    }

    @Test
    public void testEncodeBase64_NullInput() {
        String input = null;
        String result = EncodeDecodeUtil.encodeBase64(input);
        assertNull(result);
    }

    @Test
    public void testDecodeBase64_NormalInput() {
        String input = "aGVsbG8gd29ybGQ=";
        String result = EncodeDecodeUtil.decodeBase64(input);
        assertEquals("hello world", result);
    }

    @Test
    public void testDecodeBase64_EmptyString() {
        String input = "";
        String result = EncodeDecodeUtil.decodeBase64(input);
        assertNull(result);
    }

    @Test
    public void testDecodeBase64_OnlySpaces() {
        String input = "   ";
        String result = EncodeDecodeUtil.decodeBase64(input);
        assertNull(result);
    }

    @Test
    public void testDecodeBase64_NullInput() {
        String input = null;
        String result = EncodeDecodeUtil.decodeBase64(input);
        assertNull(result);
    }

    @Test
    public void testDecodeBase64_InvalidInput() {
        String input = "not-valid-base64!!!";
        assertThrows(RuntimeException.class, () -> {
            EncodeDecodeUtil.decodeBase64(input);
        });
    }

    @Test
    public void testEncodeUrl_NormalInput() {
        String input = "hello world";
        String result = EncodeDecodeUtil.encodeUrl(input);
        assertEquals("hello+world", result);
    }

    @Test
    public void testEncodeUrl_SpecialCharacters() {
        String input = "a=b&c=d";
        String result = EncodeDecodeUtil.encodeUrl(input);
        assertNotNull(result);
    }

    @Test
    public void testEncodeUrl_EmptyString() {
        String input = "";
        String result = EncodeDecodeUtil.encodeUrl(input);
        assertNull(result);
    }

    @Test
    public void testEncodeUrl_OnlySpaces() {
        String input = "   ";
        String result = EncodeDecodeUtil.encodeUrl(input);
        assertNull(result);
    }

    @Test
    public void testEncodeUrl_NullInput() {
        String input = null;
        String result = EncodeDecodeUtil.encodeUrl(input);
        assertNull(result);
    }

}
