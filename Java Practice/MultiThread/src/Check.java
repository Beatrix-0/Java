public class Check extends Thread {
    private String label;
    private int start;
    private int end;
    private boolean printOdd;

    public Check(String label, int start, int end) {
        this.label = label;
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        for (int i = start; i <= end; i++) {
            if (i % 2 != 0) {
                System.out.println(label + ": " + i);
            } else if (i % 2 == 0) {
                System.out.println(label + ": " + i);
            }
        }
    }
}
