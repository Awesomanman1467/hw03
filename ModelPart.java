import java.util.ArrayList;
import java.util.HashMap;

public class ModelPart {
private String name;
private ArrayList<ModelPart> children = new ArrayList<ModelPart>();
private HashMap<String, String> properties = new HashMap<String, String>();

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
// TODO: Return a string in JSON format, which looks like the following:
//       {"name": "<part name>", "<prop1 key>": "<prop1 value>"", "<prop2 key>": "<prop2 value>", "children": [{...},{...},...]}
//       * You will need to concatonate the string together and return it.
//       * You will need to loop through the properties and add it to the string
//       * You will need to loop through the children and call toJSON for each child to get these values.
//         (This is the composite pattern)
//       * The name is done for you.

String json = "{\"name\": \"" + getName() + "\"";

// TODO: add properties

if (children.size() > 0) {
json += ", \"children\":[";

// TODO: add children

json += "]";

}

json += "]}";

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