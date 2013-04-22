import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * User: nick
 * Date: 19/04/13
 * Time: 19:59
 */
public class SidebarUtils {

    /**
     * Read file contents to a list of String, excluding any comment lines starting with the character #
     */
    public static List<String> readFile( File file ) {
        List<String> result = new ArrayList<String>();
        try {
            if ( file.canRead()) {
                BufferedReader reader = new BufferedReader( new FileReader(file));
                String line = null;
                while( ( line = reader.readLine() ) != null ) {
                    if ( ! line.startsWith("#")) {
                        result.add(line);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return result;
    }

    public static void writeFile(File file, String s) {
        try {
            PrintWriter out = new PrintWriter(file.getPath());
            out.print(s);
            out.flush();
            out.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
