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
        
        WikiNode root = new SidebarWriter().writeSidebar(rootDir, sidebarFile);
        root.accept(new SidebarSectionVisitor());
    }

   

    public static void main(String[] args) {
        new GenerateSidebar();        
    }
}

  
