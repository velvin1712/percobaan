import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

public class main {
    public static void main(String[] args) throws IOException {
        int port = 8080;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", new RootHandler());
        server.setExecutor(null);
        System.out.println("Server berjalan di http://localhost:" + port + "/");
        server.start();
    }

    static class RootHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String html = "<!DOCTYPE html>"
                    + "<html lang=\"id\">"
                    + "<head>"
                    + "<meta charset=\"utf-8\">"
                    + "<meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">"
                    + "<title>Kalkulator & Pencari Video</title>"
                    + "<style>"
                    + "body{font-family:Arial,Helvetica,sans-serif;margin:0;background:linear-gradient(135deg,#0f172a,#2563eb);color:#0f172a;}"
                    + ".container{max-width:900px;margin:40px auto;background:#fff;padding:24px;border-radius:16px;box-shadow:0 10px 30px rgba(0,0,0,.2);}"
                    + "h1{margin-top:0;}"
                    + ".grid{display:grid;grid-template-columns:1fr 1fr;gap:24px;}"
                    + ".card{background:#f8fafc;padding:20px;border-radius:12px;border:1px solid #e2e8f0;}"
                    + ".display{width:100%;padding:12px;font-size:24px;border:1px solid #cbd5e1;border-radius:8px;margin-bottom:12px;text-align:right;}"
                    + ".buttons{display:grid;grid-template-columns:repeat(4,1fr);gap:10px;}"
                    + ".btn{padding:14px;border:none;border-radius:8px;background:#2563eb;color:white;font-size:18px;cursor:pointer;}"
                    + ".btn:hover{background:#1d4ed8;}"
                    + ".btn.equal{background:#10b981;}"
                    + ".btn.equal:hover{background:#059669;}"
                    + ".btn.clear{background:#ef4444;}"
                    + ".btn.clear:hover{background:#dc2626;}"
                    + "form{display:flex;gap:10px;margin-top:12px;flex-wrap:wrap;}"
                    + "input[type=text]{flex:1;min-width:220px;padding:12px;border:1px solid #cbd5e1;border-radius:8px;}"
                    + "button[type=submit]{padding:12px 16px;border:none;border-radius:8px;background:#10b981;color:white;cursor:pointer;}"
                    + "@media (max-width: 700px){.grid{grid-template-columns:1fr;}}"
                    + "</style>"
                    + "</head>"
                    + "<body>"
                    + "<div class=\"container\">"
                    + "<h1>Web Kalkulator & Pencari Video</h1>"
                    + "<p>Gunakan kalkulator di samping untuk menghitung, lalu cari video favorit Anda.</p>"
                    + "<div class=\"grid\">"
                    + "<div class=\"card\">"
                    + "<input id=\"display\" class=\"display\" value=\"0\" readonly>"
                    + "<div class=\"buttons\">"
                    + "<button class=\"btn\" data-value=\"7\">7</button>"
                    + "<button class=\"btn\" data-value=\"8\">8</button>"
                    + "<button class=\"btn\" data-value=\"9\">9</button>"
                    + "<button class=\"btn\" data-value=\"/\">÷</button>"
                    + "<button class=\"btn\" data-value=\"4\">4</button>"
                    + "<button class=\"btn\" data-value=\"5\">5</button>"
                    + "<button class=\"btn\" data-value=\"6\">6</button>"
                    + "<button class=\"btn\" data-value=\"*\">×</button>"
                    + "<button class=\"btn\" data-value=\"1\">1</button>"
                    + "<button class=\"btn\" data-value=\"2\">2</button>"
                    + "<button class=\"btn\" data-value=\"3\">3</button>"
                    + "<button class=\"btn\" data-value=\"-\">−</button>"
                    + "<button class=\"btn\" data-value=\"0\">0</button>"
                    + "<button class=\"btn\" data-value=\".\">.</button>"
                    + "<button class=\"btn equal\" data-action=\"equal\">=</button>"
                    + "<button class=\"btn\" data-value=\"+\">+</button>"
                    + "<button class=\"btn clear\" data-action=\"clear\">C</button>"
                    + "</div>"
                    + "</div>"
                    + "<div class=\"card\">"
                    + "<h2>Cari Video</h2>"
                    + "<p>Masukkan kata kunci, lalu buka hasil pencarian YouTube.</p>"
                    + "<form action=\"https://www.youtube.com/results\" method=\"get\" target=\"_blank\">"
                    + "<input type=\"text\" name=\"search_query\" placeholder=\"Contoh: Java tutorial\" required>"
                    + "<button type=\"submit\">Cari Video</button>"
                    + "</form>"
                    + "</div>"
                    + "</div>"
                    + "</div>"
                    + "<script>"
                    + "const display = document.getElementById('display');"
                    + "const buttons = document.querySelectorAll('.btn');"
                    + "let expression = '';"
                    + "buttons.forEach(button => {"
                    + "button.addEventListener('click', () => {"
                    + "const value = button.getAttribute('data-value');"
                    + "const action = button.getAttribute('data-action');"
                    + "if (action === 'clear') {"
                    + "expression = '';"
                    + "display.value = '0';"
                    + "} else if (action === 'equal') {"
                    + "try {"
                    + "const result = Function('return ' + expression)();"
                    + "display.value = Number.isFinite(result) ? result : 'Error';"
                    + "expression = String(result);"
                    + "} catch (e) {"
                    + "display.value = 'Error';"
                    + "expression = '';"
                    + "}"
                    + "} else {"
                    + "expression += value;"
                    + "display.value = expression;"
                    + "}"
                    + "});"
                    + "});"
                    + "</script>"
                    + "</body>"
                    + "</html>";

            byte[] bytes = html.getBytes("UTF-8");
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
            exchange.sendResponseHeaders(200, bytes.length);
            OutputStream os = exchange.getResponseBody();
            os.write(bytes);
            os.close();
        }
    }
}
