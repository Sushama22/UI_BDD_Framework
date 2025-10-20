package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
			features= "src/test/java/allFeatureFiles",
			glue= {"stepDefination"},
			monochrome=true,
			dryRun=false,
			plugin= {"rerun: FailedScenarion/FAcebookFailedScenarion.txt",
					"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
			}
			
		)

public class facebookTestRunner extends AbstractTestNGCucumberTests {

	
}
