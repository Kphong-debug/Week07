import java.util.ArrayList;
import java.util.List;

abstract class FileSystemItem{
    protected String name;
    private Folder parent;

    public FileSystemItem(String name){
        this.name = name;
        this.parent = null;
    }

    public void setParent(Folder parent) {
        this.parent = parent;
    }

    public String getPath() {
        if (this.parent == null) 
            return '/' + this.name;
        return this.parent.getPath() + '/' + this.name; 
    }

    public abstract void print(String indent);

}

class FileItem extends FileSystemItem{
    private double size;

    public FileItem(String name, double size){
        super(name);
        this.size = size;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "File: " + this.name + "(" + this.size + ")");
    }
}

class Shortcut extends FileSystemItem{
    private FileSystemItem target;

    public Shortcut(String name, FileSystemItem target){
        super(name);
        this.target = target;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "Shortcut: " + this.name + " -> " + this.getPath());
    }
}
class Folder extends FileSystemItem{
    private List<FileSystemItem> childrens = new ArrayList<>();
    public Folder(String name){
        super(name);
    }

    public void add(FileSystemItem item){
        childrens.add(item);
        item.setParent(this);
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "Folder: " + this.name);
        for (FileSystemItem children : childrens)
            children.print(indent + " ");
    }
}
public class Main {
    public static void main(String[] args) {
        Folder root = new Folder("root");
        Folder docs = new Folder("docs");

        FileItem aTxt = new FileItem("a.txt", 12);
        FileItem bTxt = new FileItem("b.txt", 8);
        FileItem readme = new FileItem("readme.md", 4);

        Shortcut aShortcut = new Shortcut("a-shortcut", aTxt);

        docs.add(aTxt);
        docs.add(bTxt);
        docs.add(aShortcut);

        root.add(docs);
        root.add(readme);

        root.print("");
    }
}
