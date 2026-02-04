package Wikipedia;

import Hooks.DriverManager;
import config.ConfigReader;
import org.junit.jupiter.api.Test;
import pages.SearchArticlePage;

public class SearchArticleTest extends DriverManager {

    @Test
    void searchAndOpenArticleTest() {
        SearchArticlePage page = new SearchArticlePage(driver);

        page.searchForArticle(ConfigReader.config.articleName());

        assert page.isArticleOpened() : "Статья не открылась";
    }
}