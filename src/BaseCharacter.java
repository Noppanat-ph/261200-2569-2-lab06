public abstract class BaseCharacter implements Characters {
    protected String name;
    protected String team;
    protected int level;
    protected double hp;
    protected double maxHP;
    protected double attackPower;
    protected double defense;
    protected boolean isBlocking;
    protected Ring equippedRing;
    protected Boots equippedBoots;
    protected Armor equippedArmor;
    protected double poisonDamage;

    /** สร้างตัวละครพร้อมกำหนดชื่อ ทีม เลเวล และค่าเริ่มต้น
     *  effects: สร้าง object ตัวละครที่มีพลังชีวิตเต็มขีดจำกัด ปรับค่าสถานะเริ่มต้นตามระดับเลเวล และยังไม่ใส่อุปกรณ์หรือติดสถานะใดๆ
     *  @param _name        ชื่อของตัวละคร
     *  @param _team        ชื่อทีมของตัวละคร
     *  @param _level       ระดับเลเวลเริ่มต้น (ถ้าน้อยกว่า 1 จะถูกปรับเป็น 1)
     *  @param _maxHP       พลังชีวิตสูงสุดตั้งต้นที่เลเวล 1
     *  @param _attackPower พลังโจมตีตั้งต้นที่เลเวล 1
     *  @param _defense     พลังป้องกันตั้งต้นที่เลเวล 1
     */
    public BaseCharacter(String _name, String _team, int _level, double _maxHP, double _attackPower, double _defense) {
        this.name = _name;
        this.team = _team;
        this.level = Math.max(1, _level);
        this.maxHP = _maxHP + (10 * (this.level - 1));
        this.hp = this.maxHP;
        this.attackPower = _attackPower + (15 * (this.level - 1));
        this.defense = _defense + (5 * (this.level - 1));
        this.isBlocking = false;
        this.equippedRing = null;
        this.equippedBoots = null;
        this.equippedArmor = null;
        this.poisonDamage = 0;
    }

    /** คืนค่า name ของตัวละครนี้
     *  @return ชื่อของตัวละคร
     */
    @Override
    public String getName() {
        return name;
    }

    /** คืนค่าชื่อ team ของตัวละครนี้
     *  @return ชื่อทีมที่ตัวละครอยู่
     */
    @Override
    public String getTeam() {
        return team;
    }

    /** คืนค่า level ของตัวละครนี้ ณ ปัจจุบัน
     *  @return level ของตัวละคร ณ ปัจจุบัน
     */
    @Override
    public int getLevel() {
        return level;
    }

    /** เลื่อน level ของตัวละครขึ้น 1 และฟื้นฟูเลือดเต็ม
     *  requires: isAlive == true
     *  effect: เพิ่มค่า level ขึ้น 1 , เพิ่มค่า maxHP +10 , attackPower +15 , defense +5
     *          ฟื้นฟูค่า hp ให้เท่ากับ maxHP ใหม่ และแสดงข้อความผลทางหน้าจอ
     *          หากตัวละครตายแล้ว จะไม่เปลี่ยนแปลงค่าใดๆ และแสดงข้อความแจ้งเตือน
     */
    @Override
    public void levelUp() {
        if (!isAlive()) {
            IO.println(name + " ตายแล้ว ไม่สามารถอัปเลเวลได้");
            return;
        }
        this.level++;
        this.maxHP += 10;
        this.hp = this.maxHP; // เลือดเด้งเต็มหลอดเมื่ออัปเลเวล
        this.attackPower += 15;
        this.defense += 5;
        IO.println(name + " เลื่อนเป็น Lv." + this.level + " (HP : " + hp + ", ATK : " + attackPower + ", DEF : " + defense + ")");
    }

    /** เลื่อน level ของตัวละครขึ้นตามจำนวนที่ต้องการ และฟื้นฟูเลือดเต็ม
     *  requires: isAlive == true , level > 0
     *  effect: เพิ่มค่า level ขึ้นตามจำนวน , เพิ่มค่า maxHP +10 * level , attackPower +15 * level , defense +5 * level
     *          ฟื้นฟูค่า hp ให้เท่ากับ maxHP ใหม่ และแสดงข้อความผลทางหน้าจอ
     *          หากตัวละครตายแล้วหรือใส่ level <= 0 จะไม่เปลี่ยนแปลงค่าใดๆ และแสดงข้อความแจ้งเตือน
     *  @param _level ที่ต้องการเพิ่ม
     */
    @Override
    public void levelUp(int _level) {
        if (!isAlive()) {
            IO.println(name + " ตายแล้ว ไม่สามารถอัปเลเวลได้");
            return;
        }
        if (_level <= 0) {
            IO.println("ต้องใส่เลขมากกว่า 0");
            return;
        }
        this.level += _level;
        this.maxHP += 10 * _level;
        this.hp = this.maxHP; // เลือดเด้งเต็มหลอดเมื่ออัปเลเวล
        this.attackPower += 15 * _level;
        this.defense += 5 * _level;
        IO.println(name + " เลื่อนเป็น Lv." + this.level + " (HP : " + hp + ", ATK : " + attackPower + ", DEF : " + defense + ")");
    }

    /** คืนค่า HP ของตัวละครนี้ ณ ปัจจุบัน
     *  @return HP ของตัวละคร ณ ปัจจุบัน
     */
    @Override
    public double getHP() {
        return hp;
    }

    /** ตรวจสอบว่าตัวละครยังมีชีวิตอยู่มั้ย
     *  @return true เมื่อ HP > 0 และ false เมื่อ HP = 0
     */
    @Override
    public boolean isAlive() {
        return this.hp > 0;
    }

    /** เพิ่มหรือลดค่าสถานะพื้นฐานของตัวละครตามค่าโบนัสที่ระบุ
     *  effects: เปลี่ยนค่า hp (ในช่วง [0, maxHP]) , attackPower , defense
     *           ถ้า atkBonus != 0 หรือ defBonus != 0 จะเปลี่ยนค่า maxHP ตาม hpBonus ด้วย
     *  @param hpBonus  HP ที่ต้องการเพิ่มหรือลด
     *  @param atkBonus attack ที่ต้องการเพิ่มหรือลด
     *  @param defBonus defense ที่ต้องการเพิ่มหรือลด
     */
    @Override
    public void addStats(double hpBonus, double atkBonus, double defBonus) {
        if (atkBonus != 0 || defBonus != 0) {
            this.maxHP = Math.max(1, this.maxHP + hpBonus);
            this.hp = Math.min(this.maxHP, this.hp);
        } else {
            this.hp = Math.min(this.maxHP, Math.max(0, this.hp + hpBonus));
        }
        this.attackPower = Math.max(0, this.attackPower + atkBonus);
        this.defense = Math.max(0, this.defense + defBonus);
    }

    /** ใส่ Accessories ให้ตัวละครนี้
     *  requires: isAlive == true , item != null , item.canEquip(this) == true , item.isEquipped() == false
     *            และช่องใส่ประเภทเดียวกับ item ของตัวละครต้องว่างอยู่
     *  effects: ติดตั้ง item ลงในช่องใส่ที่ตรงประเภท เพิ่มค่าสถานะโบนัสของ item ให้แก่ตัวละคร
     *           กำหนดสถานะการสวมใส่ของ item เป็น true และแสดงข้อความผลทางหน้าจอ
     *           ถ้าไม่ผ่านเงื่อนไข จะใส่ไม่ได้และแสดงข้อความบอก
     *  @param item ที่ต้องการใส่
     */
    @Override
    public void equip(Accessories item) {
        if (!isAlive()) {
            IO.println(name + " ตายแล้วใส่ของไม่ได้นะ");
            return;
        }
        if (!item.canEquip(this)) {
            IO.println(name + " ไม่ผ่านเงื่อนไขในการใส่ " + item.getName());
            return;
        }
        if (item.isEquipped()) {
            IO.println(item.getName() + " ถูกสวมใส่ไปแล้ว");
            return;
        }


        if (item instanceof Ring) {
            if (this.equippedRing != null) {
                IO.println(name + " ใส่ Ring " + equippedRing.getName() + " อยู่แล้ว");
                return;
            }
            this.equippedRing = (Ring) item;
        } else if (item instanceof Boots) {
            if (this.equippedBoots != null) {
                IO.println(name + " ใส่ Boots " + equippedBoots.getName() + " อยู่แล้ว");
                return;
            }
            this.equippedBoots = (Boots) item;
        } else if (item instanceof Armor) {
            if (this.equippedArmor != null) {
                IO.println(name + " ใส่ Armor " + equippedArmor.getName() + " อยู่แล้ว");
                return;
            }
            this.equippedArmor = (Armor) item;
        } else {
            IO.println("ERROR");
            return;
        }

        item.setEquipped(true);
        item.onEquip(this);
        IO.println(name + " ใส่ " + item.getName() + " ระดับความหายาก : " + item.rarity() + " สำเร็จ");
    }

    /** ถอด Accessories ที่ตัวละครนี้กำลังใส่อยู่ออก
     *  requires: isAlive == true , item != null , item ต้องเป็นอุปกรณ์ที่ตัวละครนี้กำลังสวมใส่อยู่
     *  effects: นำ item ออกจากช่องใส่ของตัวละคร ลดค่าสถานะโบนัสของ item ออกจากตัวละคร
     *           กำหนดสถานะการใส่ของ item เป็น false และแสดงข้อความแจ้งผลทางหน้าจอ
     *  @param item อุปกรณ์ที่ต้องการถอด
     */
    @Override
    public void unequip(Accessories item) {
        if (item == null) {
            IO.println("ERROR");
            return;
        }
        if (item == this.equippedRing) {
            this.equippedRing = null;
        } else if (item == this.equippedBoots) {
            this.equippedBoots = null;
        } else if (item == this.equippedArmor) {
            this.equippedArmor = null;
        } else {
            IO.println(name + " ไม่ได้ใส่ Item " + item.getName() + " อยู่");
            return;
        }

        item.setEquipped(false);
        item.onUnequip(this);
        IO.println(name + " ถอด " + item.getName() + " ออกสำเร็จ");
    }


    /** ตรวจสอบว่าโจมตีได้มั้ย
     *  effect: ถ้าไม่ผ่านเงื่อนไขใดจะแสดงข้อความแจ้งเตือน
     *  @param target เป้าหมายที่เลือกไว้
     *  @return true เมื่อ เป้าหมายและผู้โจมตียังมีชีวิตอยู่ , เป้าหมายไม่ใช่ผู้โจมตีเอง , และไม่อยู่ทีมเดียวกัน
     */
    protected boolean canAttack(Characters target) {
        if (!this.isAlive()) {
            IO.println(name + " ตายแล้วไม่สามารถกระทำใด ๆ ได้");
            return false;
        }
        if (!target.isAlive()) {
            IO.println(name + " ตายแล้วไม่สามารถโจมตีใส่ได้");
            return false;
        }
        if (target == this) {
            IO.println(name + " ไม่สามารถโจมตีตัวเองได้");
            return false;
        }
        if (this.team.equals(target.getTeam())) {
            IO.println("ไม่สามารถโจมตีใส่ทีมตัวเองได้");
            return false;
        }
        return true;
    }

    /** ได้รับ damage จากการโจมตีปกติ
     *  effect: ถ้าตัวละครกดป้องกันมาอยู่จะมีโอกาส 50% ที่จะลบความเสียหายทั้งหมดและยกเลิกการป้องกัน จากนั้นส่งไปยังใส่ความเสียหาย
     *  @param damage ค่าความเสียหายตั้งต้น
     */
    protected void takeDamage(double damage) {
        if (isBlocking) {
            isBlocking = false;
            if (Math.random() < 0.5) {
                damage = 0;
                IO.println(name + " ป้องกันสำเร็จ ไม่ได้รับความเสียหายใด ๆ");
            } else {
                IO.println(name + " ป้องกันไม่สำเร็จ");
            }
        }
        applyDamage(damage);
    }

    /** ได้รับดาเมจจาการโจมตีหนัก
     *  effect: ถ้าเป้าหมายป้องกันอยู่ จะยกเลิกการป้องกันและแสดงข้อความแจ้งเตือน แล้วส่งไปใส่ความเสียหาย
     *  @param damage ค่าความเสียหายตั้งต้น
     */
    protected void takeUnblockableDamage(double damage) {
        if (isBlocking) {
            isBlocking = false;
            IO.println(name + " โดนท่าโจมตีหนัก ทะลุการป้องกัน");
        }
        applyDamage(damage);
    }

    /** ใส่ค่าความเสียหาย
     *  effect: หักลบความเสียหายกับค่า defense และลบเลือดลง แล้วแสดงข้อความแจ้งเตือน และหากลบกันแล้ว hp เหลือ 0 ก็ให้เป้าหมายตาย
     *  @param damage ค่าความเสียหาย
     */
    private void applyDamage(double damage) {
        double finalDmg = Math.max(0, damage - this.defense);
        this.hp = Math.max(0, this.hp - finalDmg);
        IO.println(name + " ได้รับความเสียหาย " + finalDmg + " (HP : " + hp + " / " + maxHP + ")");
        if (!isAlive()) {
            IO.println(name + " ตาย!!");
        }
    }


    /** ใส่สถานะติดพิษ
     *  effect: ใส่ดาเมจพิษเข้าไปแล้วแสดงผลแจ้งเตือน
     *  @param dmg ดาเมจของพิษที่จะได้รับ
     */
    protected void applyPoison(double dmg) {
        this.poisonDamage = dmg;
        IO.println(name + " ติดสถานะพิษ (จะเสียเลือด " + dmg + " ในเทิร์นถัดไป)");
    }


    /** เทิร์นต่อไป
     *  effect: ถ้าเป้าหมายติดสถานะพิษอยู่ให้ ลดเลือดจากดาเมจพิษลง แล้วล้างสถานะพิษออก และถ้าลดแล้ว hp เป็น 0 ก็ให้ตายเลย
     */
    protected void nextTurn() {
        if (this.poisonDamage > 0 && this.isAlive()) {
            this.hp = Math.max(0, this.hp - this.poisonDamage);
            IO.println(name + " เสียเลือดจากพิษ " + this.poisonDamage + " (HP : " + hp + "/" + maxHP + ")");
            this.poisonDamage = 0;

            if (!isAlive()) {
                IO.println(name + " ติดพิษตาย");
            }
        }
    }

    /** ส่งค่าความเสียหายไปในแต่ละประเภทการโจมตี
     *  requires: target ต้องไม่ใช่ null และเป็นตัวละครตามระบบ
     *  effect: ทำให้ target ได้รับความเสียหายในแต่ละประเภท แล้วค่อยไปลด hp
     *  @param target เป้าหมายที่ต้องการ
     *  @param damage ค่าความเสียหาย
     *  @param unblockable เป็นการโจมตีแบบป้องกันไม่ได้ไหม
     */
    protected void damageTo(Characters target, double damage, boolean unblockable) {
        if (target instanceof BaseCharacter) {
            BaseCharacter enemy = (BaseCharacter) target;
            if (unblockable) enemy.takeUnblockableDamage(damage);
            else enemy.takeDamage(damage);
        }
    }

    /** แสดงข้อมูลสถานะปัจจุบันและอุปกรณ์ที่สวมใส่อยู่ของตัวละครออกทางหน้าจอ
     *  effects: พิมพ์ชื่อ ทีม เลเวล HP พลังโจมตี พลังป้องกัน และชื่ออุปกรณ์ในแต่ละช่องออกทางหน้าจอ
     */
    @Override
    public void showStatus() {
        IO.println("Name : " + name + " | Team : " + team + " | Level : " + level);
        IO.println("HP : " + hp + " / " + maxHP + " | Atk : " + attackPower + " | Def : " + defense);
        IO.print("Ring : " + (equippedRing != null ? equippedRing.getName() : "None"));
        IO.print(" | Boots : " + (equippedBoots != null ? equippedBoots.getName() : "None"));
        IO.println(" | Armor : " + (equippedArmor != null ? equippedArmor.getName() : "None"));
        IO.println("------------------------------------------------------------");
        IO.println("");
    }
}
