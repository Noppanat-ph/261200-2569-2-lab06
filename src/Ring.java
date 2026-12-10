public interface Ring extends Accessories {
    /** คำนวณค่าพลังเวทย์โบนัสของแหวนนี้
     *  @return ค่าพลังเวทย์ตามความหายากของอุปกรณ์
     */
    double increaseMagicPower();

    /** คำนวณค่าพลังฟื้นฟูโบนัสของแหวนนี้
     *  @return ค่าพลังฟื้นฟูตามความหายากของอุปกรณ์
     */
    double healBonus();
}
