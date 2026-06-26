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

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Copy/Page_- Sun.pro/td_ant-table-cell ant-table-selection-column ant'))

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Copy/Page_- Sun.pro/button_'))

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Copy/Page_-/input_'), 'MAT-AUTO-OCJ-001')

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Copy/Page_-/input__1'), 'KG')

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Copy/Page_-/span_'))

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Copy/Page_-/input__2'), '1')

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Copy/Page_-/div_1'))

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Copy/Page_-/input__3'), '锂离子电池')

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Copy/Page_-/input__4'), '000000')

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Copy/Page_-/input__5'), '000000')

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Copy/Page_-/button_'))

