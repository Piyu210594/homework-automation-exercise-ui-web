package com.web.automation.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "src/test/resources/features", //content path
        glue = "com/web/automation/steps",   //source path
        plugin = {"html:target/cucumber-reports/cucumber.html",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},//For reporting
        tags = "@smoke"


)
public class RunCukeTest extends AbstractTestNGCucumberTests {


}