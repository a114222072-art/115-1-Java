public class VipMember extends Member {
    private int bonusCount;

    public VipMember(String name, int points) {
        super(name, points); // 必須在第一行呼叫父類別建構子
        this.bonusCount = 0;
        System.out.println("VipMember 建構子: " + name);
    }

    public void claimBonus() {
        bonusCount++;
    }

    @Override
    public String describe() {
        return "VIP " + super.describe() + " / 獎勵次數=" + bonusCount;
    }
}