public class Cinema {
    private Seat[][] cinema;

    // to do, connect to maven(done) and postgre
    public Cinema() {
        cinema = new Seat[5][8];

        for (int row = 0; row < cinema.length; row++) {
            for (int col = 0; col < cinema[row].length; col++) {
                cinema[row][col] = new Seat(row, col, false);
            }
        }
    }

    public void displaySeats() {
        for (int row = 0; row < cinema.length; row++) {
            for (int col = 0; col < cinema[row].length; col++) {
                if (cinema[row][col].isBooked() == true) {
                    System.out.print("X" + " ");
                } else {
                    System.out.print("O" + " ");
                }
            }
            System.out.println();
        }
    }

    public int countAvailableSeats() {
        int count = 0;
        for (int row = 0; row < cinema.length; row++) {
            for (int col = 0; col < cinema[row].length; col++) {
                if (cinema[row][col].isBooked() == false) {
                    count++;
                }
            }
        }
        return count;
    }

    public int countBookedSeats() {
        int booked = 0;
        for (int row = 0; row < cinema.length; row++) {
            for (int col = 0; col < cinema[row].length; col++) {
                if (cinema[row][col].isBooked() == false) {
                    booked++;
                }
            }
        }

        return booked;
    }

    public void bookSeat(int row, int number) {
        if (cinema[row][number].isBooked()) {
            System.out.println("Seat is already booked.");
        } else {
            cinema[row][number].book();
            System.out.println("Seat booked.");
        }
    }

    public void cancelSeat(int row, int number) {
        cinema[row][number].cancel();
    }
}
