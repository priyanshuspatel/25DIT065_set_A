package club.app;

import club.model.BasicMembership;
import club.model.Freezable;
import club.model.FreezeLimitException;
import club.model.Membership;
import club.model.PremiumMembership;
import club.model.InvalidDurationException;

public class Main {
    public static void main(String[] args) {
        Membership[] memberships = new Membership[4];

        memberships[0] = new BasicMembership("Asha", 3);
        memberships[1] = new BasicMembership("Ravi");
        memberships[2] = new PremiumMembership("Meera", 6);
        memberships[3] = new PremiumMembership("Karan", 12);

        for (Membership member : memberships) {
            System.out.println("Created: " + member.receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException exception) {
            System.out.println("Rejected: " + exception.getMessage());
        }

        handleFreeze(memberships[2], 20);
        handleFreeze(memberships[2], 15);
        handleFreeze(memberships[3], 30);
        handleFreeze(memberships[0], 10);

        double totalFees = 0.0;

        for (Membership member : memberships) {
            totalFees += member.totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println("Total fees: Rs. " + String.format("%.2f", totalFees));
    }

    private static void handleFreeze(Membership member, int days) {
        if (member instanceof Freezable) {
            Freezable freezableMember = (Freezable) member;

            try {
                freezableMember.freeze(days);
                System.out.println(member.getName() + ": frozen " + days + " day(s)");
            } catch (FreezeLimitException exception) {
                System.out.println(member.getName() + ": " + exception.getMessage());
            }
        } else {
            System.out.println(member.getName()
                + ": freezing not available for " + member.type());
        }
    }
}
