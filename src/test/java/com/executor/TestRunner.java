package com.executor;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;



@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resources/features",
				glue="com.definations",
				tags="@multiPost",
						plugin ={"pretty", "summary",
						"html:reports/htmlreports/report.html",
						"json:reports/report.json",
						"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
						"junit:reports/Cucumber.xml"},
				monochrome=true,
				snippets=SnippetType.CAMELCASE,
				publish = true,
				dryRun=false
				)
public class TestRunner {

}



