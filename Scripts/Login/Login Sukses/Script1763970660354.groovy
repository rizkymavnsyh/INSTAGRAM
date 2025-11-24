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

// 1. Buka browser dan navigasi
WebUI.openBrowser('')
WebUI.maximizeWindow() // Disarankan: Maksimalkan jendela agar elemen tidak tertutup
WebUI.navigateToUrl('https://www.instagram.com/')

// 2. TUNGGU sampai elemen username muncul (maksimal 10 detik)
// Ini mencegah error "Element not found" jika loading lambat
WebUI.waitForElementVisible(findTestObject('Object Repository/Login/Login Sukses/input_Phone number, username, or email_username'), 10)

// 3. Input Username
WebUI.setText(findTestObject('Object Repository/Login/Login Sukses/input_Phone number, username, or email_username'), 'jesse_jsse')

// 4. Input Password
// Pastikan string enkripsi valid. Jika gagal, generate ulang via Help > Encrypt Text
WebUI.setEncryptedText(findTestObject('Object Repository/Login/Login Sukses/input_Password_password'), 'zkbXsQPycgS9mAWZ0JyPlA==')

// 5. Tunggu tombol Login bisa diklik, lalu klik
WebUI.waitForElementClickable(findTestObject('Object Repository/Login/Login Sukses/div_Log in'), 10)
WebUI.click(findTestObject('Object Repository/Login/Login Sukses/div_Log in'))

// 6. Verifikasi Login (Opsional tapi penting)
// Tunggu sampai elemen halaman beranda muncul untuk memastikan login sukses
// Misalnya menunggu icon 'Home' atau profile muncul
WebUI.delay(5) // Delay statis sebentar untuk melihat hasil (bisa dihapus nanti)

// WebUI.closeBrowser() // Uncomment jika ingin browser menutup otomatis