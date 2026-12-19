package lab;

class AdminScreen {
    private final Administration administration;

    AdminScreen(Administration administration) {
        this.administration = administration;
    }

    void addSeats(int number) {
        administration.addSeats(number);
    }

    int count() {
        return administration.count();
    }
}
