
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

WebUI.setText(findTestObject('Page_MAT/Page_AddItem/Page_MAT_Commodity/Page_- Sun.pro/textarea_'), itemcode)

WebUI.click(findTestObject('Page_MAT/Page_AddItem/Page_MAT_Commodity/Page_/svg_svg'))

WebUI.click(findTestObject('Page_MAT/Page_AddItem/Page_MAT_Commodity/Page_/td_ant-table-cell ant-table-selection-column ant'))

WebUI.click(findTestObject('Page_MAT/Page_AddItem/Page_MAT_Commodity/Page_- Sun.pro/svg_svg'))

WebUI.click(findTestObject('Page_MAT/Page_AddItem/Page_MAT_Commodity/Page_-/span_ant-select-selection-item'))

WebUI.setText(findTestObject('Page_MAT/Page_AddItem/Page_MAT_Commodity/Page_-/input_'), ciqcode)

WebUI.sendKeys(findTestObject('Page_MAT/Page_AddItem/Page_MAT_Commodity/Page_-/input_'), Keys.chord(Keys.ENTER))

WebUI.setText(findTestObject('Page_MAT/Page_AddItem/Page_MAT_Commodity/Page_-/input__1'), unit)

WebUI.sendKeys(findTestObject('Page_MAT/Page_AddItem/Page_MAT_Commodity/Page_-/input__1'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('Page_MAT/Page_AddItem/Page_MAT_Commodity/Page_-/span_'))

WebUI.click(findTestObject('Page_MAT/Page_AddItem/Page_MAT_Commodity/Page_-/span__1'))

WebUI.click(findTestObject('Page_MAT/Page_AddItem/Page_MAT_Commodity/Page_-/span__2'))

WebUI.click(findTestObject('Page_MAT/Page_AddItem/Page_MAT_Commodity/Page_/span_'))

WebUI.click(findTestObject('Page_MAT/Page_AddItem/Page_MAT_Commodity/Page_/span__1'))

