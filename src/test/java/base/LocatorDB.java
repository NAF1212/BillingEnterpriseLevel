package base;

import java.util.HashMap;
import java.util.Map;

public class LocatorDB {

	static Map<String, ElementMeta> elementMap = new HashMap<>();

    static {

        elementMap.put("loginBtn",
                new ElementMeta("button", "Login", "loginBtn"));

        elementMap.put("cancelBtn",
                new ElementMeta("button", "Cancel", "cancelBtn"));

        elementMap.put("updateBtn",
                new ElementMeta("button", "Update", "updateBtn"));

    }

    public static ElementMeta get(String elementName) {

        return elementMap.get(elementName);

    }
}

