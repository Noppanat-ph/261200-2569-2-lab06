public class BaseMage extends BaseCharacter implements Mage {
    private static final int baseHP = 100;
    private static final int baseAtk = 20;
    private static final int baseDef = 10;

    /** สร้างตัวละครอาชีพ mage
     *  effects: สร้างตัวละครกำหนดชื่อ ทีม เลเวล และค่าพลังเริ่มต้นตามเลเวล
     *  @param _name ชื่อของตัวละคร
     *  @param _team ชื่อทีมที่ตัวละครอยู่
     *  @param _level เลเวลของตัวละคร
     */
    public BaseMage(String _name, String _team, int _level) {
        super(_name, _team, _level, baseHP, baseAtk, baseDef);
    }

    /** โจมตีปกติใส่เป้าหมาย
     *  requires: canAttack()
     *  effects: ประมวลผลสถานะพิษของผู้โจมตีก่อน จากนั้นหากผู้โจมตียังมีชีวิตอยู่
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

    /** ร่ายเวทย์พิษใส่เป้าหมาย
     *  requires: ผู้โจมตีและเป้าหมายต้อง ผ่าน canAttack
     *  effects: ดูสถานะพิษก่อนเริ่ม จากนั้นสร้างความเสียหายแก่เป้าหมาย แล้วถ้าไม่ติด block จะทำให้เป้าหมายติดพิษ
     *          ความรุนแรงตามเลเวล และแสดงข้อความบนหน้าจอ
     *  @param target เป้าหมายที่ต้องการ
     */
    @Override
    public void spell(Characters target) {
        nextTurn();
        if (!canAttack(target)) return;

        double hpBefore = target.getHP();
        IO.println(name + " ร่ายเวทพิษ ใส่ " + target.getName());

        damageTo(target, this.attackPower + 5, false);
        if (target.isAlive() && target.getHP() < hpBefore && target instanceof BaseCharacter) {
            double poisonDmg = 10 + (2 * this.level);
            if (this.equippedRing != null) {
                poisonDmg += this.equippedRing.increaseMagicPower();
            }
            ((BaseCharacter) target).applyPoison(poisonDmg);
        }
    }

    /** ฟื้นผูพลังชีวิตแก่เป้าหมาย
     *  requires: ผู้โจมตีและเป้าหมายต้องยังมีชีวิต
     *  effects: ดูสถานะพิษก่อนเริ่ม จากนั้นฟื้นฟูเลือดของเป้าหมาย ไม่เกินค่า max hp ความสามารถในการฟื้นฟูตามเลเวลของตัวละคร
     *          และแสดงข้อความแจ้งเตือน
     *  @param target เป้าหมายที่ต้องการ
     */
    @Override
    public void heal(Characters target) {
        nextTurn();
        if (!this.isAlive() || !target.isAlive()) {
            IO.println("ไม่สามารถ Heal เป้าหมายที่ตายแล้วได้");
            return;
        }
        double healAmount = 25 + (5 * this.level);
        if (this.equippedRing != null) {
            healAmount += this.equippedRing.healBonus();
        }
        target.addStats(healAmount, 0, 0);
        IO.println(name + " Heal " + target.getName() + " +" + healAmount + " HP (HP: " + target.getHP() + ")");
    }

    /** ลดค่าพลังป้องกันแก่เป้าหมาย
     *  requires: ผู้โจมตีและเป้าหมายต้อง ผ่าน canAttack
     *  effects: ดูสถานะพิษก่อนเริ่ม จากนั้นลดค่าพลังป้องกันของเป้าหมายลง ตามระดับความสามารถของตัวละคร และแสดงข้อความแจ้งเตือน
     *  @param target เป้าหมายที่ต้องการ
     */
    @Override
    public void decreaseDefense(Characters target) {
        nextTurn();
        if (!canAttack(target)) return;

        double decreaseDef = 5 + (2 * this.level);
        if (this.equippedRing != null) {
            decreaseDef += this.equippedRing.increaseMagicPower() / 2;
        }
        IO.println(name + " ลดพลังป้องกันของ " + target.getName() + " ลง " + decreaseDef);
        target.addStats(0, 0, -decreaseDef);
    }
}
