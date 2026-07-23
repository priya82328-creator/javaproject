import java.awt.*;

/**
 * All colors and fonts used in the app live here.
 * Change a value once, and it updates everywhere.
 */
public class Theme {
    // Cute pastel palette
    public static final Color BG        = new Color(253, 247, 240); // cream background
    public static final Color CARD      = Color.WHITE;
    public static final Color HEADER    = new Color(255, 182, 193); // soft pink
    public static final Color PRIMARY   = new Color(168, 213, 186); // soft mint
    public static final Color SECONDARY = new Color(174, 198, 235); // soft blue
    public static final Color WARN      = new Color(255, 179, 132); // soft peach
    public static final Color TEXT      = new Color(74, 68, 83);    // plum grey
    public static final Color BORDER    = new Color(230, 220, 225);

    public static final Font TITLE = new Font("SansSerif", Font.BOLD, 20);
    public static final Font LABEL = new Font("SansSerif", Font.BOLD, 13);
    public static final Font FIELD = new Font("SansSerif", Font.PLAIN, 13);
    public static final Font BTN   = new Font("SansSerif", Font.BOLD, 14);
}