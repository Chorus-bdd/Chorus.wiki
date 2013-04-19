import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * User: nick
 * Date: 18/04/13
 * Time: 15:45
 * To change this template use File | Settings | File Templates.
 */
public class GenerateSidebar {
        
    public GenerateSidebar() {
        File rootDir = new File(System.getProperty("user.dir"));
        File sidebarFile = new File(rootDir, "Home/_Sidebar.md");
        writeSidebar(rootDir, sidebarFile);
    }

    private void writeSidebar(File rootDir, File sidebarFile) {
        WikiNode root = new WikiNode(rootDir, 0);
        buildWikiNodeTree(root, 1);

        SidebarWritingVisitor v = new SidebarWritingVisitor();
        root.accept(v);

        String s = v.getSidebarMarkdown();
        System.out.println(s);

        writeSidebar(sidebarFile, s);
    }

    private void writeSidebar(File sidebarFile, String s) {
        try {
            PrintWriter out = new PrintWriter(sidebarFile.getPath());
            out.print(s);
            out.flush();
            out.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();  
        }
    }

    private void buildWikiNodeTree(WikiNode parent, int level) {

        List<File> orderedChildren = new ArrayList<File>();
        addChildren(parent, orderedChildren, false);
        addChildren(parent, orderedChildren, true);
        
        for (File c : orderedChildren) {
            WikiNode child = new WikiNode(c, level);
            parent.addChild(child);
            buildWikiNodeTree(child, level + 1);
        }
    }

    private File[] addChildren(WikiNode parent, List<File> orderedChildren, boolean directories) {
        File[] children = parent.getFile().listFiles(new WikiFileFilter(directories));
        if ( children != null) {
            Arrays.sort(children, new Comparator<File>() {
                public int compare(File o1, File o2) {
                    return o1.getName().compareTo(o2.getName());
                }
            });
            orderedChildren.addAll(Arrays.asList(children));    
        }
        return children;
    }

    public static void main(String[] args) {
        new GenerateSidebar();        
    }
}

  
