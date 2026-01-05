import java.util.Arrays;
import java.util.List;

public class WaterPokemon extends Pokemon {
	private final static String type =  "water";
	private final static List<String> attacks = Arrays.asList("Surf", "Hydropump", "Hydrocanon", "Raindance");

	public WaterPokemon(String name, int level, int hp, String food, String sound) {
		super(name, level, hp, food, sound, type);
	}

	void surf(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed Surf against " + enemy.getName());
		int damageBase = 20;
		int damageTotal;

		switch (enemy.getType().toLowerCase()) {
			case "fire":
				damageTotal = Math.round(damageBase * name.getMpSuperAgainst());
				System.out.println("It's super effective!!!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "electric":
				damageTotal = Math.round(damageBase * name.getMpGoodAgainst());
				System.out.println("It's effective!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "water":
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

	void hydroPump(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed Hydropump against " + enemy.getName());
		int damageBase = 30;
		int damageTotal;

		switch (enemy.getType().toLowerCase()) {
			case "fire":
				damageTotal = Math.round(damageBase * name.getMpSuperAgainst());
				System.out.println("It's super effective!!!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "electric":
				damageTotal = Math.round(damageBase * name.getMpGoodAgainst());
				System.out.println("It's effective!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "water":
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

	void hydroCanon(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed Hydrocanon against " + enemy.getName());
		int damageBase = 50;
		int damageTotal;

		switch (enemy.getType().toLowerCase()) {
			case "fire":
				damageTotal = Math.round(damageBase * name.getMpSuperAgainst());
				System.out.println("It's super effective!!!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "electric":
				damageTotal = Math.round(damageBase * name.getMpGoodAgainst());
				System.out.println("It's effective!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "water":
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

	void rainDance(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed Raindance against " + enemy.getName());
		int damageBase = 15;
		int damageTotal;

		switch (enemy.getType().toLowerCase()) {
			case "fire":
				damageTotal = Math.round(damageBase * name.getMpSuperAgainst());
				System.out.println("It's super effective!!!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

//			SPECIAL CASE, ELECTRIC UNAFFECTED
			case "electric":
				System.out.println(enemy.getName() + " is not impressed by " + name.getName() + "’s Raindance...");
				System.out.println("...nothing happened!");
				break;

			case "water":
				damageTotal = Math.round(damageBase * name.getMpBadAgainst());
				System.out.println("It's not very effective...");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

//			SPECIAL CASE, GRASS GAINS HP
			default:
				damageTotal = Math.round(damageBase * name.getMpNeutralAgainst());
				System.out.println("It works. But not in your favour...");
				System.out.println(enemy.getName() + " gained " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() + damageTotal);
				break;
		}
		System.out.println(enemy.getName() + " has " + enemy.getHp() + " HP left");
	}

	public List<String> getAttacks() {
		return attacks;
	}

}
