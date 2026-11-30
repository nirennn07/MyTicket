package com.myticket.view;

import com.myticket.model.Movie;
import com.myticket.proxy.MoviePoster;
import com.myticket.proxy.MoviePosterProxy;
import com.myticket.service.BookingService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.ArrayList;
import java.util.function.Consumer;

public class MoviePanel extends JPanel {

    private final BookingService bookingService;
    private final Consumer<Movie> onMovieSelected;

    // Bound automatically from MoviePanel.form
    private JPanel rootPanel;
    private JPanel movieListPanel;
    private JScrollPane movieListScrollPane;
    private JList<Movie> movieList;

    private JPanel movieInfoPanel;
    private JPanel posterPanel;
    private JLabel posterLabel;
    private JLabel posterHintLabel;
    private JScrollPane detailsScrollPane;
    private JTextArea movieDetails;
    private JButton selectMovieButton;

    private DefaultListModel<Movie> movieListModel;
    private Movie selectedMovie;
    private final ArrayList<MoviePoster> moviePosters;

    public MoviePanel(
            BookingService bookingService,
            Consumer<Movie> onMovieSelected) {

        this.bookingService = bookingService;
        this.onMovieSelected = onMovieSelected;
        this.moviePosters = new ArrayList<>();

        setLayout(new BorderLayout());
        add(rootPanel, BorderLayout.CENTER);

        configureBoundComponents();
        setupListeners();
        refreshMovies();
    }

    // Backward-compatible constructor
    public MoviePanel(BookingService bookingService) {
        this(bookingService, movie -> JOptionPane.showMessageDialog(
                null,
                "Schedule selection will be implemented."
        ));
    }

    // =========================================================
    // COMPONENT BEHAVIOR (NON-LAYOUT)
    // =========================================================

    private void configureBoundComponents() {
        movieListModel = new DefaultListModel<>();
        movieList.setModel(movieListModel);
        movieList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        movieList.setFixedCellHeight(38);

        // Keep selected movie text readable regardless of the active Look and Feel.
        final Color selectedBlue = new Color(40, 100, 232);
        final Color normalText = new Color(15, 23, 42);

        movieList.setSelectionBackground(selectedBlue);
        movieList.setSelectionForeground(Color.WHITE);
        movieList.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list,
                    Object value,
                    int index,
                    boolean isSelected,
                    boolean cellHasFocus) {

                JLabel cell = (JLabel) super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus
                );

                cell.setOpaque(true);
                cell.setBorder(BorderFactory.createEmptyBorder(7, 9, 7, 9));

                if (isSelected) {
                    cell.setBackground(selectedBlue);
                    cell.setForeground(Color.WHITE);
                } else {
                    cell.setBackground(Color.WHITE);
                    cell.setForeground(normalText);
                }

                return cell;
            }
        });

        posterLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        selectMovieButton.setEnabled(false);

        if (posterHintLabel != null) {
            posterHintLabel.setText("Click poster to view full size");
        }

        // Refit the selected poster whenever the poster area changes size.
        posterLabel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent event) {
                if (selectedMovie != null) {
                    displayThumbnail(selectedMovie);
                }
            }
        });
    }

    // =========================================================
    // LISTENERS
    // =========================================================

    private void setupListeners() {
        movieList.addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                Movie movie = movieList.getSelectedValue();
                if (movie != null) {
                    displayMovieDetails(movie);
                }
            }
        });

        selectMovieButton.addActionListener(event -> {
            if (selectedMovie != null && onMovieSelected != null) {
                onMovieSelected.accept(selectedMovie);
            }
        });

        posterLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                if (selectedMovie != null) {
                    showHighResolutionPoster();
                }
            }
        });
    }

    // =========================================================
    // MOVIE DISPLAY
    // =========================================================

    public void refreshMovies() {
        movieListModel.clear();
        moviePosters.clear();

        ArrayList<Movie> movies = bookingService.getMovies();

        for (Movie movie : movies) {
            movieListModel.addElement(movie);

            String movieID = movie.getMovieID();
            String thumbnailPath = "posters/" + movieID + "_thumbnail.jpg";
            String highResolutionPath = "posters/" + movieID + ".jpg";

            MoviePoster poster = new MoviePosterProxy(thumbnailPath, highResolutionPath);
            moviePosters.add(poster);
        }

        selectedMovie = null;
        movieDetails.setText("");
        posterLabel.setIcon(null);
        posterLabel.setText("Select a movie to view its poster");
        selectMovieButton.setEnabled(false);
    }

    private void displayMovieDetails(Movie movie) {
        selectedMovie = movie;

        movieDetails.setText(
                "Movie Title: " + movie.getTitle()
                        + "\n\nGenre: " + movie.getGenre()
                        + "\n\nDuration: " + movie.getDuration() + " minutes"
                        + "\n\nRating: " + movie.getRating()
                        + "\n\nDescription:\n" + movie.getDescription()
        );

        selectMovieButton.setEnabled(true);
        displayThumbnail(movie);
    }

    // =========================================================
    // PROXY PATTERN - THUMBNAIL
    // =========================================================

    private void displayThumbnail(Movie movie) {
        int index = movieListModel.indexOf(movie);
        if (index < 0 || index >= moviePosters.size()) {
            return;
        }

        MoviePoster poster = moviePosters.get(index);
        ImageIcon thumbnail = poster.getThumbnail();

        if (thumbnail == null || thumbnail.getIconWidth() <= 0) {
            posterLabel.setIcon(null);
            posterLabel.setText("<html><center>POSTER GOES HERE<br>(" + movie.getTitle() + ")</center></html>");
            return;
        }

        int availableW = Math.max(1, posterLabel.getWidth() - 16);
        int availableH = Math.max(1, posterLabel.getHeight() - 16);

        // Preserve the poster's aspect ratio and fit it inside the available area.
        double scale = Math.min(
                (double) availableW / thumbnail.getIconWidth(),
                (double) availableH / thumbnail.getIconHeight()
        );

        int targetW = Math.max(1, (int) (thumbnail.getIconWidth() * scale));
        int targetH = Math.max(1, (int) (thumbnail.getIconHeight() * scale));

        Image scaledImage = thumbnail.getImage().getScaledInstance(
                targetW,
                targetH,
                Image.SCALE_SMOOTH
        );

        posterLabel.setIcon(new ImageIcon(scaledImage));
        posterLabel.setText("");
    }

    // =========================================================
    // PROXY PATTERN - HIGH RESOLUTION POSTER
    // =========================================================

    private void showHighResolutionPoster() {
        int index = movieListModel.indexOf(selectedMovie);
        if (index < 0 || index >= moviePosters.size()) {
            return;
        }

        MoviePoster poster = moviePosters.get(index);
        ImageIcon highResolutionPoster = poster.getHighResolutionPoster();

        if (highResolutionPoster == null || highResolutionPoster.getIconWidth() <= 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "High-resolution poster is unavailable.",
                    "Poster Not Found",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        int originalWidth = highResolutionPoster.getIconWidth();
        int originalHeight = highResolutionPoster.getIconHeight();

        int maxWidth = 600;
        int maxHeight = 800;

        double scale = Math.min(
                (double) maxWidth / originalWidth,
                (double) maxHeight / originalHeight
        );

        int newWidth = (int) (originalWidth * scale);
        int newHeight = (int) (originalHeight * scale);

        Image scaledImage = highResolutionPoster
                .getImage()
                .getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);

        JLabel imageLabel = new JLabel(new ImageIcon(scaledImage));

        JOptionPane.showMessageDialog(
                this,
                imageLabel,
                selectedMovie.getTitle(),
                JOptionPane.PLAIN_MESSAGE
        );
    }
}