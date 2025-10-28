public class Dalinog_OOP_8 {
    public static void main(String[] args) {
        TrafficLight t = new TrafficLight(LightColor.RED, 30);
        System.out.println(t);

        // cycle to next color
        t.next();
        System.out.println("After next(): " + t);

        // check states
        System.out.println("isRed? " + t.isRed());
        System.out.println("isGreen? " + t.isGreen());

        // force change and update duration
        t.changeTo(LightColor.GREEN, 45);
        System.out.println("Forced change: " + t);
    }
}

enum LightColor {
    RED, YELLOW, GREEN
}

class TrafficLight {
    private LightColor color;
    private int durationSeconds; // duration for the current color in seconds

    public TrafficLight(LightColor color, int durationSeconds) {
        if (color == null) color = LightColor.RED;
        this.color = color;
        this.durationSeconds = Math.max(0, durationSeconds);
    }

    public LightColor getColor() { return color; }
    public int getDurationSeconds() { return durationSeconds; }

    public void setDurationSeconds(int seconds) { this.durationSeconds = Math.max(0, seconds); }

    public void changeTo(LightColor newColor) {
        if (newColor != null) this.color = newColor;
    }

    public void changeTo(LightColor newColor, int durationSeconds) {
        changeTo(newColor);
        setDurationSeconds(durationSeconds);
    }

    // advance to the next color in the sequence RED -> GREEN -> YELLOW -> RED
    public void next() {
        switch (color) {
            case RED:    changeTo(LightColor.GREEN);  break;
            case GREEN:  changeTo(LightColor.YELLOW); break;
            case YELLOW: changeTo(LightColor.RED);    break;
            default:     changeTo(LightColor.RED);    break;
        }
    }

    public boolean isRed()    { return color == LightColor.RED; }
    public boolean isGreen()  { return color == LightColor.GREEN; }
    public boolean isYellow() { return color == LightColor.YELLOW; }

    @Override
    public String toString() {
        return String.format("TrafficLight[color=%s, duration=%ds]", color, durationSeconds);
    }
}
