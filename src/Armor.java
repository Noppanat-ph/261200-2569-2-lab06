public interface Armor extends Accessories {
    /** คำนวณค่าพลังป้องกันโบนัสของเกราะนี้
     *  @return ค่าพลังป้องกันตามความหายากของอุปกรณ์
     */
    double increaseDefense();

    /** คำนวณค่า hp bonus ของเกราะนี้
     *  @return ค่าเลือดที่เพิ่มขึ้นของเกราะนี้
     */
    double hpBonus();
}
