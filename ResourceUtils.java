import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import java.awt.Image;
import java.io.IOException;
import java.net.URL;

/**
 * Shared helpers for loading bundled application resources in a classpath-safe
 * way.
 */
public final class ResourceUtils {
    private ResourceUtils() {
    }

    /**
     * Loads an image from the classpath.
     *
     * @param resourcePath resource path relative to the classpath root
     * @return loaded image
     * @throws IOException if the resource is missing or unreadable
     */
    public static Image loadImage(String resourcePath) throws IOException {
        URL resourceUrl = ResourceUtils.class.getResource(normalize(resourcePath));
        if (resourceUrl == null) {
            throw new IOException("Resource not found: " + resourcePath);
        }
        return ImageIO.read(resourceUrl);
    }

    /**
     * Loads and scales an image while preserving aspect ratio.
     *
     * @param resourcePath resource path relative to the classpath root
     * @param maxWidth     maximum display width
     * @param maxHeight    maximum display height
     * @return scaled image icon
     * @throws IOException if the resource is missing or unreadable
     */
    public static ImageIcon loadScaledIcon(String resourcePath, int maxWidth, int maxHeight) throws IOException {
        Image image = loadImage(resourcePath);
        int originalWidth = image.getWidth(null);
        int originalHeight = image.getHeight(null);

        if (originalWidth <= 0 || originalHeight <= 0) {
            throw new IOException("Invalid image dimensions for resource: " + resourcePath);
        }

        double ratio = Math.min((double) maxWidth / originalWidth, (double) maxHeight / originalHeight);
        ratio = Math.min(1.0, ratio);

        int scaledWidth = Math.max(1, (int) Math.round(originalWidth * ratio));
        int scaledHeight = Math.max(1, (int) Math.round(originalHeight * ratio));

        Image scaled = image.getScaledInstance(scaledWidth, scaledHeight, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    private static String normalize(String resourcePath) {
        return resourcePath.startsWith("/") ? resourcePath : "/" + resourcePath;
    }
}
