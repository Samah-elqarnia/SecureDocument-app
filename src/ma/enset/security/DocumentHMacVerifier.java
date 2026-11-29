package ma.enset.security;


import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;


public class DocumentHMacVerifier {
    public static void main(String[] args) throws Exception {
        String content = Files.readString(Path.of("documents/document.txt"));
        String received = Files.readString(Path.of("documents/document.hmac")).trim();
        String computed = DocumentHMacGenerator.hmac(content);

        boolean ok = MessageDigest.isEqual(
                computed.getBytes(StandardCharsets.UTF_8),
                received.getBytes(StandardCharsets.UTF_8));
        System.out.println(ok ? "DOCUMENT VALIDE" : "DOCUMENT MODIFIE");
    }
}