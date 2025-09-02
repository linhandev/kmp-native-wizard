import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Serializable
private data class Message(
    val topic: String,
    val content: String,
)

private val PrettyPrintJson = Json {
    prettyPrint = true
}

@OptIn(kotlin.experimental.ExperimentalNativeApi::class)
@CName("kotlin_main")
fun main(): Int {
    val message = Message(
        topic = "Kotlin/Native",
        content = "Hello!"
    )
    val a = 1 / 0
    println(PrettyPrintJson.encodeToString(message))
    return 0
}
