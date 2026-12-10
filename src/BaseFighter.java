public class BaseFighter extends BaseCharacter implements Fighter {
    private static final int baseHP = 200;
    private static final int baseAtk = 35;
    private static final int baseDef = 20;

    /** สร้างตัวละครอาชีพ fighter
     *  effects: สร้างตัวละครกำหนดชื่อ ทีม เลเวล และค่าพลังเริ่มต้นตามเลเวล
     *  @param _name ชื่อของตัวละคร
     *  @param _team ชื่อทีมที่ตัวละครอยู่
     *  @param _level เลเวลของตัวละคร
     */
    public BaseFighter(String _name, String _team, int _level) {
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

    /** โจมตีหนักสร้างความเสียหายรุนแรง และทะลุป้องกัน
     *  requires: ผู้โจมตีและเป้าหมายต้อง ผ่าน canAttack
     *  effects: ดูสถานะพิษก่อนเริ่ม จากนั้นสร้างความเสียหาย 1.5 เท่าของโจมตีปกติ ให้เป้าหมาย และทะลุการป้องกัน แล้วแสดงข้อความแจ้งเตือน
     *  @param target เป้าหมายที่ต้องการ
     */
    @Override
    public void heavyAttack(Characters target) {
        nextTurn();
        if (!canAttack(target)) return;
        IO.println(name + " ใช้ Heavy Attack ใส่ " + target.getName());
        damageTo(target, this.attackPower * 1.5, true);
    }

    /** ป้องกันการโจมตี
     *  requires: ผู้ใช้ต้องยังไม่ตาย
     *  effects: ดูสถานะพืษ แล้วเปลี่ยนสถานะป้องกันเป็น true
     */
    @Override
    public void block() {
        nextTurn();
        if (!isAlive()) return;
        this.isBlocking = true;
        IO.println(name + " ตั้งท่า Block (โอกาสสำเร็จ 50%)");
    }
}
