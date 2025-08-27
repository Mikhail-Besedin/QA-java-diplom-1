import praktikum.*;

import org.assertj.core.api.SoftAssertions;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

@RunWith(MockitoJUnitRunner.class)
public class BurgerComponentTest {

    private Burger burger;

    @Mock
    private Bun bunMock;

    @Mock
    private Ingredient firstIngredientMock;

    @Mock
    private Ingredient secondIngredientMock;

    @Before
    public void prepareBurger() {
        burger = new Burger();
        burger.setBuns(bunMock);
    }

    @Test
    public void shouldChangeBunWhenSetBunsCalled() {
        Bun newBunMock = mock(Bun.class);
        burger.setBuns(newBunMock);
        assertThat(burger.bun).isEqualTo(newBunMock);
    }

    @Test
    public void shouldContainAddedIngredients() {
        burger.addIngredient(firstIngredientMock);
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(burger.ingredients)
                .hasSize(1)
                .containsExactly(firstIngredientMock);
        softly.assertAll();
    }

    @Test
    public void shouldRemoveIngredientByIndex() {
        burger.addIngredient(firstIngredientMock);
        burger.removeIngredient(0);
        assertThat(burger.ingredients).isEmpty();
    }

    @Test
    public void shouldChangeIngredientsOrderWhenMoved() {
        burger.addIngredient(firstIngredientMock);
        burger.addIngredient(secondIngredientMock);
        burger.moveIngredient(0, 1);
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(burger.ingredients.get(0))
                .isEqualTo(secondIngredientMock);
        softly.assertThat(burger.ingredients.get(1))
                .isEqualTo(firstIngredientMock);
        softly.assertAll();
    }
}