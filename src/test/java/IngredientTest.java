import org.assertj.core.api.SoftAssertions;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import praktikum.Ingredient;
import praktikum.IngredientType;
import java.util.Arrays;
import java.util.Collection;

    @RunWith(Parameterized.class)
    public class IngredientTest {

        private final IngredientType expectedType;
        private final String expectedName;
        private final float expectedPrice;

        @Parameterized.Parameters
        public static Collection<Object[]> testData() {
            return Arrays.asList(new Object[][] {
                    {IngredientType.SAUCE, "hot sauce", 100.0f},
                    {IngredientType.FILLING, "cutlet", 200.0f}
            });
        }

        public IngredientTest(IngredientType expectedType, String expectedName, float expectedPrice) {
            this.expectedType = expectedType;
            this.expectedName = expectedName;
            this.expectedPrice = expectedPrice;
        }

        @Test
        public void testAllProperties() {
            Ingredient ingredient = new Ingredient(expectedType, expectedName, expectedPrice);
            SoftAssertions softly = new SoftAssertions();
            softly.assertThat(ingredient.getType())
                    .as("Type should match")
                    .isEqualTo(expectedType);

            softly.assertThat(ingredient.getName())
                    .as("Name should match")
                    .isEqualTo(expectedName);

            softly.assertThat(ingredient.getPrice())
                    .as("Price should match")
                    .isEqualTo(expectedPrice);

            softly.assertAll();
        }}
