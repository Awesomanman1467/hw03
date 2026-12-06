import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class ModelPart {
private String name;
private ArrayList<ModelPart> children = new ArrayList<ModelPart>();
private HashMap<String, String> properties = new LinkedHashMap<String, String>();

public ModelPart(String name) {
this.name = name;
}

public void setName(String name) {
this.name = name;
}

public String getName() {
return name;
}

public void addChild(ModelPart part) {
children.add(part);
}

public ModelPart getPart(String name) {
for (ModelPart child : children) {
if (child.getName().equals(name)) {
return child;
}
}
return null;
}

public String toJSON() {
String json = "{\"name\":\"" + getName() + "\"";

for (String key : properties.keySet()) {
json += ",\"" + key + "\":\"" + properties.get(key) + "\"";
}

if (children.size() > 0) {
json += ",\"children\":[";

for (int i = 0; i < children.size(); i++) {
if (i > 0) {
json += ",";
}
json += children.get(i).toJSON();
}

json += "]";
}

json += "}";

return json;
}

String getPropertyValue(String key) {
if (properties.containsKey(key)) {
return properties.get(key);
}
return "";
}

void addProperty(String key, String val) {
properties.put(key, val);
}

public ArrayList<ModelPart> getChildren() {
return children;
}

}