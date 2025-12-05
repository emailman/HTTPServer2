import io.ktor.server.engine.*
import io.ktor.server.http.content.*
import io.ktor.server.netty.*
import io.ktor.server.routing.*
import java.net.InetAddress

fun main() {
    val ip = InetAddress.getLocalHost().hostAddress
    println("Server starting on IP: $ip, port: 8080")
    println("access music @ http://$ip:8080/music/carousel.mp3")

    embeddedServer(Netty, port = 8080) {
        routing {
            // Serve MP3s from src/main/resources/music
            // For the carousel music, use:
            // http://localhost:8080/music/carousel.mp3
            staticResources("/music", "music")
        }
    }.start(wait = true)
}