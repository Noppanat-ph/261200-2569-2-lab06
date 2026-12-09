public class BaseFighter extends BaseCharacter implements Fighter {
    private static final int baseHP = 200;
    private static final int baseAtk = 35;
    private static final int baseDef = 20;

    public BaseFighter(String _name, String _team, int _level) {
        super(_name, _team, _level, baseHP, baseAtk, baseDef);
    }

    /** โจมตีปกติใส่เป้าหมาย
     *  requires: canAttack()
     *  effect: ประมวลผลสถานะพิษของผู้โจมตีก่อน จากนั้นหากผู้โจมตียังมีชีวิตอยู่
     *          จะสร้างความเสียหายเท่ากับ attackPower ให้แก่ target (สามารถถูก Block ได้)
     *          และแสดงข้อความผลการต่อสู้ทางหน้าจอ
     *  @param target ที่ต้องการโจมตี
     */
    @Override
    public void attack(Characters target) {
        nextTurn();
        if (!canAttack(target)) return;
        IO.println(name + " โจมตีปกติใส่ " + target.getName());
        damageTo(target, this.attackPower, false);
    }

    @Override
    public void heavyAttack(Characters target) {
        nextTurn();
        if (!canAttack(target)) return;
        IO.println(name + " ใช้ Heavy Attack ใส่ " + target.getName());
        damageTo(target, this.attackPower * 1.5, true);
    }

    @Override
    public void block() {
        nextTurn();
        if (!isAlive()) return;
        this.isBlocking = true;
        IO.println(name + " ตั้งท่า Block (โอกาสสำเร็จ 50%)");
    }
}
