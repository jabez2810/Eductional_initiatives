// FileLeaf.java
public class FileLeaf implements FileComponent {
    private final String name;
    private final long size;
    private final FileType type;

    public FileLeaf(String name, long size, FileType type) {
        this.name = name;
        this.size = size;
        this.type = type;
    }

    @Override
    public void showDetails(String indent) {
        System.out.println(indent + "- File: " + name + " (" + type + ", " + size + " bytes)");
    }

    @Override
    public long getSize() {
        return size;
    }
}
