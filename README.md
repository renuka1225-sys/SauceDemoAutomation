# SauceDemo Web Automation

Selenium WebDriver + Java + TestNG + Maven, Page Object Model.
Site: https://www.saucedemo.com (practice ke liye demo site)

## Kaise chalaye
1. JDK 11+, Chrome aur Eclipse/IntelliJ install karo.
2. IDE mein "Import > Existing Maven Project" karo (internet on rakho).
3. testng.xml par right click > Run As > TestNG Suite (ya terminal mein `mvn test`).
4. Fail hone par screenshot `screenshots` folder mein aayega.

## Test cases (10)
- Login: 1 valid, 4 invalid (DataProvider)
- Cart: 1 product add, 2 products add, remove
- Checkout: order complete, first name missing

## Interview mein yeh samjhao
- POM kya hai? Har page ke locators aur actions alag class mein.
- Explicit wait kyun? Element ready hone tak wait, Thread.sleep se behtar.
- DataProvider kyun? Ek test ko alag-alag data ke saath chalane ke liye.
- @BeforeMethod / @AfterMethod: har test se pehle browser khulta hai, baad mein band.
- Listener: test fail hote hi screenshot leta hai.

## Resume lines (chalane aur samajhne ke baad)
**SauceDemo Web Automation** | Selenium WebDriver, Java, TestNG, Maven
- Automated 10 test cases for login, cart and checkout using Page Object Model.
- Used explicit waits, DataProvider and a listener for failure screenshots.
