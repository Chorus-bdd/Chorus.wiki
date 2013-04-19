/**
 * Created with IntelliJ IDEA.
 * User: GA2EBBU
 * Date: 19/04/13
 * Time: 14:06
 */
public class RegexPostProcessor implements SidebarPostProcessor {

    private String pattern;
    private String replacement;

    public RegexPostProcessor(String pattern, String replacement) {
        this.pattern = pattern;
        this.replacement = replacement;
    }
    
    public String postProcess(String sidebar) {
        return sidebar.replaceAll(pattern, replacement);
    }
}
