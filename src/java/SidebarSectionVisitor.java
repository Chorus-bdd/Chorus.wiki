import java.io.File;

/**
 * Created with IntelliJ IDEA.
 * User: GA2EBBU
 * Date: 19/04/13
 * Time: 13:42
 */
public class SidebarSectionVisitor implements WikiNodeVisitor{

    public void visit(WikiNode wikiNode) {
        
        if ( wikiNode.isDirectory() && ! wikiNode.isRoot()) {
            File root = wikiNode.getFile();
            File target = new File(root, "_Sidebar.md");
            
            new SidebarWriter(root, target).writeSidebar();
        }
    }
}
