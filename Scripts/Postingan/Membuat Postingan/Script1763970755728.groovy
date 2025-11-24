import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebElement as WebElement
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import org.openqa.selenium.JavascriptExecutor as JavascriptExecutor
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.navigateToUrl('https://www.instagram.com/')

WebUI.setText(findTestObject('Object Repository/Postingan/Page_Instagram/input_Phone number, username, or email_username'), 
    'jesse_jsse')

WebUI.setEncryptedText(findTestObject('Object Repository/Postingan/Page_Instagram/input_Password_password'), 'zkbXsQPycgS9mAWZ0JyPlA==')

WebUI.click(findTestObject('Object Repository/Postingan/Page_Instagram/div_Log in'))

WebUI.click(findTestObject('Object Repository/Postingan/Page_Instagram/svg_New post'))

WebUI.click(findTestObject('Object Repository/Postingan/Page_Create new post  Instagram/button_Select from computer'))

WebUI.uploadFile(findTestObject('Object Repository/Postingan/Page_Create new post  Instagram/button_Select from computer'), 
    'D:\\Kuliah\\Semester 5\\Pengujian dan Implementasi Sistem\\MK.jpg')

