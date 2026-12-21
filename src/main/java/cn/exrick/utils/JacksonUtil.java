package cn.exrick.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class JacksonUtil {
    private static Logger log = LoggerFactory.getLogger(JacksonUtil.class);
    private static ObjectMapper objectMapper;
    private static ObjectMapper ignoreUnknownObjectMapper;

    private JacksonUtil() {
        super();
    }

    public static <T> T readValue(String jsonString, Class<T> targetClassType) {
        if (objectMapper == null) {
            objectMapper = new ObjectMapper();
        }
        try {
            return objectMapper.readValue(jsonString, targetClassType);
        } catch (Exception e) {
            log.error("JacksonUtil_readValue_error", e);
        }
        return null;
    }

    public static <T> T readValue(String jsonString, TypeReference<T> targetClassType) {
        if (objectMapper == null) {
            objectMapper = new ObjectMapper();
        }
        try {
            return objectMapper.readValue(jsonString, targetClassType);
        } catch (Exception e) {
            log.error("JacksonUtil_readValue_error", e);
        }
        return null;
    }

    public static <T> T ignoreUnknownReadValue(String jsonString, Class<T> targetClassType) {
        if (ignoreUnknownObjectMapper == null) {
            ignoreUnknownObjectMapper = new ObjectMapper().disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        }
        try {
            return ignoreUnknownObjectMapper.readValue(jsonString, targetClassType);
        } catch (Exception e) {
            log.error("JacksonUtil_ignoreUnknownReadValue_error", e);
        }
        return null;
    }

    public static String toJsonString(Object obj) {
        if (objectMapper == null) {
            objectMapper = new ObjectMapper();
        }
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (Exception e) {
            log.error("JacksonUtil_toJsonString_error", e);
        }
        return null;
    }

    public static String toJsonStringNoNull(Object obj) {
        if (objectMapper == null) {
            objectMapper = new ObjectMapper();
        }
        try {
            objectMapper.setSerializationInclusion(Include.NON_NULL);
            return objectMapper.writeValueAsString(obj);

        } catch (Exception e) {
            log.error("JacksonUtil_toJsonStringNoNull_error", e);
        }
        return null;
    }

    public static <T> T readValueByByte(byte[] jsonData, Class<T> targetClassType) {
        if (objectMapper == null) {
            objectMapper = new ObjectMapper();
        }
        try {
            return objectMapper.readValue(jsonData, targetClassType);
        } catch (Exception e) {
            log.error("JacksonUtil_readValueByByte_error", e);
        }
        return null;
    }
    
    //构建空json
    public static ObjectNode buildJson() {
        if (objectMapper == null) {
            objectMapper = new ObjectMapper();
        }
        return objectMapper.createObjectNode();
    }
    
    //转换json
    public static JsonNode custStringToJson(String jsonString) {
        JsonNode jsonNode = null;
        if(jsonString == null || "".equals(jsonString)) {
            return jsonNode;
        }
        if (objectMapper == null) {
            objectMapper = new ObjectMapper();
        }
        try {
            jsonNode = objectMapper.readTree(jsonString);
        } catch (Exception e) {
            log.error("JacksonUtil_custStringToJson_error", e);
        }
        return jsonNode;
    }
    
    public static void main(String[] args) {
        ObjectNode on = buildJson();
        on.put("age", 0);
        on.put("address", "");
        on.put("name", "sssss");
        on.put("marred", false);
        String json = on.toString();
        System.out.println(json);
        
        JsonNode js = custStringToJson(json);
        JsonNode jsonName = js.path("name");
        String jsonText = jsonName.asText();

        System.out.println(jsonName);
        System.out.println(jsonText);
    }
}