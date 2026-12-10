public interface Boots extends Accessories {
    /** คำนวณค่าพลังการโจมตีโบนัสของรองเท้านี้
     *  @return ค่าพลังการโจมตีตามความหายากของอุปกรณ์
     */
    double increaseDamage();

    /** คำนวณค่าพลังป้องกันโบนัสของรองเท้านี้
     *  @return ค่าพลังป้องกันตามความหายากของอุปกรณ์
     */
    double increaseDefense();
}
