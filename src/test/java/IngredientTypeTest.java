 import org.junit.Test;
 import org.junit.runner.RunWith;
 import org.junit.runners.Parameterized;
 import praktikum.IngredientType;
 import java.util.Arrays;
 import java.util.Collection;
 import static org.junit.Assert.assertEquals;

    @RunWith(Parameterized.class)
    public class IngredientTypeTest {

        private final String input;
        private final IngredientType expectedOutput;

        public IngredientTypeTest(String input, IngredientType expectedOutput) {
            this.input = input;
            this.expectedOutput = expectedOutput;
        }

        @Parameterized.Parameters
        public static Collection<Object[]> data() {
            return Arrays.asList(new Object[][]{
                    {"SAUCE", IngredientType.SAUCE},
                    {"FILLING", IngredientType.FILLING}
            });
        }

        @Test
        public void testValueOf() {
            assertEquals(expectedOutput, IngredientType.valueOf(input));
        }
    }

