public abstract class Pokemon {
	private final String name;
	private final int level;
	private int hp;
	private final String food;
	private final String sound;
	private final String type;
	private final float mpSuperAgainst = 1.5F;
	private final float mpGoodAgainst = 1.25F;
	private final float mpNeutralAgainst = 1F;
	private final float mpBadAgainst = 0.8F;
	private final int maxHp;

	public Pokemon(String name, int level, int hp, String food, String sound, String type) {
		this.name = name;
		this.level = level;
		this.hp = hp;
		this.food = food;
		this.sound = sound;
		this.type = type;
		this.maxHp = hp;
	}

	//	GETTERS + SETTERS
	public String getName() {
		return name;
	}

	public int getLevel() {
		return level;
	}

	public int getHp() {
		return hp;
	}

//	setHp method
//	set 0 if hp < 0, set maxHp if > maxHp
	public void setHp(int hp) {
		if (hp < 0) {
			this.hp = 0;
		} else if (hp > this.getMaxHp()) {
			this.hp = this.getMaxHp();
		} else {
			this.hp = hp;
		}
	}

	public String getFood() {
		return food;
	}

	public String getSound() {
		return sound;
	}

	public String getType() {
		return type;
	}

	public float getMpSuperAgainst() {
		return mpSuperAgainst;
	}

	public float getMpGoodAgainst() {
		return mpGoodAgainst;
	}

	public float getMpNeutralAgainst() {
		return mpNeutralAgainst;
	}

	public float getMpBadAgainst() {
		return mpBadAgainst;
	}

	public int getMaxHp() {
		return maxHp;
	}

	public int returnMin(int i, int j) {
		if (i == j) {
			return i;
		} else if (i > j) {
			return j;
		} else {
			return i;
		}
	}
}

