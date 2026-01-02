package test_pkg;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Test;
import base_package.Base_class;

public class Homepage_test extends Base_class {

    @Test(priority = 1, dependsOnGroups = "login")
    public void searchBookTest() {
        homeobj.searchBook("aadujeevitham");
    }

    @Test(priority = 2)
    public void bookClickTest() {
        homeobj.clickBookName();
        System.out.println("Book name clicked successfully");
    }

    @Test(priority = 3)
    public void starRatingTest() {
        homeobj.clickStarRating();
        System.out.println("Star rating clicked successfully");
    }

    @Test(priority = 4)
    public void writeReviewTest() {
        homeobj.writeReview("i like the book");
        System.out.println("Review entered successfully");
    //    Assert.assertTrue(true);
    }

    @Test(priority = 5)
    public void screenshotTest() throws IOException {
        homeobj.screenshot();
        System.out.println("Screenshot taken successfully");
    }
}




