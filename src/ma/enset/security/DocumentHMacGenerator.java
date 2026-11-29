package ma.enset.security;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Base64;

    public class DocumentHMacGenerator {
        static final String SECRET = "cle-secrete-partagee-2024";

        public static String hmac(String data) throws Exception {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(SECRET.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            return Base64.getEncoder().encodeToString(mac.doFinal(data.getBytes(StandardCharsets.UTF_8)));
        }

        public static void main(String[] args) throws Exception {
            String content = Files.readString(Path.of("documents/document.txt"));
            String h = hmac(content);
            System.out.println("Contenu : " + content);
            System.out.println("HMAC    : " + h);
            Files.writeString(Path.of("documents/document.hmac"), h);
        }
    }
