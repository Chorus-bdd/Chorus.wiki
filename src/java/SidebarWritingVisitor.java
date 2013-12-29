/**
 * Created with IntelliJ IDEA.
 * User: nick
 * Date: 18/04/13
 * Time: 16:09
 * To change this template use File | Settings | File Templates.
 */
public class SidebarWritingVisitor implements WikiNodeVisitor {
    
    private StringBuilder sb = new StringBuilder();
    
    public void visit(WikiNode wikiNode) {
        if (wikiNode.isDirectory()) {
            processDirectory(wikiNode);
        } else {
            processFile(wikiNode);
        }
    }

    private void processFile(WikiNode wikiNode) {
        String buffer = wikiNode.isInSubFolder() ? "&nbsp;&nbsp;" : "";
        sb.append("* - " + buffer + "[[" + wikiNode.getHumanReadableName() + "|" + wikiNode.getLinkPageName() + "]]" +  System.getProperty("line.separator"));
    }

    private void processDirectory(WikiNode wikiNode) {
        if ( wikiNode.isTopLevel() ) {
            sb.append("\n**" + wikiNode.getHumanReadableName() + "**" +  System.getProperty("line.separator"));
        } else if ( ! wikiNode.isRoot() ) {
            sb.append("* - *" + wikiNode.getHumanReadableName() +"*" +  System.getProperty("line.separator"));
        }
    }
    
    public String getSidebarMarkdown() {
        return sb.toString();
    }

}
