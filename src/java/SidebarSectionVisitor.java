import java.io.File;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * User: GA2EBBU
 * Date: 19/04/13
 * Time: 13:42
 */
public class SidebarSectionVisitor implements WikiNodeVisitor{

    private List<String> excludeFilePatterns;
    private List<String> postProcessReplacements;

    public SidebarSectionVisitor(List<String> excludeFilePatterns, List<String> postProcessReplacements) {
        this.excludeFilePatterns = excludeFilePatterns;
        this.postProcessReplacements = postProcessReplacements;
    }
    
    public void visit(WikiNode wikiNode) {
        
        if ( wikiNode.isDirectory() && ! wikiNode.isRoot() && ! new File(wikiNode.getFile(), "suppressSidebar").exists()) {
            File root = wikiNode.getFile();
            File target = new File(root, "_Sidebar.md");
            
            new SidebarWriter(root, target, excludeFilePatterns, postProcessReplacements).writeSidebar();
        }
    }
}
