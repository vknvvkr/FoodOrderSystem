package org.example.infrastructure.repository;

import java.util.*;
import org.example.domain.entity.*;
import org.example.domain.repository.BookingRepository;
import org.example.infrastructure.datasource.DatabaseConfig;

public class BookingRepositoryImpl implements BookingRepository {

    private DatabaseConfig db;

    public BookingRepositoryImpl(DatabaseConfig db) {
        this.db = db;
    }

    // READ
    public List<BookingData> findAll() throws Exception {

        List<BookingData> list = new ArrayList<>();

        try (var c = db.connect();
             var s = c.createStatement();
             var r = s.executeQuery("SELECT * FROM bookings")) {

            while (r.next()) {
                list.add(new BookingData(
                        r.getInt("id"),
                        r.getString("login"),
                        r.getString("movie"),
                        r.getInt("seat"),
                        r.getBoolean("paid"),
                        r.getBoolean("cancelled")));
            }
        }

        return list;
    }

    // CREATE
    public int add(String login, Booking b) throws Exception {

        String sql = "INSERT INTO bookings(login,movie,seat,paid,cancelled)"
                + " VALUES(?,?,?,0,0)";

        try (var c = db.connect();
             var s = c.prepareStatement(sql)) {

            s.setString(1, login);
            s.setString(2, b.getTicket().getMovie().getTitle());
            s.setInt(3, b.getTicket().getSeat().getNumber());

            s.executeUpdate();

            try (var q = c.createStatement();
                 var r = q.executeQuery("SELECT last_insert_rowid()")) {

                r.next();
                return r.getInt(1);
            }
        }
    }

    // UPDATE
    public void update(int id, boolean paid,
                       boolean cancelled) throws Exception {

        try (var c = db.connect();
             var s = c.prepareStatement(
                     "UPDATE bookings SET paid=?, cancelled=? WHERE id=?")) {

            s.setBoolean(1, paid);
            s.setBoolean(2, cancelled);
            s.setInt(3, id);

            s.executeUpdate();
        }
    }

    // DELETE
    public void delete(int id) throws Exception {

        try (var c = db.connect();
             var s = c.prepareStatement(
                     "DELETE FROM bookings WHERE id=?")) {

            s.setInt(1, id);
            s.executeUpdate();
        }
    }
}