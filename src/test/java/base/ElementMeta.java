package base;

public class ElementMeta {

	private String tag;
	private String text;
	private String id;

	public ElementMeta(String tag, String text, String id) {
		this.tag = tag;
		this.text = text;
		this.id = id;
	}

	public String getTag() {
		return tag;
	}

	public String getText() {
		return text;
	}

	public String getId() {
		return id;
	}
}
