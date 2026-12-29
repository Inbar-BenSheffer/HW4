package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;
import java.util.List;

public class myBattleship extends mySpaceship {
    
    protected  List<Weapon> weapons;

    public myBattleship(String name, int commissionYear, float maximalSpeed, Set<? extends  CrewMember> crew, List<Weapon> weapons)
    {
        super(name, commissionYear, maximalSpeed, crew);
        this.weapons = weapons;
    }

    public List<Weapon> getWeapon()
    {
        return this.weapons;
    }

    protected  int weaponsCost()
    {
        int weaponsCost = 0;
        for (Weapon weapon: weapons)
            {
            weaponsCost += weapon.getAnnualMaintenanceCost();
            }
        return weaponsCost;
    }

    protected  int weaponsPower()
    {
        int weaponsPower = 0;
        for (Weapon weapon: weapons)
            {
            weaponsPower += weapon.getFirePower();
            }
            return weaponsPower;
    }

    public int getFirePower()
    {
        return this.DEFAULT_POWER + this.weaponsPower();
    }
    
    @Override
    public String toString()
    {
        String finalString = super.toString() + "\n";
        finalString += "\tWeaponArray=" +this.getWeapon().toString();


        return finalString;
    }
}
