package com.myticket.proxy;

import javax.swing.ImageIcon;
import java.io.File;
import java.net.URL;

public class RealMoviePoster implements MoviePoster {

    private final String thumbnailPath;
    private final String highResolutionPath;

    private ImageIcon thumbnail;
    private ImageIcon highResolutionPoster;

    public RealMoviePoster(String thumbnailPath, String highResolutionPath) {
        this.thumbnailPath = thumbnailPath;
        this.highResolutionPath = highResolutionPath;
    }

    @Override
    public ImageIcon getThumbnail() {
        if (thumbnail == null) {
            thumbnail = loadImage(thumbnailPath);

            // Fallback to high-resolution poster if no separate thumbnail file is provided
            if ((thumbnail == null || thumbnail.getIconWidth() <= 0)
                    && highResolutionPath != null
                    && !highResolutionPath.equals(thumbnailPath)) {
                thumbnail = loadImage(highResolutionPath);
            }
        }

        return thumbnail;
    }

    @Override
    public ImageIcon getHighResolutionPoster() {
        if (highResolutionPoster == null) {
            highResolutionPoster = loadImage(highResolutionPath);
        }

        return highResolutionPoster;
    }

    private ImageIcon loadImage(String path) {
        if (path == null || path.trim().isEmpty()) {
            return new ImageIcon();
        }

        // 1. Try loading from classpath (e.g., "posters/M001.jpg" -> "/posters/M001.jpg")
        String resourcePath = path.startsWith("src/main/resources/")
                ? path.substring("src/main/resources/".length())
                : path;
        if (!resourcePath.startsWith("/")) {
            resourcePath = "/" + resourcePath;
        }

        URL resourceUrl = getClass().getResource(resourcePath);
        if (resourceUrl != null) {
            return new ImageIcon(resourceUrl);
        }

        // 2. Fallback to filesystem path
        File file = new File(path);
        if (file.exists() && file.isFile()) {
            return new ImageIcon(file.getAbsolutePath());
        }

        System.out.println("Poster image not found: " + path);
        return new ImageIcon();
    }
}
