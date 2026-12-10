public interface Accessories {
    /** คืนค่า name ของ item นี้
     *  @return ชื่อของ item
     */
    String getName();

    /** คืนค่าความหายาก ของ item นี้
     *  @return ความหายากของ item ได้แก่ "Common" , "Rare" , "Legendary"
     */
    String rarity();

    /** คืนค่าระดับเลเวลขั้นต่ำที่ตัวละครต้องมีเพื่ใส่อุปกรณ์นี้
     * @return เลเวลขั้นต่ำที่ต้องการ 1 สำหรับ Common , 30 สำหรับ Rare , 80 สำหรับ Legendary
     */
    int levelRequirement();

    /** ตรวจสอบว่าอุปกรณ์นี้ถูกใส่อยู่หรือไม่
     * @return true ถ้าถูกใส่อยู่
     */
    boolean isEquipped();

    /** กำหนดสถานะการใส่ของอุปกรณ์
     *  effects: เปลี่ยนสถานะของอุปกรณ์ให้เป็นตามค่า status true false
     *  @param status true false ว่าใส่หรือยัง
     */
    void setEquipped(boolean status);

    /** ตรวจสอบว่าตัวละครนี้จะใส่อุปกรณ์นี้ได้มั้ย
     *  requires: character != null
     *  @param character ตัวละครที่ต้องการตรวจสอบ
     *  @return true ถ้า level มากกว่าเท่ากับ level requirement และตรงตามเงื่อนไข item เฉพาะอาชีพ
     */
    boolean canEquip(Characters character);

    /** เพิ่มค่าสถานะต่างๆตามแต่ละอุปกรณ์
     *  requires: character != null
     *  effects: เพิ่มค่าสถานะโบนัสของอุปกรณ์แก่ตัวละคร
     *  @param character ตัวละครที่ต้องการใส่
     */
    void onEquip(Characters character);

    /** ลดค่าสถานะต่างๆตามแต่ละอุปกรณ์
     *  requires: character != null
     *  effects: ลดค่าสถานะโบนัสของอุปกรณ์แก่ตัวละคร
     *  @param character ตัวละครที่ต้องการถอดอุปกรณ์
     */
    void onUnequip(Characters character);
}
