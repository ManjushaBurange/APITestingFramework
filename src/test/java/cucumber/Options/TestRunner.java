package cucumber.Options;

import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import io.cucumber.junit.platform.engine.Cucumber;
@Cucumber
@Suite
@SelectClasspathResource("features")

public class TestRunner {
}






