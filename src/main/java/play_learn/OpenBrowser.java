package play_learn;

import com.microsoft.playwright.*;

public class OpenBrowser {

    public static void main(String[] args) {

       Playwright plays= Playwright.create();
     Browser browser=  plays.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
    Page page= browser.newPage();
      page.navigate("https://www.google.com/");
    String title=  page.title();
        System.out.println(title);
        page.close();
        browser.close();
        plays.close();

    }
}
