package com.myticket.util;

import com.myticket.model.Booking;
import com.myticket.model.Movie;
import com.myticket.model.Schedule;
import com.myticket.model.Ticket;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

public class StorageManager {

    private static final Path DATA_FILE = Paths.get(
            System.getProperty("user.home"),
            ".myticket",
            "myticket-data.ser"
    );

    private StorageManager() {
    }

    public static void saveData(
            ArrayList<Movie> movies,
            ArrayList<Schedule> schedules,
            ArrayList<Booking> bookings,
            ArrayList<Ticket> tickets,
            int movieCounter,
            int scheduleCounter,
            int bookingCounter,
            int ticketCounter) throws IOException {

        Path directory = DATA_FILE.getParent();
        Files.createDirectories(directory);

        DataSnapshot snapshot = new DataSnapshot(
                movies, schedules, bookings, tickets,
                movieCounter, scheduleCounter, bookingCounter, ticketCounter
        );

        Path temporaryFile = DATA_FILE.resolveSibling(
                DATA_FILE.getFileName() + ".tmp"
        );

        try (ObjectOutputStream output = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(temporaryFile)))) {
            output.writeObject(snapshot);
        }

        try {
            Files.move(
                    temporaryFile,
                    DATA_FILE,
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING,
                    java.nio.file.StandardCopyOption.ATOMIC_MOVE
            );
        } catch (java.nio.file.AtomicMoveNotSupportedException e) {
            Files.move(
                    temporaryFile,
                    DATA_FILE,
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING
            );
        }
    }

    public static DataSnapshot loadData() throws IOException, ClassNotFoundException {
        if (!Files.exists(DATA_FILE)) {
            return null;
        }

        try (ObjectInputStream input = new ObjectInputStream(
                new BufferedInputStream(Files.newInputStream(DATA_FILE)))) {
            Object savedObject = input.readObject();

            if (!(savedObject instanceof DataSnapshot)) {
                throw new IOException("The saved data file has an unsupported format.");
            }

            return (DataSnapshot) savedObject;
        }
    }

    public static String getDataFileLocation() {
        return DATA_FILE.toString();
    }

    public static class DataSnapshot implements Serializable {

        private static final long serialVersionUID = 1L;

        private final ArrayList<Movie> movies;
        private final ArrayList<Schedule> schedules;
        private final ArrayList<Booking> bookings;
        private final ArrayList<Ticket> tickets;

        private final int movieCounter;
        private final int scheduleCounter;
        private final int bookingCounter;
        private final int ticketCounter;

        public DataSnapshot(
                ArrayList<Movie> movies,
                ArrayList<Schedule> schedules,
                ArrayList<Booking> bookings,
                ArrayList<Ticket> tickets,
                int movieCounter,
                int scheduleCounter,
                int bookingCounter,
                int ticketCounter) {

            this.movies = new ArrayList<>(movies);
            this.schedules = new ArrayList<>(schedules);
            this.bookings = new ArrayList<>(bookings);
            this.tickets = new ArrayList<>(tickets);

            this.movieCounter = movieCounter;
            this.scheduleCounter = scheduleCounter;
            this.bookingCounter = bookingCounter;
            this.ticketCounter = ticketCounter;
        }

        public ArrayList<Movie> getMovies() {
            return new ArrayList<>(movies);
        }

        public ArrayList<Schedule> getSchedules() {
            return new ArrayList<>(schedules);
        }

        public ArrayList<Booking> getBookings() {
            return new ArrayList<>(bookings);
        }

        public ArrayList<Ticket> getTickets() {
            return new ArrayList<>(tickets);
        }

        public int getMovieCounter() {
            return movieCounter;
        }

        public int getScheduleCounter() {
            return scheduleCounter;
        }

        public int getBookingCounter() {
            return bookingCounter;
        }

        public int getTicketCounter() {
            return ticketCounter;
        }
    }
}
