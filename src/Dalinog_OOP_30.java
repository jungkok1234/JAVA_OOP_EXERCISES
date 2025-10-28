public class Dalinog_OOP_30 {
    public static void main(String[] args) {
        GymMembership m1 = new GymMembership("Alice", "Basic", 3);
        GymMembership m2 = new GymMembership("Ben", "Standard", 12);
        PremiumMembership p1 = new PremiumMembership("Clara", 18, true, true);

        System.out.println(m1);
        System.out.printf("Total fee: %.2f | Special offer? %b%n%n", m1.calculateFee(), m1.isEligibleForSpecialOffer());

        System.out.println(m2);
        System.out.printf("Total fee: %.2f | Special offer? %b%n%n", m2.calculateFee(), m2.isEligibleForSpecialOffer());

        System.out.println(p1);
        System.out.printf("Total fee: %.2f | Special offer? %b%n", p1.calculateFee(), p1.isEligibleForSpecialOffer());
    }
}

class GymMembership {
    private String memberName;
    private String membershipType; // Basic, Standard, Premium
    private int durationMonths;    // duration in months

    public GymMembership(String memberName, String membershipType, int durationMonths) {
        this.memberName = memberName == null ? "" : memberName;
        this.membershipType = membershipType == null ? "Basic" : membershipType;
        this.durationMonths = Math.max(0, durationMonths);
    }

    public String getMemberName() { return memberName; }
    public String getMembershipType() { return membershipType; }
    public int getDurationMonths() { return durationMonths; }

    public void setMemberName(String memberName) { this.memberName = memberName == null ? "" : memberName; }
    public void setMembershipType(String membershipType) { this.membershipType = membershipType == null ? "Basic" : membershipType; }
    public void setDurationMonths(int durationMonths) { this.durationMonths = Math.max(0, durationMonths); }

    // monthly base rates by membership type
    protected double monthlyRate() {
        switch (membershipType.trim().toLowerCase()) {
            case "standard": return 35.0;
            case "premium":  return 60.0;
            default:         return 20.0; // Basic
        }
    }

    // Calculate total fee applying duration discounts:
    // - 10% discount for 12+ months
    // - 5% discount for 6-11 months
    public double calculateFee() {
        double base = monthlyRate() * durationMonths;
        double discount = 0.0;
        if (durationMonths >= 12) discount = 0.10;
        else if (durationMonths >= 6) discount = 0.05;
        double total = base * (1.0 - discount);
        return Math.round(total * 100.0) / 100.0;
    }

    // Eligibility for special offer (simple heuristic)
    // Premium members always eligible; Standard with 12+ months; Basic if 24+ months
    public boolean isEligibleForSpecialOffer() {
        String t = membershipType == null ? "" : membershipType.trim().toLowerCase();
        if ("premium".equals(t)) return true;
        if ("standard".equals(t) && durationMonths >= 12) return true;
        return "basic".equals(t) && durationMonths >= 24;
    }

    @Override
    public String toString() {
        return String.format("Member: %s | Type: %s | Duration: %d months",
                memberName, membershipType, durationMonths);
    }
}

class PremiumMembership extends GymMembership {
    private boolean personalTrainerAvailable;
    private boolean spaAccess;
    private double trainerMonthlyFee = 30.0; // optional extra if trainer is provided
    private double spaMonthlyFee = 25.0;     // optional extra if spa is provided

    public PremiumMembership(String memberName, int durationMonths, boolean personalTrainerAvailable, boolean spaAccess) {
        super(memberName, "Premium", Math.max(0, durationMonths));
        this.personalTrainerAvailable = personalTrainerAvailable;
        this.spaAccess = spaAccess;
    }

    public boolean hasPersonalTrainer() { return personalTrainerAvailable; }
    public boolean hasSpaAccess() { return spaAccess; }

    public void setPersonalTrainerAvailable(boolean available) { this.personalTrainerAvailable = available; }
    public void setSpaAccess(boolean spaAccess) { this.spaAccess = spaAccess; }

    @Override
    public double calculateFee() {
        double base = super.monthlyRate() * getDurationMonths();
        double extras = 0.0;
        if (personalTrainerAvailable) extras += trainerMonthlyFee * getDurationMonths();
        if (spaAccess) extras += spaMonthlyFee * getDurationMonths();

        // Premium members receive an additional 5% loyalty discount for 12+ months
        double discount = 0.0;
        if (getDurationMonths() >= 12) discount = 0.05;

        double total = (base + extras) * (1.0 - discount);
        return Math.round(total * 100.0) / 100.0;
    }

    @Override
    public boolean isEligibleForSpecialOffer() {
        // Premium members are eligible; if both trainer and spa are included and duration >= 6, extra offer applies
        if (hasPersonalTrainer() && hasSpaAccess() && getDurationMonths() >= 6) return true;
        return super.isEligibleForSpecialOffer();
    }

    @Override
    public String toString() {
        return String.format("Member: %s | Type: Premium | Duration: %d months | Trainer: %b | Spa: %b",
                getMemberName(), getDurationMonths(), personalTrainerAvailable, spaAccess);
    }
}
