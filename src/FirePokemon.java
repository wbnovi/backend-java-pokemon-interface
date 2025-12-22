import java.util.Arrays;
import java.util.List;

public class FirePokemon extends Pokemon {
	private final static String type =  "fire";
	private final static List<String> attacks = Arrays.asList("Firelash", "Flamethrower", "Pyroball", "Inferno");

	public FirePokemon(String name, int level, int hp, String food, String sound) {
		super(name, level, hp, food, sound, type);
	}

	void fireLash(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " attacks with Firelash against " + enemy.getName());
//		String type = enemy.getType();

		switch (enemy.getType()) {
			case "grass":
				int dmgGrass = Math.round(20 * name.getMpSuperAgainst());
				System.out.println("It's super effective!!!");
				System.out.println(enemy.getName() + " lost " + dmgGrass + " HP!");
				enemy.setHp(enemy.getHp() - dmgGrass);
				break;

			case "water":
				int dmgWater = Math.round(20 * name.getMpGoodAgainst());
				System.out.println("It's effective!");
				System.out.println(enemy.getName() + " lost " + dmgWater + " HP!");
				enemy.setHp(enemy.getHp() - dmgWater);
				break;

			case "electric":
				int dmgElectric = Math.round(20 * name.getMpBadAgainst());
				System.out.println("It's not very effective...");
				System.out.println(enemy.getName() + " lost " + dmgElectric + " HP!");
				enemy.setHp(enemy.getHp() - dmgElectric);
				break;

			default:
				int damage = Math.round(20 * name.getMpNeutralAgainst());
				System.out.println("It works.");
				System.out.println(enemy.getName() + " lost " + damage + " HP!");
				enemy.setHp(enemy.getHp() - damage);
				break;
		}
		System.out.println(enemy.getName() + " has " + enemy.getHp() + " HP left");
	}
	void flameThrower(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " attacks with Flamethrower against " + enemy.getName());
	}
	void pyroBall(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " attacks with Pyroball against " + enemy.getName());
	}
	void inferno(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " attacks with Inferno against " + enemy.getName());
	}

	//	GETTERS + SETTERS
	public List<String> getAttacks() {
		return attacks;
	}

}
