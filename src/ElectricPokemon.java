import java.util.Arrays;
import java.util.List;

public class ElectricPokemon extends Pokemon {
	private final static String type =  "electric";
	private final static List<String> attacks = Arrays.asList("Thunderpunch", "Electroball", "Thunder", "Volttackle");

	public ElectricPokemon(String name, int level, int hp, String food, String sound) {
		super(name, level, hp, food, sound, type);
	}

	void thunderPunch(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed Thunderpunch against " + enemy.getName());
		int damageBase = 30;
		int damageTotal;

		switch (enemy.getType().toLowerCase()) {
			case "water":
				damageTotal = Math.round(damageBase * name.getMpSuperAgainst());
				System.out.println("It's super effective!!!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "grass":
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

	void electroBall(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed Electroball against " + enemy.getName());
		int damageBase = 15;
		int damageTotal;

		switch (enemy.getType().toLowerCase()) {
			case "water":
				damageTotal = Math.round(damageBase * name.getMpSuperAgainst());
				System.out.println("It's super effective!!!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "grass":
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

	void thunder(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed Thunder against " + enemy.getName());
		int damageBase = 50;
		int damageTotal;

		switch (enemy.getType().toLowerCase()) {
			case "water":
				damageTotal = Math.round(damageBase * name.getMpSuperAgainst());
				System.out.println("It's super effective!!!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "grass":
				damageTotal = Math.round(damageBase * name.getMpGoodAgainst());
				System.out.println("It's effective!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "electric":
				damageTotal = Math.round(damageBase * name.getMpBadAgainst());
				System.out.println("It's not very effective...");
				System.out.println(enemy.getName() + " gained " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() + damageTotal);
				break;

			default:
				damageTotal = Math.round(damageBase * name.getMpNeutralAgainst());
				System.out.println("It works.");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;
		}
		System.out.println(enemy.getName() + " has " + enemy.getHp() + " HP left");
		name.setHp(name.getHp() + damageTotal);
		System.out.println(enemy.getName() + " gained " + damageTotal + " HP!");
		System.out.println(name.getName() + " has " + name.getHp() + " HP left");
	}

	void voltTackle(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed Volttackle against " + enemy.getName());
		int damageTotal;
		int damageBase = 10;

		switch (enemy.getType().toLowerCase()) {
			case "water":
				damageTotal = Math.round(damageBase * name.getMpSuperAgainst());
				System.out.println("It's super effective!!!");
				System.out.println(enemy.getName() + " lost " + damageTotal + " HP!");
				enemy.setHp(enemy.getHp() - damageTotal);
				break;

			case "grass":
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
