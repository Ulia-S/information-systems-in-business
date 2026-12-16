package pr13;

import java.time.LocalDateTime;

public class SelfCheck {
    public static void main(String[] args) {
        boolean ok = true;
        try {
            BookingRepository repo = new BookingRepository();
            BookingService svc = new BookingService(repo);
            LocalDateTime now = LocalDateTime.of(2026, 10, 1, 9, 0);

            Booking b1 = svc.book("B1", "R1",
                    LocalDateTime.of(2026, 10, 1, 10, 0),
                    LocalDateTime.of(2026, 10, 1, 11, 0), now);
            ok &= b1.duration().toMinutes() == 60;

            ok &= svc.isAvailable("R1",
                    LocalDateTime.of(2026, 10, 1, 12, 0),
                    LocalDateTime.of(2026, 10, 1, 12, 15));

            boolean minRejected = false;
            try {
                svc.book("B2", "R1",
                        LocalDateTime.of(2026, 10, 1, 12, 0),
                        LocalDateTime.of(2026, 10, 1, 12, 14), now);
            } catch (IllegalArgumentException e) { minRejected = true; }
            ok &= minRejected;

            ok &= svc.isAvailable("R2",
                    LocalDateTime.of(2026, 10, 2, 8, 0),
                    LocalDateTime.of(2026, 10, 2, 8, 0).plusHours(8).plusMinutes(25));

            boolean maxRejected = false;
            try {
                svc.book("B3", "R2",
                        LocalDateTime.of(2026, 10, 2, 8, 0),
                        LocalDateTime.of(2026, 10, 2, 8, 0).plusHours(8).plusMinutes(26), now);
            } catch (IllegalArgumentException e) { maxRejected = true; }
            ok &= maxRejected;

            ok &= svc.isAvailable("R1",
                    LocalDateTime.of(2026, 10, 1, 11, 0),
                    LocalDateTime.of(2026, 10, 1, 12, 0));

            ok &= !svc.isAvailable("R1",
                    LocalDateTime.of(2026, 10, 1, 10, 30),
                    LocalDateTime.of(2026, 10, 1, 11, 30));

            boolean pastRejected = false;
            try {
                svc.book("B4", "R3",
                        LocalDateTime.of(2026, 10, 1, 8, 0),
                        LocalDateTime.of(2026, 10, 1, 9, 0), now);
            } catch (IllegalArgumentException e) { pastRejected = true; }
            ok &= pastRejected;

            boolean badInterval = false;
            try {
                svc.book("B5", "R3",
                        LocalDateTime.of(2026, 10, 1, 10, 0),
                        LocalDateTime.of(2026, 10, 1, 10, 0), now);
            } catch (IllegalArgumentException e) { badInterval = true; }
            ok &= badInterval;

            ok &= !svc.isAvailable(null,
                    LocalDateTime.of(2026, 10, 1, 10, 0),
                    LocalDateTime.of(2026, 10, 1, 11, 0));

            ok &= svc.isAvailable("R4",
                    LocalDateTime.of(2026, 10, 1, 23, 0),
                    LocalDateTime.of(2026, 10, 2, 1, 0));

            ok &= repo.findByRoom("R1").size() == 1;

        } catch (Exception e) {
            System.out.println("FAIL exception " + e.getMessage());
            ok = false;
        }
        System.out.println(ok ? "PASS" : "FAIL  complete TODO methods");
    }
}