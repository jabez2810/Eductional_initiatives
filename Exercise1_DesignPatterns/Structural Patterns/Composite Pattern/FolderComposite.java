// FolderComposite.java
import java.util.ArrayList;
import java.util.List;

public class FolderComposite implements FileComponent {
    private final String name;
    private final List<FileComponent> children = new ArrayList<>();

    public FolderComposite(String name) {
        this.name = name;
    }

    public void add(FileComponent component) {
        children.add(component);
    }

    public void remove(FileComponent component) {
        children.remove(component);
    }

    @Override
    public void showDetails(String indent) {
        System.out.println(indent + "+ Folder: " + name);
        for (FileComponent child : children) {
            child.showDetails(indent + "   ");
        }
    }

    @Override
    public long getSize() {
        long total = 0;
        for (FileComponent child : children) {
            total += child.getSize();
        }
        return total;
    }
}
