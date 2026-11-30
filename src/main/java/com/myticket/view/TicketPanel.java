
package com.myticket.view;

import com.myticket.model.Booking;
import com.myticket.model.Ticket;
import com.myticket.service.BookingService;
import com.myticket.util.QRCodeGenerator;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class TicketPanel extends JPanel {

    private final BookingService bookingService;
    private final String username;

    // Bound automatically from TicketPanel.form
    private JPanel rootPanel;
    private JPanel headerCardPanel;
    private JLabel headerTitleLabel;
    private JLabel headerHintLabel;
    private JPanel mainContentPanel;

    private JPanel ticketListCardPanel;
    private JScrollPane ticketScrollPane;
    private JList<Ticket> ticketList;

    private JPanel ticketPassCardPanel;
    private JScrollPane detailsScrollPane;
    private JTextArea ticketDetailsArea;

    private JPanel qrPanel;
    private JLabel qrTitleLabel;
    private JLabel qrCodeLabel;
    private JLabel qrSubLabel;

    private DefaultListModel<Ticket> ticketListModel;

    // =====================================
    // CONSTRUCTORS
    // =====================================

    // Old constructor for compatibility
    public TicketPanel(BookingService bookingService) {
        this(bookingService, "Unknown");
    }

    // New constructor with username
    public TicketPanel(BookingService bookingService, String username) {
        this.bookingService = bookingService;
        this.username = username;

        setLayout(new BorderLayout());

        if (rootPanel != null) {
            add(rootPanel, BorderLayout.CENTER);
        }

        configureBoundComponents();
        setupListeners();
        refreshTickets();
    }

    // =====================================
    // CONFIGURE BOUND COMPONENTS
    // =====================================

    private void configureBoundComponents() {

        ticketListModel = new DefaultListModel<>();
        ticketList.setModel(ticketListModel);

        ticketList.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        ticketList.setFixedCellHeight(84);
        ticketList.setLayoutOrientation(JList.VERTICAL);
        ticketList.setVisibleRowCount(-1);

        ticketList.setBackground(Color.WHITE);

        // Remove horizontal scrollbar
        ticketScrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        // Apply custom ticket card renderer
        ticketList.setCellRenderer(new TicketListRenderer());
    }

    // =====================================
    // CUSTOM TICKET LIST RENDERER
    // =====================================

    private class TicketListRenderer extends JPanel
            implements ListCellRenderer<Ticket> {

        private final JLabel ticketIDLabel;
        private final JLabel ticketInfoLabel;

        public TicketListRenderer() {

            setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

            ticketIDLabel = new JLabel();
            ticketInfoLabel = new JLabel();

            ticketIDLabel.setFont(
                    new Font("SansSerif", Font.BOLD, 14)
            );

            ticketInfoLabel.setFont(
                    new Font("SansSerif", Font.PLAIN, 14)
            );

            ticketIDLabel.setAlignmentX(LEFT_ALIGNMENT);
            ticketInfoLabel.setAlignmentX(LEFT_ALIGNMENT);

            add(ticketIDLabel);
            add(Box.createVerticalStrut(4));
            add(ticketInfoLabel);
        }

        @Override
        public Component getListCellRendererComponent(
                JList<? extends Ticket> list,
                Ticket ticket,
                int index,
                boolean isSelected,
                boolean cellHasFocus
        ) {

            ticketIDLabel.setText(
                    "Ticket ID: " + ticket.getTicketID()
            );

            String movieTitle = escapeHtml(ticket.getMovieTitle());

            String seatNumber = escapeHtml(
                    ticket.getSeat().getSeatNumber()
            );

            ticketInfoLabel.setText(
                    "<html>Movie: " + movieTitle
                            + "<br>Seat: " + seatNumber
                            + "</html>"
            );

            if (isSelected) {

                // Selected ticket styling
                setBackground(new Color(220, 232, 250));

                ticketIDLabel.setForeground(
                        new Color(15, 35, 65)
                );

                ticketInfoLabel.setForeground(
                        new Color(15, 35, 65)
                );

                setBorder(
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createMatteBorder(
                                        0, 4, 0, 0,
                                        new Color(45, 110, 230)
                                ),
                                BorderFactory.createEmptyBorder(
                                        10, 12, 10, 8
                                )
                        )
                );

            } else {

                // Unselected ticket styling
                setBackground(Color.WHITE);

                ticketIDLabel.setForeground(
                        new Color(15, 35, 65)
                );

                ticketInfoLabel.setForeground(
                        new Color(15, 35, 65)
                );

                setBorder(
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createMatteBorder(
                                        0, 0, 1, 0,
                                        new Color(225, 230, 240)
                                ),
                                BorderFactory.createEmptyBorder(
                                        10, 16, 10, 8
                                )
                        )
                );
            }

            setOpaque(true);

            return this;
        }

        private String escapeHtml(String text) {

            if (text == null) {
                return "";
            }

            return text.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;");
        }
    }

    // =====================================
    // LISTENERS
    // =====================================

    private void setupListeners() {

        ticketList.addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                Ticket selectedTicket =
                        ticketList.getSelectedValue();

                displayTicketDetails(selectedTicket);
            }
        });
    }

    // =====================================
    // DISPLAY TICKET DETAILS
    // =====================================

    /**
     * Displays the details and QR code of a selected ticket.
     */
    private void displayTicketDetails(Ticket ticket) {

        if (ticket == null) {

            ticketDetailsArea.setText("");
            qrCodeLabel.setIcon(null);
            qrCodeLabel.setText("No ticket selected");

            return;
        }

        Booking booking = ticket.getBooking();

        String ticketType = ticket.isSeniorCitizen()
                ? "Senior Citizen"
                : "Regular";

        String addOns = booking.getAddOns();

        if (addOns == null || addOns.isBlank()) {
            addOns = "None";
        }

        ticketDetailsArea.setText(

                "TICKET DETAILS\n"
                        + "------------------------------\n"
                        + "Ticket ID: " + ticket.getTicketID() + "\n"
                        + "Movie: " + ticket.getMovieTitle() + "\n"
                        + "Seat: " + ticket.getSeat().getSeatNumber() + "\n"
                        + "Screening Date: " + ticket.getScreeningDate() + "\n"
                        + "Screening Time: " + ticket.getScreeningTime() + "\n"
                        + "Ticket Type: " + ticketType + "\n"
                        + "Ticket Price: ₱" + String.format("%.2f", ticket.getTicketPrice()) + "\n"
                        + "Discount: ₱" + String.format("%.2f", ticket.getDiscountAmount()) + "\n"
                        + "Final Ticket Price: ₱" + String.format("%.2f", ticket.getFinalPrice()) + "\n\n"

                        + "BOOKING DETAILS\n"
                        + "------------------------------\n"
                        + "Booking ID: " + booking.getBookingID() + "\n"
                        + "Booking Ticket Total: ₱" + String.format("%.2f", booking.getTotalAmount()) + "\n"
                        + "Booking Discount: ₱" + String.format("%.2f", booking.getDiscountAmount()) + "\n"
                        + "Booking Add-ons: " + addOns + "\n"
                        + "Add-on Amount: ₱" + String.format("%.2f", booking.getAddOnAmount()) + "\n"
                        + "Booking Final Amount: ₱" + String.format("%.2f", booking.getFinalAmount())
        );

        ticketDetailsArea.setCaretPosition(0);

        // Generate QR code
        try {

            BufferedImage qrImage = QRCodeGenerator.generateQRCode(
                    ticket.getQRCodeContent(),
                    185,
                    185
            );

            qrCodeLabel.setIcon(new ImageIcon(qrImage));
            qrCodeLabel.setText("");

        } catch (Exception e) {

            qrCodeLabel.setIcon(null);
            qrCodeLabel.setText("Unable to generate QR code.");

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to generate ticket QR code.\n" + e.getMessage(),
                    "QR Code Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================
    // REFRESH TICKETS
    // =====================================

    /**
     * Refreshes the ticket list for the currently logged-in user.
     */
    public void refreshTickets() {

        try {

            ticketListModel.clear();

            ArrayList<Ticket> tickets =
                    bookingService.getTicketsForUser(username);

            for (Ticket ticket : tickets) {
                ticketListModel.addElement(ticket);
            }

            ticketDetailsArea.setText("");
            qrCodeLabel.setIcon(null);
            qrCodeLabel.setText("No ticket selected");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to load tickets.\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
