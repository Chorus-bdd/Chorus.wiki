import java.io.File;
import java.util.LinkedList;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * User: nick
 * Date: 18/04/13
 * Time: 15:51
 * To change this template use File | Settings | File Templates.
 */
public class WikiNode {
    
    private List<WikiNode> childNodes = new LinkedList<WikiNode>();
    private File file;
    private int level;

    public WikiNode(File file, int level) {
        this.file = file;
        this.level = level;
    }
    
    public void accept(WikiNodeVisitor v) {
        v.visit(this);
        for ( WikiNode w : childNodes) {
            w.accept(v);
        }
    }
    
    public void addChild(WikiNode w) {
        childNodes.add(w);
    }

    public File getFile() {
        return file;
    }
    
    public String getHumanReadableName() {
        //camel case so split and add a space before each capital letter, remove trailing.md
        String n = getLinkPageName();
        n = n.replaceAll("\\d+-", "");
        n = n.replaceAll("QuickStart", "");
        n = n.replaceAll("([A-Z])", " $1").trim();
        return n;
    }

    public String getLinkPageName() {
        //Just the file name without .md extension
        return file.getName().replaceAll(".md", "");
    }

    @Override
    public String toString() {
        return "WikiNode{" +
                "file=" + file +
                '}';
    }

    public boolean isDirectory() {
        return file.isDirectory();
    }

    public boolean isTopLevel() {
        return level == 1;
    }

    public boolean isRoot() {
        return level == 0;
    }

    public boolean isInSubFolder() {
        return level > 2;
    }
}
