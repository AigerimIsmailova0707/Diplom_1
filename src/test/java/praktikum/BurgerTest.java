package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class BurgerTest {

    @Mock
    private Bun bun;
    @Mock
    private Ingredient sauce;
    @Mock
    private Ingredient filling;

    private Burger burger;

    @Before
    public void setUp() {
        burger = new Burger();
    }

    @Test
    public void setBunsSetsBun() {
        burger.setBuns(bun);
        assertSame(bun, burger.bun);
    }

    @Test
    public void addIngredientIncreasesIngredientsSize() {
        burger.addIngredient(sauce);
        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void addIngredientAddsGivenIngredient() {
        burger.addIngredient(sauce);
        assertSame(sauce, burger.ingredients.get(0));
    }

    @Test
    public void removeIngredientDecreasesIngredientsSize() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        burger.removeIngredient(0);
        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void removeIngredientLeavesRemainingIngredient() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        burger.removeIngredient(0);
        assertSame(filling, burger.ingredients.get(0));
    }

    @Test
    public void moveIngredientPutsSecondIngredientFirst() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        burger.moveIngredient(0, 1);
        assertSame(filling, burger.ingredients.get(0));
    }

    @Test
    public void moveIngredientPutsFirstIngredientSecond() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        burger.moveIngredient(0, 1);
        assertSame(sauce, burger.ingredients.get(1));
    }

    @Test
    public void getPriceReturnsSumWithTwoBuns() {
        when(bun.getPrice()).thenReturn(100f);
        when(sauce.getPrice()).thenReturn(50f);
        when(filling.getPrice()).thenReturn(30f);
        burger.setBuns(bun);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        assertEquals(280f, burger.getPrice(), 0.001f);
    }

    @Test
    public void getReceiptReturnsCorrectText() {
        when(bun.getName()).thenReturn("black bun");
        when(bun.getPrice()).thenReturn(100f);
        when(sauce.getType()).thenReturn(IngredientType.SAUCE);
        when(sauce.getName()).thenReturn("hot sauce");
        when(sauce.getPrice()).thenReturn(50f);
        when(filling.getType()).thenReturn(IngredientType.FILLING);
        when(filling.getName()).thenReturn("cutlet");
        when(filling.getPrice()).thenReturn(30f);
        burger.setBuns(bun);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        String expected = String.format(
                "(==== %s ====)%n= %s %s =%n= %s %s =%n(==== %s ====)%n%nPrice: %f%n",
                "black bun", "sauce", "hot sauce", "filling", "cutlet", "black bun", 280f);

        assertEquals(expected, burger.getReceipt());
    }

    @Test
    public void getPriceWithoutIngredientsReturnsOnlyBunsPrice() {
        when(bun.getPrice()).thenReturn(100f);
        burger.setBuns(bun);
        assertEquals(200f, burger.getPrice(), 0.001f);
    }

    @Test
    public void getPriceCallsBunPriceOnce() {
        burger.setBuns(bun);
        burger.addIngredient(sauce);
        burger.getPrice();
        verify(bun, times(1)).getPrice();
    }

    @Test
    public void getPriceCallsIngredientPriceOnce() {
        burger.setBuns(bun);
        burger.addIngredient(sauce);
        burger.getPrice();
        verify(sauce, times(1)).getPrice();
    }
}