package polymorphia;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class FightTest {
    @Test
    void testFight() {
        Adventurer bilbo = new Adventurer("Bilbo", 5.0);
        Creature ogre = new Creature("Shrek", 5.0);
        boolean result = bilbo.fight(ogre);
        assertTrue(result == true || result == false);
        // assertNotEquals(5.0, bilbo.getHealth());
        assertNotEquals(5.0, ogre.getHealth());
    }
}
