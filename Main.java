import pokemons.*;
import ru.ifmo.se.pokemon.*;

public class Main {
    public static void main(String[] args) {
        Battle b = new Battle();
        // Команда союзников
        b.addAlly(new Eevee("Иви", 1));
        b.addAlly(new Flareon("Огнехвост", 1));
        b.addAlly(new Raikou("Гром", 1));

        // Команда противников
        b.addFoe(new NidoranF("Шипастик", 1));
        b.addFoe(new Nidorina("Королевна", 1));
        b.addFoe(new Nidoqueen("Королева", 1));

        b.go();
    }
}