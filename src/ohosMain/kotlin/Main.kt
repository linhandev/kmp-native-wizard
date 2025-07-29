import platform.ohos.OH_LOG_Print
import platform.ohos.LOG_APP
import platform.ohos.LOG_FATAL

actual fun getOsVersion(): String {
    return "harmony os version"
}

actual fun printLog(message: String) {
    OH_LOG_Print(LOG_APP,LOG_FATAL, 0u, "KMP_WIZARD_LOG", message)
}
