import java.io.File;
import java.io.FileFilter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Created with IntelliJ IDEA.
 * User: nick
 * Date: 18/04/13
 * Time: 15:58
 * To change this template use File | Settings | File Templates.
 */
public class WikiFileFilter implements FileFilter {

    private Map<String, Pattern> filterExpressions = new HashMap<String, Pattern>();

    public WikiFileFilter(List<String> filters) {
        for(String s : filters) {
            filterExpressions.put(s, Pattern.compile(s));    
        }
    }
    
    public boolean accept(File f) {
        boolean result = true;
        for ( Pattern p : filterExpressions.values()) {
            Matcher m = p.matcher(f.getName());
            result &= ! m.matches();
        }
        return result;
    }
}
