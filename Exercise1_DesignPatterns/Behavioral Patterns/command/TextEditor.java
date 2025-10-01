// TextEditor.java
public class TextEditor {
    private String text = "";
    private String clipboard = "";

    public void setText(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public String copy() {
        clipboard = text;
        System.out.println("Copied: " + clipboard);
        return clipboard;
    }

    public void paste() {
        text = text + clipboard;
        System.out.println("Pasted: " + clipboard);
        System.out.println("Current text: " + text);
    }
}
