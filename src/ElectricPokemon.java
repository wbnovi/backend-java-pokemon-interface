import java.util.Arrays;
import java.util.List;

public class ElectricPokemon extends Pokemon {
	private final static String type =  "electric";
	private final static List<String> attacks = Arrays.asList("Thunderpunch", "Electroball", "Thunder", "Volttackle");

	public ElectricPokemon(String name, int level, int hp, String food, String sound) {
		super(name, level, hp, food, sound, type);
	}

	void thunderPunch(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed X against " + enemy.getName());
	}

	void electroBall(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed X against " + enemy.getName());
	}

	void thunder(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed X against " + enemy.getName());
	}

	void voltTackle(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed X against " + enemy.getName());
	}

	//	GETTERS + SETTERS
	public List<String> getAttacks() {
		return attacks;
	}

}
