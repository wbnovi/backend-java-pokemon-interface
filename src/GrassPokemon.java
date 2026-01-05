import java.util.Arrays;
import java.util.List;

public class GrassPokemon extends Pokemon {
	private final static String type =  "grass";
	private final static List<String> attacks = Arrays.asList("Leafstorm", "Solarbeam", "Leechseed", "Leaveblade");

	public GrassPokemon(String name, int level, int hp, String food, String sound) {
		super(name, level, hp, food, sound, type);
	}

	public void leafStorm(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed Leafstorm against " + enemy.getName());
		int damageBase = 30;
		int damageTotal;

		switch (enemy.getType().toLowerCase()) {
			case "electric":
				damageTotal = Math.round(damageBase * name.getMpSuperAgainst());
				System.out.println("It's super effective!!!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "fire":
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

	public void solarBeam(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed Solarbeam against " + enemy.getName());
		int damageBase = 20;
		int damageTotal;

		switch (enemy.getType().toLowerCase()) {
			case "electric":
				damageTotal = Math.round(damageBase * name.getMpSuperAgainst());
				System.out.println("It's super effective!!!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "fire":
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

	public void leechSeed(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed Leechseed against " + enemy.getName());
		int damageBase = 15;
		int enemyHpBefore = enemy.getHp();
		int damageTotal;

		switch (enemy.getType().toLowerCase()) {
			case "electric":
				damageTotal = Math.round(damageBase * name.getMpSuperAgainst());
				System.out.println("It's super effective!!!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);

				if (enemy.getHp() < 1) {
					name.setHp(returnMin(name.getHp() + enemyHpBefore, name.getMaxHp()));
					System.out.println(name.getName() + " gained " + (damageTotal - enemyHpBefore) + " HP.");
				} else {
					name.setHp(name.getHp() + damageTotal);
					System.out.println(name.getName() + " gained " + damageTotal + " HP.");
				}
				break;

			case "fire":
				damageTotal = Math.round(damageBase * name.getMpGoodAgainst());
				System.out.println("It's effective!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);

				if (enemy.getHp() < 1) {
					name.setHp(returnMin(name.getHp() + enemyHpBefore, name.getMaxHp()));
					System.out.println(name.getName() + " gained " + (damageTotal - enemyHpBefore) + " HP.");
				} else {
					name.setHp(name.getHp() + damageTotal);
					System.out.println(name.getName() + " gained " + damageTotal + " HP.");
				}
				break;

			case "water":
				damageTotal = Math.round(damageBase * name.getMpBadAgainst());
				System.out.println("It's not very effective...");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);

				if (enemy.getHp() < 1) {
					name.setHp(returnMin(name.getHp() + enemyHpBefore, name.getMaxHp()));
					System.out.println(name.getName() + " gained " + (damageTotal - enemyHpBefore) + " HP.");
				} else {
					name.setHp(name.getHp() + damageTotal);
					System.out.println(name.getName() + " gained " + damageTotal + " HP.");
				}
				break;

			default:
				damageTotal = Math.round(damageBase * name.getMpNeutralAgainst());
				System.out.println("It works.");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);

				if (enemy.getHp() < 1) {
					name.setHp(returnMin(name.getHp() + enemyHpBefore, name.getMaxHp()));
					System.out.println(name.getName() + " gained " + (damageTotal - enemyHpBefore) + " HP.");
				} else {
					name.setHp(name.getHp() + damageTotal);
					System.out.println(name.getName() + " gained " + damageTotal + " HP.");
				}
				break;
		}
		System.out.println(name.getName() + " has " + name.getHp() + " HP left");
		System.out.println(enemy.getName() + " has " + enemy.getHp() + " HP left");
	}

	public void leaveBlade(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed Leaveblade against " + enemy.getName());
		int damageBase = 20;
		int damageTotal;

		switch (enemy.getType().toLowerCase()) {
			case "electric":
				damageTotal = Math.round(damageBase * name.getMpSuperAgainst());
				System.out.println("It's super effective!!!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "fire":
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

//	GETTERS + SETTERS
	public List<String> getAttacks() {
		return attacks;
	}

}
