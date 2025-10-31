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

// step for call test case login
WebUI.callTestCase(findTestCase('Calltestcase/callLogin'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.delay(3)

// step for pick a facility dropdown
CustomKeywords.'steps.facilityDropdown.facilityDrp'(GlobalVariable.facility)

WebUI.click(findTestObject('appointmentPage/input_hospotal_readmission'))

WebUI.click(findTestObject('appointmentPage/input_visitDate'))

// set date for visit date
WebUI.setText(findTestObject('appointmentPage/input_visitDate'), GlobalVariable.visitDate)

// input comment
WebUI.setText(findTestObject('appointmentPage/input_comment'), GlobalVariable.comment)

// click button appointment
WebUI.click(findTestObject('appointmentPage/button_appointment'))

// assertion that successfuly make an appointment and label will be displayed
WebUI.verifyElementText(findTestObject('confirmationPage/label_confirmation'), 'Appointment Confirmation')

// step for verify that the data displayed match with prev inputed data
WebUI.verifyElementText(findTestObject('confirmationPage/label_facility'), GlobalVariable.facility)

WebUI.verifyElementText(findTestObject('confirmationPage/label_visitDate'), GlobalVariable.visitDate)

WebUI.verifyElementText(findTestObject('confirmationPage/label_comment'), GlobalVariable.comment)

