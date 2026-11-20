public class Rover_old {
    private int energy;
    private int samples;
    private int actionCount;

    public Rover_old(int energy, int samples) {
        this.energy = energy;
        this.samples = samples;
        actionCount = 0;
    }

    public int getEnergy() { return energy; }
    public int getSamples() { return samples; }
    public int getActionCount() { return actionCount; }
    public boolean isSuccess() { return samples >= 5; }
    public boolean isExhausted() { return energy == 0; }
    public boolean isStopped() { return isSuccess() || isExhausted(); }

    public String execute(int command) {
        if (isStopped()) { return "任務已停止"; }
        switch (command) {
            case 1: return explore();
            case 2: return scan();
            case 3: return charge();
            case 0: return "返回";
            default: return "無效指令";
        }
    }

    private String explore() {
        if (energy < 6) { return "能源不足"; }
        energy -= 6;
        samples += 2;
        actionCount++;
        return "成功";
    }

    private String scan() {
        if (energy < 2) { return "能源不足"; }
        energy -= 2;
        samples++;
        actionCount++;
        return "成功";
    }

    private String charge() {
        if (energy == 20) { return "能源已滿"; }
        energy += 5;
        if (energy > 20) { energy = 20; }
        actionCount++;
        return "成功";
    }
}