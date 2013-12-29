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
    private File rootDir;

    public SidebarSectionVisitor(List<String> excludeFilePatterns, List<String> postProcessReplacements, File rootDir) {
        this.excludeFilePatterns = excludeFilePatterns;
        this.postProcessReplacements = postProcessReplacements;
        this.rootDir = rootDir;
    }
    
    public void visit(WikiNode wikiNode) {
        
        if ( wikiNode.isDirectory() && ! wikiNode.isRoot() && ! new File(wikiNode.getFile(), "suppressSidebar").exists()) {

            File root, target;
            if ( new File(wikiNode.getFile(), "localSidebar").exists() ) {
                //write a local sidebar for the section which contains only entries local to the section
                root = wikiNode.getFile();
                target = new File(root, "_Sidebar.md");
            } else {
                root = rootDir;
                target = new File(wikiNode.getFile(), "_Sidebar.md");
            }
            new SidebarWriter(root, target, excludeFilePatterns, postProcessReplacements).writeSidebar();
        }
  
    }
}
