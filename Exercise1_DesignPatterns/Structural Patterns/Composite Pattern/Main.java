// Main.java
public class Main {
    public static void main(String[] args) {
        FileComponent textFile = new FileLeaf("notes.txt", 1200, FileType.TEXT);
        FileComponent imageFile = new FileLeaf("photo.jpg", 400000, FileType.IMAGE);
        FileComponent videoFile = new FileLeaf("movie.mp4", 3400000, FileType.VIDEO);

        FolderComposite subFolder = new FolderComposite("Pictures");
        subFolder.add(imageFile);

        FolderComposite mainFolder = new FolderComposite("Home");
        mainFolder.add(textFile);
        mainFolder.add(videoFile);
        mainFolder.add(subFolder);

        mainFolder.showDetails("");
        System.out.println("\nTotal size: " + mainFolder.getSize() + " bytes");
    }
}
