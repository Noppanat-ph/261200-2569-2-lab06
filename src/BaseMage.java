public class BaseMage extends BaseCharacter implements Mage {
    private static final int baseHP = 100;
    private static final int baseAtk = 20;
    private static final int baseDef = 10;

    public BaseMage(String _name, String _team, int _level) {
        super(_name, _team, _level, baseHP, baseAtk, baseDef);
    }

    /** โจมตีปกติใส่เป้าหมาย
     *  requires: canAttack()
     *  effect: ประมวลผลสถานะพิษของผู้โจมตีก่อน จากนั้นหากผู้โจมตียังมีชีวิตอยู่
     *          จะสร้างความเสียหายเท่ากับ attackPower ให้แก่ target (สามารถถูก Block ได้)
     *          และแสดงข้อความผลการต่อสู้ทางหน้าจอ
     *  @param target ที่ต้องการโจมตี
     */
    @Override
    public void attack(Characters target) {
        nextTurn();
        if (!canAttack(target)) return;
        IO.println(name + " โจมตีปกติใส่ " + target.getName());
        damageTo(target, this.attackPower, false);
    }

    @Override
    public void spell(Characters target) {
        nextTurn();
        if (!canAttack(target)) return;

        double hpBefore = target.getHP();
        IO.println(name + " ร่ายเวทพิษ ใส่ " + target.getName());

        damageTo(target, this.attackPower + 5, false);
        if (target.isAlive() && target.getHP() < hpBefore && target instanceof BaseCharacter) {
            double poisonDmg = 10 + (2 * this.level);
            if (this.equippedRing != null) {
                poisonDmg += this.equippedRing.increaseMagicPower();
            }
            ((BaseCharacter) target).applyPoison(poisonDmg);
        }
    }

    @Override
    public void heal(Characters target) {
        nextTurn();
        if (!this.isAlive() || !target.isAlive()) {
            IO.println("ไม่สามารถ Heal เป้าหมายที่ตายแล้วได้");
            return;
        }
        double healAmount = 25 + (5 * this.level);
        if (this.equippedRing != null) {
            healAmount += this.equippedRing.healBonus();
        }
        target.addStats(healAmount, 0, 0);
        IO.println(name + " Heal " + target.getName() + " +" + healAmount + " HP (HP: " + target.getHP() + ")");
    }

    @Override
    public void decreaseDefense(Characters target) {
        nextTurn();
        if (!canAttack(target)) return;

        double decreaseDef = 5 + (2 * this.level);
        if (this.equippedRing != null) {
            decreaseDef += this.equippedRing.increaseMagicPower() / 2;
        }
        IO.println(name + " ลดพลังป้องกันของ " + target.getName() + " ลง " + decreaseDef);
        target.addStats(0, 0, -decreaseDef);
    }
}
