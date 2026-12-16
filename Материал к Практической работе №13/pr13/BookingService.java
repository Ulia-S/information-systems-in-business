package pr13;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public class BookingService {
    private final BookingRepository repo;
    public static final Duration MIN_DURATION = Duration.ofMinutes(15);
    public static final Duration MAX_DURATION = Duration.ofHours(8).plusMinutes(25);
    public static final Duration BUFFER = Duration.ZERO;
    public BookingService(BookingRepository r) {
        this.repo = r;
    }

    public Booking book(String id, String room, LocalDateTime start, LocalDateTime end, LocalDateTime now) {
        validateInterval(start, end, now);  
        if (!isAvailable(room, start, end)) {
            throw new IllegalStateException("Конфликт бронирования для комнаты " + room);
        }
        Booking b = new Booking(id, room, start, end);
        repo.save(b);
        return b;
    }

    public boolean isAvailable(String room, LocalDateTime start, LocalDateTime end) {
        if (room == null || room.isBlank() || start == null || end == null) return false;
        if (!end.isAfter(start)) return false;
        List<Booking> existing = repo.findByRoom(room);
        for (Booking b : existing) {
            if (overlaps(b, start, end)) return false;
        }
        return true;
    }

    boolean overlaps(Booking b, LocalDateTime start, LocalDateTime end) {
        LocalDateTime bStart = b.start().minus(BUFFER);
        LocalDateTime bEnd = b.end().plus(BUFFER);
        return start.isBefore(bEnd) && bStart.isBefore(end);
    }

    private void validateInterval(LocalDateTime start, LocalDateTime end, LocalDateTime now) {
        if (start == null || end == null) throw new IllegalArgumentException("start/end == null");
        if (!end.isAfter(start)) throw new IllegalArgumentException("end <= start");
        Duration d = Duration.between(start, end);
        if (d.compareTo(MIN_DURATION) < 0) throw new IllegalArgumentException("Длительность < 15 мин");
        if (d.compareTo(MAX_DURATION) > 0) throw new IllegalArgumentException("Длительность > максимума");
        if (now != null && start.isBefore(now)) throw new IllegalArgumentException("Начало в прошлом");
    }
}
