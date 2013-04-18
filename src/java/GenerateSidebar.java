import java.io.File;
import java.util.Arrays;
import java.util.Comparator;

/**
 * Created with IntelliJ IDEA.
 * User: nick
 * Date: 18/04/13
 * Time: 15:45
 * To change this template use File | Settings | File Templates.
 */
public class GenerateSidebar {
        
    public GenerateSidebar() {
        File f = new File(System.getProperty("user.dir"));

        WikiNode root = new WikiNode(f, 0);
        buildWikiNodeTree(root, 1);
        
        SidebarWritingVisitor v = new SidebarWritingVisitor();
        root.accept(v);
        
        String s = v.getSidebarMarkdown();
        System.out.println(s);
    }

    private void buildWikiNodeTree(WikiNode parent, int level) {
        File[] children = parent.getFile().listFiles(new WikiFileFilter());
        if ( children != null ) {

            Arrays.sort(children, new Comparator<File>() {
                public int compare(File o1, File o2) {
                    return o1.getName().compareTo(o2.getName());
                }
            });
            
            
            for (File c : children) {
                WikiNode child = new WikiNode(c, level);
                parent.addChild(child);
                buildWikiNodeTree(child, level + 1);
            }
        }
    }
    
    public static void main(String[] args) {
        new GenerateSidebar();        
    }
}

  
