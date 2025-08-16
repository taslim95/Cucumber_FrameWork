package TestRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features  = ".\\Features\\FeatureFille.feature",
		glue ="StepDefination",
		dryRun = false,
		monochrome = true,
		plugin = {"pretty","html:target/Cucumber-report/reports1.html"}
		)
public class Run {
	/* this class will be empty
	 * 
	 */
}
