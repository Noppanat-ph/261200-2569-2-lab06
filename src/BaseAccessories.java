public abstract class BaseAccessories implements Accessories {
    protected String name;
    protected String rarity;
    protected int levelReq;
    protected int multiplier;
    protected boolean equipped = false;

    /** สร้างอุปกรณ์พร้อมกำหนดชื่อ ทีม เลเวล และค่าเริ่มต้น
     *  effects: สร้าง object อุปกรณ์ที่ยังไม่ถูกใส่ พร้อมกำหนดเลเวลขั้นต่ำและตัวคูณสำหรับความหายากแต่ละระดับ
     *  @param _name ชื่อของอุปกรณ์
     *  @param _rarity ความหายากของอุปกรณ์ ได้แก่ "Common" , "Rare" , "Legendary"
     */
    public BaseAccessories(String _name, String _rarity) {
        this.name = _name;
        this.rarity = _rarity;

        if (rarity.equalsIgnoreCase("Legendary")) {
            this.levelReq = 80;
            this.multiplier = 3;
        } else if (rarity.equalsIgnoreCase("Rare")) {
            this.levelReq = 30;
            this.multiplier = 2;
        } else {
            this.rarity = "Common";
            this.levelReq = 1;
            this.multiplier = 1;
        }
    }

    /** คืนค่า name ของ item นี้
     *  @return ชื่อของ item
     */
    @Override
    public String getName() {
        return name;
    }

    /** คืนค่าความหายาก ของ item นี้
     *  @return ความหายากของ item ได้แก่ "Common" , "Rare" , "Legendary"
     */
    @Override
    public String rarity() {
        return rarity;
    }

    /** คืนค่าระดับเลเวลขั้นต่ำที่ตัวละครต้องมีเพื่ใส่อุปกรณ์นี้
     * @return เลเวลขั้นต่ำที่ต้องการ 1 สำหรับ Common , 30 สำหรับ Rare , 80 สำหรับ Legendary
     */
    @Override
    public int levelRequirement() {
        return levelReq;
    }

    /** ตรวจสอบว่าอุปกรณ์นี้ถูกใส่อยู่หรือไม่
     * @return true ถ้าถูกใส่อยู่
     */
    @Override
    public boolean isEquipped() {
        return equipped;
    }

    /** กำหนดสถานะการใส่ของอุปกรณ์
     *  effects: เปลี่ยนสถานะของอุปกรณ์ให้เป็นตามค่า status true false
     *  @param status true false ว่าใส่หรือยัง
     */
    @Override
    public void setEquipped(boolean status) {
        this.equipped = status;
    }

    /** ตรวจสอบว่าตัวละครนี้จะใส่อุปกรณ์นี้ได้มั้ย
     *  requires: character != null
     *  @param character ตัวละครที่ต้องการตรวจสอบ
     *  @return true ถ้า level มากกว่าเท่ากับ level requirement และตรงตามเงื่อนไข item เฉพาะอาชีพ
     */
    @Override
    public boolean canEquip(Characters character) {
        return character.getLevel() >= this.levelReq;
    }
}
