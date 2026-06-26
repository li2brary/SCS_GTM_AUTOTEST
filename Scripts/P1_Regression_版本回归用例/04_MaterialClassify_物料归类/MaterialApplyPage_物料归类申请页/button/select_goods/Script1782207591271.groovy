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

WebUI.openBrowser(null)

WebUI.navigateToUrl('https://newscs-sit.sunwoda.com/')

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Page_apply/select_goods/Page_/input__1'), 'G250723109')

WebUI.setEncryptedText(findTestObject('04_物料归类管理_MaterialClassify/Page_apply/select_goods/Page_/input_'), 'vRPQRzfLAVz/2uHe6SEpgg==')

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Page_apply/select_goods/Page_/button_'))

WebUI.mouseOver(findTestObject('04_物料归类管理_MaterialClassify/Page_apply/select_goods/Page_- Sun.pro/li__r10'))

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Page_apply/select_goods/Page_- Sun.pro/span_'))

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Page_apply/select_goods/Page_- Sun.pro/a__r1v'))

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Page_apply/select_goods/Page_- Sun.pro/button_'))

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Page_apply/select_goods/Page_- Sun.pro/input_'), '510805000941')

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Page_apply/select_goods/Page_- Sun.pro/input__1'), '电阻')

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Page_apply/select_goods/Page_- Sun.pro/input__2'), 'USD1')

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Page_apply/select_goods/Page_- Sun.pro/div_currCode_list'))

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Page_apply/select_goods/Page_- Sun.pro/button__1'))

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Page_apply/select_goods/Page_- Sun.pro/input_ant-checkbox-input'))

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Page_apply/select_goods/Page_- Sun.pro/button__2'))

