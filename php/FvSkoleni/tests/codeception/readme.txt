1. https://codeception.com/codecept.phar
2. mkdir bin
   move codecept.phar bin\codecept
3. php bin\codecept --version
4. php bin\codecept bootstrap
5. php bin\codecept generate:suite acceptance


Potom

tests/acceptance.suite.yml - Konfigurace

Změnit na:


actor: AcceptanceTester
modules:
    enabled:
        - PhpBrowser:
            url: http://localhost/main.php


- upravit konfiguraci pro skutecny prohlizec



6. php bin\codecept generate:cest acceptance homePageTest - vytvori test

7. File > Settings > PHP > TestFrameworks > + > pridani cesty codeception
           untitiled\tests\codeception\bin\codecept

8. spusteni pres PhpBrowser

  php bin\codecept run acceptance





Alternativne ChromeDriver -potreba stahnout exe
