import java.io.*;
import java.util.*;

/**
 * Created with IntelliJ IDEA.
 * User: GA2EBBU
 * Date: 19/04/13
 * Time: 13:44
 */
public class SidebarWriter {

    private File rootDir;
    private File sidebarFile;
    private List<String> fileFilterPatterns;
    private List<SidebarPostProcessor> postProcessors;
    private final WikiNode root;

    public SidebarWriter(File rootDir, File sidebarFile, List<String> fileFilterPatterns, List<String> replacements) {
        this.rootDir = rootDir;
        this.sidebarFile = sidebarFile;
        this.fileFilterPatterns = fileFilterPatterns;

        root = new WikiNode(rootDir, 0);
        
        postProcessors = new ArrayList<SidebarPostProcessor>();
        postProcessors.add(new SidebarHeaderPostProcessor(root));
        for ( String replacement : replacements) {
            postProcessors.add(new RegexPostProcessor(replacement));
        }
    }
    
    public WikiNode writeSidebar() {
        buildWikiNodeTree(root, 1);

        SidebarWritingVisitor v = new SidebarWritingVisitor();
        root.accept(v);

        String s = v.getSidebarMarkdown();
        
        for (SidebarPostProcessor p : postProcessors) {
            s = p.postProcess(s);
        }
        
        SidebarUtils.writeFile(sidebarFile, s);
        return root;
    }

    private void buildWikiNodeTree(WikiNode parent, int level) {

        if ( parent.isDirectory() ) {
        
            File pageOrderFile = new File(parent.getFile(), "pageOrder");
            
            List<String> pageOrder = SidebarUtils.readFile(pageOrderFile);
            
            Map<String, File> files = getChildren(parent);
            List<String> actualOrdering = new ArrayList<String>();
            
            //first add an children from page order which actually exist
            for ( String s : pageOrder) {
                File child = files.remove(s);
                if ( child != null) {
                    processChild(parent, level, child, actualOrdering);
                }
            }
            
            //then add all the rest which were not in page order
            Iterator<Map.Entry<String, File>> i = files.entrySet().iterator();
            for (File f : files.values()) {
                processChild(parent, level, f, actualOrdering);
            }
            
            //now write the updated page order
            writePageOrder(actualOrdering, pageOrderFile);
        }
    
    }

    private void writePageOrder(List<String> actualOrdering, File pageOrderFile) {
        StringBuilder sb = new StringBuilder();
        for (String s : actualOrdering) {
            sb.append(s).append("" +  System.getProperty("line.separator"));
        }
        SidebarUtils.writeFile(pageOrderFile, sb.toString());
    }

    private void processChild(WikiNode parent, int level, File c, List<String> actualOrdering) {
        if ( c != null) {
            actualOrdering.add(c.getName());            
            WikiNode child = new WikiNode(c, level);
            parent.addChild(child);
            buildWikiNodeTree(child, level + 1);
        }
    }

    private Map<String, File> getChildren(WikiNode parent) {
        Map<String, File> fileNames = new LinkedHashMap<String,File>();
        File parentFile = parent.getFile();
        File[] children = parentFile.listFiles(new WikiFileFilter(fileFilterPatterns));
        if (children != null) {
            for ( File f : children ) {
                fileNames.put(f.getName(), f);
            }
        }
        return fileNames;
    }

}
