package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A colonial viper: a fast battleship whose crew members are all human.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class ColonialViper extends myBattleship {

	protected static final int BASE_MAINTENANCE_COST = 4000;
	protected static final int ENGINE_COST_MULTIPLIER = 500;
	protected static final int CREW_MEMBER_COST = 500;
	public ColonialViper(String name, int commissionYear, float maximalSpeed, Set<CrewWoman> crewMembers,
			List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
	}






	@Override
	public int getAnnualMaintenanceCost() {
		return (int)Math.floor(this.BASE_MAINTENANCE_COST + this.weaponsCost() +this.CREW_MEMBER_COST*this.crewSize() + this.ENGINE_COST_MULTIPLIER*maximalSpeed);
	}

}
