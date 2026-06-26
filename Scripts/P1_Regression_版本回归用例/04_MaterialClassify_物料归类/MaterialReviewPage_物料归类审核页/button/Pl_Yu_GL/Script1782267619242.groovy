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

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_/input_'), 'G250723109')

WebUI.setEncryptedText(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_/input__1'), 'vRPQRzfLAVz/2uHe6SEpgg==')

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_/button_'))

WebUI.mouseOver(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_- Sun.pro/li__r10'))

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_- Sun.pro/span_'))

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_- Sun.pro/a__r23'))

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_- Sun.pro/textarea_'), '5108050009681\n5104100000971')

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_- Sun.pro/button_'))

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_- Sun.pro/input_Select all'))

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_- Sun.pro/button__1'))

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/input_'))

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/span_icon iconfont icon-gengduo'))

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/input__1'), '8542319091')

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/button_'))

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/input_ant-radio-input'))

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/span_'))

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/input__2'), '007')

WebUI.sendKeys(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/input__2'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/span_ant-select-selection-item'))

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/input_rc_select_27'), '0')

WebUI.sendKeys(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/input_rc_select_27'), Keys.chord(
        Keys.ENTER))

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/input_ant-input ant-input-sm css-oiqwb9 ant-inpu'), 
    '1')

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/input_ant-input ant-input-sm css-oiqwb9 ant-inpu_1'), 
    '2')

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/input_ant-input ant-input-sm css-oiqwb9 ant-inpu_2'), 
    '3')

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/input_ant-input ant-input-sm css-oiqwb9 ant-inpu_3'), 
    '4')

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/input_ant-input ant-input-sm css-oiqwb9 ant-inpu_4'), 
    '5')

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/input_ant-input ant-input-sm css-oiqwb9 ant-inpu_5'), 
    '6')

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/input_ant-input ant-input-sm css-oiqwb9 ant-inpu_6'), 
    '7')

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/input_ant-input ant-input-sm css-oiqwb9 ant-inpu_7'), 
    '8')

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/input__3'), '服务器')

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/input__4'), '12312')

WebUI.setText(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_-/input__5'), '13123')

WebUI.click(findTestObject('04_物料归类管理_MaterialClassify/Review_button/PL_Yu_GL/Page_- Sun.pro/button__1'))

