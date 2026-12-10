public interface Fighter extends Characters {
    /** โจมตีหนักสร้างความเสียหายรุนแรง และทะลุป้องกัน
     *  requires: ผู้โจมตีและเป้าหมายต้อง ผ่าน canAttack
     *  effects: ดูสถานะพิษก่อนเริ่ม จากนั้นสร้างความเสียหาย 1.5 เท่าของโจมตีปกติ ให้เป้าหมาย และทะลุการป้องกัน แล้วแสดงข้อความแจ้งเตือน
     *  @param target เป้าหมายที่ต้องการ
     */
    void heavyAttack(Characters target);

    /** ป้องกันการโจมตี
     *  requires: ผู้ใช้ต้องยังไม่ตาย
     *  effects: ดูสถานะพืษ แล้วเปลี่ยนสถานะป้องกันเป็น true
     */
    void block();
}
