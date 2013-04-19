import java.io.File;
import java.io.FileFilter;

/**
 * Created with IntelliJ IDEA.
 * User: nick
 * Date: 18/04/13
 * Time: 15:58
 * To change this template use File | Settings | File Templates.
 */
public class WikiFileFilter implements FileFilter {

    private boolean dirs;

    public WikiFileFilter(boolean dirs) {
        this.dirs = dirs;
    }

    public static String[] EXCLUDED_FILES = new String[] {
            ".idea",
            ".gitignore",
            "_Footer.md",
            "_Header.md",
            "_Sidebar.md",
            ".git",
            "src",
            "Home",
            "out",
            "1.5.1"
    };

    public static String[] EXCLUDED_EXTENSIONS = new String[] {
            ".iml",
            ".iws",
            ".jar",
            ".state",
            ".ipr"
    };
    
    public boolean accept(File f) {
        boolean result = true;
        for (String s : EXCLUDED_FILES) {
            result &= ! s.equals(f.getName());
        }

        for (String e : EXCLUDED_EXTENSIONS) {
            result &= ! f.getName().endsWith(e);
        }

        return result && (f.isDirectory() ? dirs : !dirs);
    }
}
