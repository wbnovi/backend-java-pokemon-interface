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
	}

	public void solarBeam(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed Solarbeam against " + enemy.getName());
	}

	public void leechSeed(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed Leechseed against " + enemy.getName());
	}

	public void leaveBlade(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed Leaveblade against " + enemy.getName());
	}

//	GETTERS + SETTERS
	public List<String> getAttacks() {
		return attacks;
	}

}
