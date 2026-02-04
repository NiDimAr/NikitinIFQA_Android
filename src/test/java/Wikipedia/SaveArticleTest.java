package Wikipedia;

import Hooks.DriverManager;
import config.ConfigReader;
import org.junit.jupiter.api.Test;
import pages.SaveArticlePage;

public class SaveArticleTest extends DriverManager {

    @Test
    void saveArticleToReadingListTest() {

        SaveArticlePage page = new SaveArticlePage(driver);

        page.saveArticle(ConfigReader.config.articleName());
        page.openSaved();

        assert page.isArticleInSaved(ConfigReader.config.articleName()) : "Статья не появилась в Saved";
    }
}