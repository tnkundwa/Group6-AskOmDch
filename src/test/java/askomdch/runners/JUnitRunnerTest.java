package askomdch.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

import static io.cucumber.junit.CucumberOptions.SnippetType.CAMELCASE;


@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/ProductView.feature",
        glue = {"askomdch.stepdef",
                "askomdch.hooks",
                "askomdch.customtypes",
                "parameter.type"
        },
        plugin = { "pretty",
                "json:target/cucumber_report/CucumberJSONReport.json",
                "junit:target/cucumber_report/CucumberXMLReport.xml",
                "html:target/cucumber_report/CucumberHTMLReport.html",
                "summary"



        },
        snippets = CAMELCASE,
        dryRun = false,
        monochrome = false
)

public class JUnitRunnerTest {
}
