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
	}

	void hydroPump(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed Hydropump against " + enemy.getName());
	}

	void hydroCanon(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed Hydrocanon against " + enemy.getName());
	}

	void rainDance(Pokemon name, Pokemon enemy) {
		System.out.println(name.getName() + " performed Raindance against " + enemy.getName());
	}

	public List<String> getAttacks() {
		return attacks;
	}

}
