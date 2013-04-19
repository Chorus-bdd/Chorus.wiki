import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * User: GA2EBBU
 * Date: 19/04/13
 * Time: 13:44
 */
public class SidebarWriter {

    private File rootDir;
    private File sidebarFile;
    private List<SidebarPostProcessor> postProcessors;
    private final WikiNode root;

    public SidebarWriter(File rootDir, File sidebarFile) {
        this.rootDir = rootDir;
        this.sidebarFile = sidebarFile;

        root = new WikiNode(rootDir, 0);
        
        postProcessors = Arrays.asList(
           new SidebarHeaderPostProcessor(root),
           new RegexPostProcessor("J Unit", "JUnit"),
           new RegexPostProcessor("Chorus.wiki", "Chorus")                
        );
    }
    
    public WikiNode writeSidebar() {
        buildWikiNodeTree(root, 1);

        SidebarWritingVisitor v = new SidebarWritingVisitor();
        root.accept(v);

        String s = v.getSidebarMarkdown();
        
        for (SidebarPostProcessor p : postProcessors) {
            s = p.postProcess(s);
        }
        
        System.out.println(s);

        writeSidebar(sidebarFile, s);
        return root;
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
        if (children != null) {
            Arrays.sort(children, new Comparator<File>() {
                public int compare(File o1, File o2) {
                    return o1.getName().compareTo(o2.getName());
                }
            });
            orderedChildren.addAll(Arrays.asList(children));
        }
        return children;
    }
}
