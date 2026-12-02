public class MemberDemo {
    public static void main(String[] args) {
        Member amy = new Member("Amy", 12);
        VipMember bob = new VipMember("Bob", 28);
        bob.claimBonus();

        Member memberView = bob; // 向上轉型：父類別參考指向子類別物件

        System.out.println(amy.describe());
        System.out.println(bob.describe());
        System.out.println(memberView.describe());

        // memberView.claimBonus(); // 編譯錯誤：Member 型態沒有宣告 claimBonus()
    }
}