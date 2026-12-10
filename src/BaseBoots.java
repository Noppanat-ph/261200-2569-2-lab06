public class BaseBoots extends BaseAccessories implements Boots {
    private static final int baseDmg = 12;
    private static final int baseDef = 5;

    /** สร้างอุปกรณ์ รองเท้า พร้อมกำหนดชื่อและความหายาก
     *  effects: สร้างอุปกรณ์กำหนดชื่อ ความหายาก และโบนัสพลังโจมตีและค่าพลังป้องกันตามความหายาก
     *  @param name ชื่อของอุปกรณ์
     *  @param rarity ความหายากของอุปกรณ์ ได้แก่ "Common" , "Rare" , "Legendary"
     */
    public BaseBoots(String name, String rarity) {
        super(name, rarity);
    }

    /** คำนวณค่าพลังการโจมตีโบนัสของรองเท้านี้
     *  @return ค่าพลังการโจมตีตามความหายากของอุปกรณ์
     */
    @Override
    public double increaseDamage() {
        return baseDmg * multiplier;
    }

    /** คำนวณค่าพลังป้องกันโบนัสของรองเท้านี้
     *  @return ค่าพลังป้องกันตามความหายากของอุปกรณ์
     */
    @Override
    public double increaseDefense() {
        return baseDef * multiplier;
    }

    /** เพิ่มค่าสถานะต่างๆตามแต่ละอุปกรณ์
     *  requires: character != null
     *  effects: เพิ่มค่าสถานะโบนัสของอุปกรณ์แก่ตัวละคร
     *  @param character ตัวละครที่ต้องการใส่
     */
    @Override
    public void onEquip(Characters character) {
        character.addStats(0, increaseDamage(), increaseDefense());
    }

    /** ลดค่าสถานะต่างๆตามแต่ละอุปกรณ์
     *  requires: character != null
     *  effects: ลดค่าสถานะโบนัสของอุปกรณ์แก่ตัวละคร
     *  @param character ตัวละครที่ต้องการถอดอุปกรณ์
     */
    @Override
    public void onUnequip(Characters character) {
        character.addStats(0, -increaseDamage(), -increaseDefense());
    }
}
