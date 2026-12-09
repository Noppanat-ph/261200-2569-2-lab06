public interface Characters {
    /** คืนค่า name ของตัวละครนี้
     *  @return ชื่อของตัวละคร
     */
    String getName();

    /** คืนค่าชื่อ team ของตัวละครนี้
     *  @return ชื่อทีมที่ตัวละครอยู่
     */
    String getTeam();

    /** คืนค่า level ของตัวละครนี้ ณ ปัจจุบัน
     *  @return level ของตัวละคร ณ ปัจจุบัน
     */
    int getLevel();

    /** เลื่อน level ของตัวละครขึ้น 1 และฟื้นฟูเลือดเต็ม
     *  requires: isAlive == true
     *  effect: เพิ่มค่า level ขึ้น 1 , เพิ่มค่า maxHP +10 , attackPower +15 , defense +5
     *          ฟื้นฟูค่า hp ให้เท่ากับ maxHP ใหม่ และแสดงข้อความผลทางหน้าจอ
     *          หากตัวละครตายแล้ว จะไม่เปลี่ยนแปลงค่าใดๆ และแสดงข้อความแจ้งเตือน
     */
    void levelUp();

    /** เลื่อน level ของตัวละครขึ้นตามจำนวนที่ต้องการ และฟื้นฟูเลือดเต็ม
     *  requires: isAlive == true , level > 0
     *  effect: เพิ่มค่า level ขึ้นตามจำนวน , เพิ่มค่า maxHP +10 * level , attackPower +15 * level , defense +5 * level
     *          ฟื้นฟูค่า hp ให้เท่ากับ maxHP ใหม่ และแสดงข้อความผลทางหน้าจอ
     *          หากตัวละครตายแล้วหรือใส่ level <= 0 จะไม่เปลี่ยนแปลงค่าใดๆ และแสดงข้อความแจ้งเตือน
     *  @param _level ที่ต้องการเพิ่ม
     */
    void levelUp(int _level);

    /** คืนค่า HP ของตัวละครนี้ ณ ปัจจุบัน
     *  @return HP ของตัวละคร ณ ปัจจุบัน
     */
    double getHP();

    /** โจมตีปกติใส่เป้าหมาย
     *  requires: canAttack()
     *  effect: ประมวลผลสถานะพิษของผู้โจมตีก่อน จากนั้นหากผู้โจมตียังมีชีวิตอยู่
     *          จะสร้างความเสียหายเท่ากับ attackPower ให้แก่ target (สามารถถูก Block ได้)
     *          และแสดงข้อความผลการต่อสู้ทางหน้าจอ
     *  @param target เป้าหมายที่ต้องการโจมตี
     */
    void attack(Characters target);

    /**
     * ใส่ Accessories ให้ตัวละครนี้
     * requires: isAlive == true , item != null , item.canEquip(this) == true , item.isEquipped() == false
     *           และช่องใส่ประเภทเดียวกับ item ของตัวละครต้องว่างอยู่
     * effects: ติดตั้ง item ลงในช่องใส่ที่ตรงประเภท เพิ่มค่าสถานะโบนัสของ item ให้แก่ตัวละคร
     *          กำหนดสถานะการสวมใส่ของ item เป็น true และแสดงข้อความผลทางหน้าจอ
     *          ถ้าไม่ผ่านเงื่อนไข จะใส่ไม่ได้และแสดงข้อความบอก
     * @param item อุปกรณ์ที่ต้องการใส่
     */
    void equip(Accessories item);

    /**
     * ถอด Accessories ที่ตัวละครนี้กำลังใส่อยู่ออก
     * requires: isAlive == true , item != null , item ต้องเป็นอุปกรณ์ที่ตัวละครนี้กำลังสวมใส่อยู่
     * effects: นำ item ออกจากช่องใส่ของตัวละคร ลดค่าสถานะโบนัสของ item ออกจากตัวละคร
     *          กำหนดสถานะการใส่ของ item เป็น false และแสดงข้อความแจ้งผลทางหน้าจอ
     * @param item อุปกรณ์ที่ต้องการถอด
     */
    void unequip(Accessories item);

    /**
     * เพิ่มหรือลดค่าสถานะพื้นฐานของตัวละครตามค่าโบนัสที่ระบุ
     * effects: เปลี่ยนค่า hp (ในช่วง [0, maxHP]) , attackPower , defense
     *          ถ้า atkBonus != 0 หรือ defBonus != 0 จะเปลี่ยนค่า maxHP ตาม hpBonus ด้วย
     * @param hpBonus  HP ที่ต้องการเพิ่มหรือลด
     * @param atkBonus attack ที่ต้องการเพิ่มหรือลด
     * @param defBonus defense ที่ต้องการเพิ่มหรือลด
     */
    void addStats(double hpBonus, double atkBonus, double defBonus);

    /** ตรวจสอบว่าตัวละครยังมีชีวิตอยู่มั้ย
     *  @return true เมื่อ HP > 0 และ false เมื่อ HP = 0
     */
    boolean isAlive();

    /**
     * แสดงข้อมูลสถานะปัจจุบันและอุปกรณ์ที่สวมใส่อยู่ของตัวละครออกทางหน้าจอ
     * effects: พิมพ์ชื่อ ทีม เลเวล HP พลังโจมตี พลังป้องกัน และชื่ออุปกรณ์ในแต่ละช่องออกทางหน้าจอ
     */
    void showStatus();
}
