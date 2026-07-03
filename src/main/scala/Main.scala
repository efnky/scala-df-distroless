import com.sun.net.httpserver.{HttpServer, HttpExchange, HttpHandler}
import java.net.InetSocketAddress

object Main {
  def main(args: Array[String]): Unit = {
    val port = sys.env.getOrElse("PORT", "8080").toInt
    val server = HttpServer.create(new InetSocketAddress("0.0.0.0", port), 0)
    server.createContext("/", new HttpHandler {
      def handle(ex: HttpExchange): Unit = {
        val body = s"scala-df-distroless (fat-jar -> distroless/java21, port $port)".getBytes("UTF-8")
        ex.sendResponseHeaders(200, body.length.toLong)
        val os = ex.getResponseBody
        os.write(body)
        os.close()
      }
    })
    server.setExecutor(null)
    server.start()
    println(s"scala-df-distroless listening on 0.0.0.0:$port")
  }
}
