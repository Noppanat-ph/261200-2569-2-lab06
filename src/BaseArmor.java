public class BaseArmor extends BaseAccessories implements Armor {
    private static final int baseDef = 10;
    private static final int baseHpBonus = 13;

    /** สร้างอุปกรณ์ ชุดเกราะ พร้อมกำหนดชื่อและความหายาก
     *  effects: สร้างอุปกรณ์กำหนดชื่อ ความหายาก และโบนัสค่าพลังป้องกันและโบนัสเลือดตามความหายาก
     *  @param name ชื่อของอุปกรณ์
     *  @param rarity ความหายากของอุปกรณ์ ได้แก่ "Common" , "Rare" , "Legendary"
     */
    public BaseArmor(String name, String rarity) {
        super(name, rarity);
    }

    /** คำนวณค่าพลังป้องกันโบนัสของเกราะนี้
     *  @return ค่าพลังป้องกันตามความหายากของอุปกรณ์
     */
    @Override
    public double increaseDefense() {
        return baseDef * multiplier;
    }

    /** คำนวณค่า hp bonus ของเกราะนี้
     *  @return ค่าเลือดที่เพิ่มขึ้นของเกราะนี้
     */
    @Override
    public double hpBonus() {
        return baseHpBonus * multiplier;
    }

    /** เพิ่มค่าสถานะต่างๆตามแต่ละอุปกรณ์
     *  requires: character != null
     *  effects: เพิ่มค่าสถานะโบนัสของอุปกรณ์แก่ตัวละคร
     *  @param character ตัวละครที่ต้องการใส่
     */
    @Override
    public void onEquip(Characters character) {
        character.addStats(hpBonus(), 0, increaseDefense());
    }

    /** ลดค่าสถานะต่างๆตามแต่ละอุปกรณ์
     *  requires: character != null
     *  effects: ลดค่าสถานะโบนัสของอุปกรณ์แก่ตัวละคร
     *  @param character ตัวละครที่ต้องการถอดอุปกรณ์
     */
    @Override
    public void onUnequip(Characters character) {
        character.addStats(-hpBonus(), 0, -increaseDefense());
    }
}
