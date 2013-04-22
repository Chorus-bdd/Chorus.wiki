/**
 * Created with IntelliJ IDEA.
 * User: GA2EBBU
 * Date: 19/04/13
 * Time: 14:06
 */
public class RegexPostProcessor implements SidebarPostProcessor {

    private String pattern;
    private String replacement;

    public RegexPostProcessor(String replacement) {
        String[] tokens = replacement.split("=");
        if ( tokens.length == 2) {
            this.pattern = tokens[0];
            this.replacement = tokens[1];
        } else {
            throw new UnsupportedOperationException(
                "Expected pattern in the form pattern=replacement, but got " + replacement
            );
        }
    }
    
    public String postProcess(String sidebar) {
        return sidebar.replaceAll(pattern, replacement);
    }
}
