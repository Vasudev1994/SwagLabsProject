package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src\\test\\resources\\Features\\Login.feature",glue= {"Stepdefinitions"},
monochrome=true, plugin= {"pretty","html:target/loginpage.html"})
public class Runner extends AbstractTestNGCucumberTests{

}
