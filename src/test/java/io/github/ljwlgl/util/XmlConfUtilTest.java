package io.github.ljwlgl.util;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class XmlConfUtilTest {

    @Test
    void xml2JBean_ReturnsNull_WhenJAXBExceptionOccurs() throws JAXBException {
        JAXBContext mockContext = mock(JAXBContext.class);
        Unmarshaller mockUnmarshaller = mock(Unmarshaller.class);

        try (MockedStatic<JAXBContext> mockedStatic = mockStatic(JAXBContext.class)) {
            mockedStatic.when(() -> JAXBContext.newInstance(any(Class.class))).thenReturn(mockContext);
            when(mockContext.createUnmarshaller()).thenReturn(mockUnmarshaller);
            doThrow(new JAXBException("parse error")).when(mockUnmarshaller).unmarshal(any(InputStream.class));

            TestBean result = XmlConfUtil.xml2JBean(TestBean.class, new ByteArrayInputStream("<xml/>".getBytes()));

            assertNull(result);
        }
    }

    @Test
    void xml2JBean_ReturnsCorrectBean_WhenValidXmlProvided() throws JAXBException {
        JAXBContext mockContext = mock(JAXBContext.class);
        Unmarshaller mockUnmarshaller = mock(Unmarshaller.class);
        TestBean expectedBean = new TestBean();
        expectedBean.setName("testName");

        try (MockedStatic<JAXBContext> mockedStatic = mockStatic(JAXBContext.class)) {
            mockedStatic.when(() -> JAXBContext.newInstance(any(Class.class))).thenReturn(mockContext);
            when(mockContext.createUnmarshaller()).thenReturn(mockUnmarshaller);
            when(mockUnmarshaller.unmarshal(any(InputStream.class))).thenReturn(expectedBean);

            TestBean result = XmlConfUtil.xml2JBean(TestBean.class, new ByteArrayInputStream(
                    "<testBean><name>testName</name></testBean>".getBytes(StandardCharsets.UTF_8)));

            assertNotNull(result);
            assertEquals("testName", result.getName());
        }
    }

    @Test
    void xml2JBean_ReturnsNull_WhenInputStreamIsNull() throws JAXBException {
        JAXBContext mockContext = mock(JAXBContext.class);
        Unmarshaller mockUnmarshaller = mock(Unmarshaller.class);

        try (MockedStatic<JAXBContext> mockedStatic = mockStatic(JAXBContext.class)) {
            mockedStatic.when(() -> JAXBContext.newInstance(any(Class.class))).thenReturn(mockContext);
            when(mockContext.createUnmarshaller()).thenReturn(mockUnmarshaller);
            doThrow(new JAXBException("parse error")).when(mockUnmarshaller).unmarshal((InputStream) isNull());

            TestBean result = XmlConfUtil.xml2JBean(TestBean.class, null);

            assertNull(result);
        }
    }

    @XmlRootElement(name = "testBean")
    @XmlAccessorType(XmlAccessType.FIELD)
    static class TestBean {
        @XmlElement
        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}
