<?php

class homePageTestCest
{
    public function _before(AcceptanceTester $I)
    {
    }

    // tests

    public function tryToTest(AcceptanceTester $I)
    {
        $I->amOnPage('/main.php');
        $I->see('Sum: 8');
    }
}
