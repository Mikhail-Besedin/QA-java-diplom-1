import praktikum.*;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;


import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

@RunWith(Parameterized.class)
public class BurgerParameterizedTest {
    private Burger burger;

    @Mock
    private Bun bunMock;

    @Mock
    private Ingredient sauceMock;

    @Mock
    private Ingredient fillingMock;
    private final float bunCost;
    private final float sauceCost;
    private final float fillingCost;

    public BurgerParameterizedTest(float bunCost, float sauceCost, float fillingCost) {
        this.bunCost = bunCost;
        this.sauceCost = sauceCost;
        this.fillingCost = fillingCost;
    }

    @Parameterized.Parameters(name = "Bun: {0}, Sauce: {1}, Filling: {2}")
    public static List<Object[]> getTestData() {
        return Arrays.asList(new Object[][]{
                {100.0f, 50.0f, 80.2f},
                {150.0f, 30.5f, 90.0f},
                {200.7f, 70.0f, 60.0f}
        });
    }

    @Before
    public void init() {
        MockitoAnnotations.openMocks(this);
        burger = new Burger();
        burger.setBuns(bunMock);
    }

    @Test
    public void calculateTotalPriceWithDifferentIngredients() {
        when(bunMock.getPrice()).thenReturn(bunCost);
        when(sauceMock.getPrice()).thenReturn(sauceCost);
        when(fillingMock.getPrice()).thenReturn(fillingCost);
        burger.addIngredient(sauceMock);
        burger.addIngredient(fillingMock);
        float expectedTotal = bunCost * 2 + sauceCost + fillingCost;
        assertEquals("Total price calculation is incorrect",
                expectedTotal, burger.getPrice(), 0.001f);
    }

    @Test
    public void generateCorrectReceiptFormat() {
        when(bunMock.getName()).thenReturn("Sesame Bun");
        when(bunMock.getPrice()).thenReturn(bunCost);
        when(sauceMock.getName()).thenReturn("Garlic Sauce");
        when(sauceMock.getType()).thenReturn(IngredientType.SAUCE);
        when(sauceMock.getPrice()).thenReturn(sauceCost);
        burger.addIngredient(sauceMock);
        String expected = String.format("(==== Sesame Bun ====)%n" +
                        "= sauce Garlic Sauce =%n" +
                        "(==== Sesame Bun ====)%n" +
                        "%nPrice: %f%n",
                bunCost * 2 + sauceCost);
        assertEquals("Receipt format is incorrect", expected, burger.getReceipt());
    }
}