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
		int damageBase = 15;
		int damageTotal;

		switch (enemy.getType().toLowerCase()) {
			case "grass":
				damageTotal = Math.round(damageBase * name.getMpSuperAgainst());
				System.out.println("It's super effective!!!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "water":
				damageTotal = Math.round(damageBase * name.getMpGoodAgainst());
				System.out.println("It's effective!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "electric":
				damageTotal = Math.round(damageBase * name.getMpBadAgainst());
				System.out.println("It's not very effective...");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			default:
				damageTotal = Math.round(damageBase * name.getMpNeutralAgainst());
				System.out.println("It works.");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;
		}
		System.out.println(enemy.getName() + " has " + enemy.getHp() + " HP left");
	}
	void flameThrower(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " attacks with Flamethrower against " + enemy.getName());
		int damageBase = 30;
		int damageTotal;

		switch (enemy.getType().toLowerCase()) {
			case "grass":
				damageTotal = Math.round(damageBase * name.getMpSuperAgainst());
				System.out.println("It's super effective!!!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "water":
				damageTotal = Math.round(damageBase * name.getMpGoodAgainst());
				System.out.println("It's effective!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "electric":
				damageTotal = Math.round(damageBase * name.getMpBadAgainst());
				System.out.println("It's not very effective...");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			default:
				damageTotal = Math.round(damageBase * name.getMpNeutralAgainst());
				System.out.println("It works.");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;
		}
		System.out.println(enemy.getName() + " has " + enemy.getHp() + " HP left");
	}
	void pyroBall(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " attacks with Pyroball against " + enemy.getName());
		int damageBase = 20;
		int damageTotal;

		switch (enemy.getType().toLowerCase()) {
			case "grass":
				damageTotal = Math.round(damageBase * name.getMpSuperAgainst());
				System.out.println("It's super effective!!!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "water":
				damageTotal = Math.round(damageBase * name.getMpGoodAgainst());
				System.out.println("It's effective!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "electric":
				damageTotal = Math.round(damageBase * name.getMpBadAgainst());
				System.out.println("It's not very effective...");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			default:
				damageTotal = Math.round(damageBase * name.getMpNeutralAgainst());
				System.out.println("It works.");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;
		}
		System.out.println(enemy.getName() + " has " + enemy.getHp() + " HP left");
	}
	void inferno(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " attacks with Inferno against " + enemy.getName());
		int damageBase = 50;
		int damageTotal;

		switch (enemy.getType().toLowerCase()) {
			case "grass":
				damageTotal = Math.round(damageBase * name.getMpSuperAgainst());
				System.out.println("It's super effective!!!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "water":
				damageTotal = Math.round(damageBase * name.getMpGoodAgainst());
				System.out.println("It's effective!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "electric":
				damageTotal = Math.round(damageBase * name.getMpBadAgainst());
				System.out.println("It's not very effective...");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			default:
				damageTotal = Math.round(damageBase * name.getMpNeutralAgainst());
				System.out.println("It works.");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;
		}
		System.out.println(enemy.getName() + " has " + enemy.getHp() + " HP left");
	}

	//	GETTERS + SETTERS
	public List<String> getAttacks() {
		return attacks;
	}

}
