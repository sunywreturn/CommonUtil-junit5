package io.github.ljwlgl.util;
import org.apache.http.HttpEntity;
import org.apache.http.NameValuePair;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.HashMap;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.mockito.MockitoAnnotations;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

// 测试类定义
public class HttpUtilTest {

    @Mock
    private CloseableHttpClient client;

    @Mock
    private CloseableHttpResponse httpResponse;

    @Mock
    private HttpEntity httpEntity;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * 测试正常场景：GET请求成功返回数据
     * 预期结果：返回正确的HTTP响应内容
     */
    @Test
    @DisplayName("测试正常场景：GET请求成功返回数据")
    public void testDoGet_NormalScenario() throws IOException, URISyntaxException {
        // 模拟输入参数
        String url = "http://example.com";
        Map<String, String> queryParam = new HashMap<>();
        queryParam.put("param1", "value1");
        queryParam.put("param2", "value2");

        // 模拟HTTP响应
        when(client.execute(any(HttpGet.class))).thenReturn(httpResponse);
        when(httpResponse.getEntity()).thenReturn(httpEntity);
        when(EntityUtils.toString(httpEntity)).thenReturn("Response content");

        // 调用被测方法
        String result = HttpUtil.doGet(url, queryParam);

        // 验证结果
        assertEquals("Response content", result);
    }

    /**
     * 测试边界条件：URL为空
     * 预期结果：抛出URISyntaxException
     */
    @Test
    @DisplayName("测试边界条件：URL为空")
    public void testDoGet_EmptyURL() {
        // 模拟输入参数
        String url = "";
        Map<String, String> queryParam = new HashMap<>();

        // 验证异常
        assertThrows(URISyntaxException.class, () -> {
            HttpUtil.doGet(url, queryParam);
        });
    }

    /**
     * 测试边界条件：查询参数为空
     * 预期结果：返回正确的HTTP响应内容
     */
    @Test
    @DisplayName("测试边界条件：查询参数为空")
    public void testDoGet_EmptyQueryParam() throws IOException, URISyntaxException {
        // 模拟输入参数
        String url = "http://example.com";
        Map<String, String> queryParam = new HashMap<>();

        // 模拟HTTP响应
        when(client.execute(any(HttpGet.class))).thenReturn(httpResponse);
        when(httpResponse.getEntity()).thenReturn(httpEntity);
        when(EntityUtils.toString(httpEntity)).thenReturn("Response content");

        // 调用被测方法
        String result = HttpUtil.doGet(url, queryParam);

        // 验证结果
        assertEquals("Response content", result);
    }

    /**
     * 测试异常处理：HTTP请求执行失败
     * 预期结果：抛出IOException
     */
    @Test
    @DisplayName("测试异常处理：HTTP请求执行失败")
    public void testDoGet_HTTPRequestFailure() throws URISyntaxException, IOException {
        // 模拟输入参数
        String url = "http://example.com";
        Map<String, String> queryParam = new HashMap<>();

        // 模拟HTTP请求执行失败
        when(client.execute(any(HttpGet.class))).thenThrow(new IOException("HTTP request failed"));

        // 验证异常
        assertThrows(IOException.class, () -> {
            HttpUtil.doGet(url, queryParam);
        });
    }

    /**
     * 测试异常处理：HTTP响应实体为空
     * 预期结果：抛出IOException
     */
    @Test
    @DisplayName("测试异常处理：HTTP响应实体为空")
    public void testDoGet_HTTPResponseEntityNull() throws IOException, URISyntaxException {
        // 模拟输入参数
        String url = "http://example.com";
        Map<String, String> queryParam = new HashMap<>();

        // 模拟HTTP响应实体为空
        when(client.execute(any(HttpGet.class))).thenReturn(httpResponse);
        when(httpResponse.getEntity()).thenReturn(null);

        // 验证异常
        assertThrows(IOException.class, () -> {
            HttpUtil.doGet(url, queryParam);
        });
    }

    /**
     * 测试异常处理：HTTP响应实体转换失败
     * 预期结果：抛出IOException
     */
    @Test
    @DisplayName("测试异常处理：HTTP响应实体转换失败")
    public void testDoGet_HTTPResponseEntityConversionFailure() throws IOException, URISyntaxException {
        // 模拟输入参数
        String url = "http://example.com";
        Map<String, String> queryParam = new HashMap<>();

        // 模拟HTTP响应实体转换失败
        when(client.execute(any(HttpGet.class))).thenReturn(httpResponse);
        when(httpResponse.getEntity()).thenReturn(httpEntity);
        when(EntityUtils.toString(httpEntity)).thenThrow(new IOException("Entity conversion failed"));

        // 验证异常
        assertThrows(IOException.class, () -> {
            HttpUtil.doGet(url, queryParam);
        });
    }
}
