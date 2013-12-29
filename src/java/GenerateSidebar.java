import java.io.File;
import java.util.ArrayList;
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

        List<String> fileFilterPatterns = readConfigFile(rootDir, "fileFilterPatterns");
        List<String> postProcessReplacements = readConfigFile(rootDir, "postProcessReplacements");

        WikiNode root = new SidebarWriter(rootDir, sidebarFile, fileFilterPatterns, postProcessReplacements).writeSidebar();
        root.accept(new SidebarSectionVisitor(fileFilterPatterns, postProcessReplacements, rootDir));
    }

    private List<String> readConfigFile(File rootDir, String fileName) {
        File postProcessReplacements = new File(rootDir, fileName);
        List<String> result = new ArrayList<String>();
        if ( postProcessReplacements.canRead()) {
            result = SidebarUtils.readFile(postProcessReplacements);
        }
        return result;    
    }

    public static void main(String[] args) {
        new GenerateSidebar();        
    }
}

  
