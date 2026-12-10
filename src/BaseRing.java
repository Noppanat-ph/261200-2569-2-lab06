public class BaseRing extends BaseAccessories implements Ring {
    private static final int baseMagic = 10;
    private static final int baseHeal = 15;

    /** สร้างอุปกรณ์ แหวน พร้อมกำหนดชื่อและความหายาก
     *  effects: สร้างอุปกรณ์กำหนดชื่อ ความหายาก และโบนัสพลังเวทย์และฟื้นฟูตามความหายาก
     *  @param name ชื่อของอุปกรณ์
     *  @param rarity ความหายากของอุปกรณ์ ได้แก่ "Common" , "Rare" , "Legendary"
     */
    public BaseRing(String name, String rarity) {
        super(name, rarity);
    }

    /** คำนวณค่าพลังเวทย์โบนัสของแหวนนี้
     *  @return ค่าพลังเวทย์ตามความหายากของอุปกรณ์
     */
    @Override
    public double increaseMagicPower() {
        return baseMagic * multiplier;
    }

    /** คำนวณค่าพลังฟื้นฟูโบนัสของแหวนนี้
     *  @return ค่าพลังฟื้นฟูตามความหายากของอุปกรณ์
     */
    @Override
    public double healBonus() {
        return baseHeal * multiplier;
    }

    /** ตรวจสอบว่าตัวละครนี้จะใส่อุปกรณ์นี้ได้มั้ย
     *  requires: character != null
     *  @param character ตัวละครที่ต้องการตรวจสอบ
     *  @return true ถ้า level มากกว่าเท่ากับ level requirement และตรงตามเงื่อนไข item เฉพาะอาชีพ
     */
    @Override
    public boolean canEquip(Characters character) {
        return super.canEquip(character) && (character instanceof Mage);
    }

    /** เพิ่มค่าสถานะต่างๆตามแต่ละอุปกรณ์
     *  requires: character != null
     *  effects: เพิ่มค่าสถานะโบนัสของอุปกรณ์แก่ตัวละคร
     *  @param character ตัวละครที่ต้องการใส่
     */
    @Override
    public void onEquip(Characters character) {
        character.addStats(0, increaseMagicPower(), 0);
    }

    /** ลดค่าสถานะต่างๆตามแต่ละอุปกรณ์
     *  requires: character != null
     *  effects: ลดค่าสถานะโบนัสของอุปกรณ์แก่ตัวละคร
     *  @param character ตัวละครที่ต้องการถอดอุปกรณ์
     */
    @Override
    public void onUnequip(Characters character) {
        character.addStats(0, -increaseMagicPower(), 0);
    }
}
