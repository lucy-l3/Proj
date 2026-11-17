public class Seat {
    private int row;
    private int number;
    private boolean booked;

    // constructor and methods

    public Seat(int row, int number, boolean booked) {
        this.row = row;
        this.number = number;
        this.booked = booked;
    }

    public int getRow() {
        return this.row;
    }

    public int getNumber() {
        return this.number;
    }

    public void book() {
        booked = true;
    }

    public void cancel() {
        booked = false;
    }

    public boolean isBooked() {
        return this.booked;
    }

}
