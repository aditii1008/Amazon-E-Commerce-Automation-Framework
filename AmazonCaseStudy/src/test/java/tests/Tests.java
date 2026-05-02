package tests;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.*;


@Listeners(core.TestListener.class)
public class Tests extends BaseTest{

    @Test(priority = 1)
    public void login() {
        LoginPage login = new LoginPage(driver, wait);
        login.signIn();
        login.login();
    }

    @Test(priority = 2)
    public void search() {
        SearchPage searchPage = new SearchPage(driver, wait);
        searchPage.search();
    }

    @Test(priority = 3)
    public void filter() throws InterruptedException {
        Filter1 filter = new Filter1(driver, wait);
        filter.price();
        filter.brand();
        filter.review();
        filter.scrollThroughResults();
    }

    @Test(priority = 4)
    public void addToWishlist() throws InterruptedException{
        Wishlist wishlist = new Wishlist(driver, wait);
        wishlist.wishList();
    }

    @Test(priority = 5)
    public void wishlistToCart() {
        AddToCart addToCart = new AddToCart(driver, wait);
        addToCart.addToCart();
    }

    @Test(priority = 6)
    public void buy() {
        Buy buy = new Buy(driver, wait);
        buy.buy();

    }

}
