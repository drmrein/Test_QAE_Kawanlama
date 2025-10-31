import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

// preparation set up browser
WebUI.openBrowser('')

WebUI.delay(2)

WebUI.maximizeWindow()

WebUI.navigateToUrl(GlobalVariable.url)

// assertion shown label home page
WebUI.waitForElementPresent(findTestObject('homePage/label_cura_healthcare'), 7)

// click button make appointment
WebUI.click(findTestObject('homePage/button_make_appointment'))

// get value from atribut username 'value'
String usernameValue = WebUI.getAttribute(findTestObject('loginPage/value_username'), 'value')

// get value from atribut password 'value'
String passwordValue = WebUI.getAttribute(findTestObject('loginPage/value_password'), 'value')

//reuse the username from attribute
WebUI.setText(findTestObject('loginPage/input_username'), usernameValue)

//reuse the password from attribute
WebUI.setText(findTestObject('loginPage/input_password'), passwordValue)

// click login button
WebUI.click(findTestObject('loginPage/button_login'))

// assertion shown label make appointment or successfully login
WebUI.waitForElementPresent(findTestObject('homePage/label_make_appointment'), 0)

