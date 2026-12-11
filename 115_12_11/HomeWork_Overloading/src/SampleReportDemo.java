public class SampleReportDemo {
    public static void main(String[] args) {
        Rover r = new StandardRover(20, 0);
        SampleReport.print("一般車", r);
        SampleReport.print("直接數字", 5);
    }
}