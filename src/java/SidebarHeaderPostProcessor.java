import java.io.File;

/**
 * Created with IntelliJ IDEA.
 * User: GA2EBBU
 * Date: 19/04/13
 * Time: 14:07
 */
public class SidebarHeaderPostProcessor implements SidebarPostProcessor {

    private WikiNode rootNode;

    public SidebarHeaderPostProcessor(WikiNode rootNode) {
        this.rootNode = rootNode;
    }
    
    public String postProcess(String sidebar) {
        return "## &nbsp;" + rootNode.getHumanReadableName() + "" +  System.getProperty("line.separator") + sidebar;
    }
}
