package il.ac.tau.cs.software1.starfleet.model;

import java.util.Comparator;
import java.util.Objects;
import java.util.Set;

public class mySpaceship implements Spaceship {
    protected static final int DEFAULT_POWER = 10;

    protected String name;
    protected int commissionYear;
    protected float maximalSpeed;
    protected Set<? extends CrewMember> crewMembers;
    protected static int BASE_MAINTENANCE_COST = 0;

    public mySpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends  CrewMember> crew)
    {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crew;
    }


    // The name of the ship. It is unique: no two ships have the same name
	public String getName()
    {
        return this.name;
    }

	// The year in which the ship was commissioned, in Earth years (for example, 2371)
	public int getCommissionYear()
    {
        return this.commissionYear;
    }

	// The maximal speed of the ship, between 0 and 10
	public float getMaximalSpeed()
    {
        return this.maximalSpeed;
    }

	// The fire power of the ship: every ship has a built-in fire power of 10,
	// and a battleship also has the fire power of the weapons that are installed on it
	public int getFirePower()
    {
        return this.DEFAULT_POWER;
    }

	// The crew members of the ship
	public Set<? extends CrewMember> getCrewMembers()
    {
        return this.crewMembers;
    }

	// The total cost of maintaining the ship for a year.
	// It is computed in a different way for every kind of ship.
	public int getAnnualMaintenanceCost()
    {
        return this.BASE_MAINTENANCE_COST;
    }



    protected int crewSize()
    {
        return this.crewMembers.size();
    }


    public Officer getHighestRankingOfficer()
    {
        Officer maxOfficer = null;
        for (CrewMember member: this.crewMembers)
        {
            if (member instanceof Officer)
            {
                Officer officer = (Officer)member;
                if (maxOfficer == null || maxOfficer.getRank().compareTo(officer.getRank()) < 0)
                {
                    maxOfficer = officer;
                }
            }
        }

        
        return maxOfficer;
    }

    @Override
    public boolean equals(Object other)
    {
        if (other == this)
        {
            return true;
        }

        if (!(other instanceof mySpaceship))
        {
            return false;
        }

        mySpaceship otherSpaceship = (mySpaceship)other;
        return this.name == otherSpaceship.getName();
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(this.name);
    }


public class ShipComparator implements Comparator<mySpaceship>{

		public int compare(mySpaceship ship1, mySpaceship ship2)
		{
			int firePower1 = ship1.getFirePower();
			int firePower2 = ship2.getFirePower();

			if (firePower1 < firePower2)
			{
				return 1;
			}
			if (firePower1 > firePower2)
			{
				return -1;
			}

			if (ship1.getCommissionYear() < ship2.getCommissionYear())
			{
				return 1;
			}
			if (ship1.getCommissionYear() > ship2.getCommissionYear())
			{
				return -1;
			}


			return (ship1.getName().compareToIgnoreCase(ship2.getName()));


		}

	}


    @Override
    public String toString()
    {
        String finalString = "";
        finalString += this.getClass().getSimpleName() + "\n";
        finalString += "\tName="+this.name+"\n";            finalString += "\tCommissionYear="+this.commissionYear+"\n";
        finalString += "\tMaximalSpeed="+this.maximalSpeed+"\n";
        finalString += "\tFirePower="+this.getFirePower()+"\n";
        finalString += "\tCrewMembers="+this.crewSize()+"\n";
        finalString += "\tAnnualMaintenanceCost="+this.getAnnualMaintenanceCost();
        
        return finalString;
    }

}
