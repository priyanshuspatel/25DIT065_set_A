package club.model;

public abstract class Membership {
    private static int membershipCounter = 0;
    private final String Person_ID;
    private final String name;
    private final int months;

    public Membership(String name, int months) {
        if (months < 1 || months > 24) {
            throw new InvalidDurationException("Invalid duration: " + months + " (allowed 1 to 24)");
        }
        this.name = name;
        this.months = months;
        membershipCounter++;
        this.Person_ID = String.format("FC%03d", membershipCounter);
    }

    public Membership(String name) {
        this(name, 1);
    }

    public String getPerson_ID() {
        return Person_ID;
    }

    public String getName() {
        return name;
    }

    public int getMonths() {
        return months;
    }

    public abstract String type();

    protected abstract double monthlyFee();

    public double totalFee() {
        return monthlyFee() * months;
    }

    public String receipt() {
        return Person_ID + " " + name + " " + type() + " " + months
            + " month(s) Rs. " + String.format("%.2f", totalFee());
    }

    public static int getCreated() {
        return membershipCounter;
    }
}
