public class Member {
    private String name;
    private int points;

    public Member(String name, int points) {
        this.name = name;
        this.points = points;
        System.out.println("Member 建構子: " + name);
    }

    public String getName() { return name; }
    public int getPoints() { return points; }

    public String describe() {
        return "會員 " + name + " / 點數=" + points;
    }
}