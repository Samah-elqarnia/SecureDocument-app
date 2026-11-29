package ma.enset.security;

import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;

public class DocumentSigner {
    public static void main(String[] args) throws Exception {
        String content = Files.readString(Path.of("documents/document.txt"));
        byte[] keyBytes = Base64.getDecoder().decode(
                Files.readString(Path.of("documents/private.key")).trim());
        PrivateKey privateKey = KeyFactory.getInstance("RSA")
                .generatePrivate(new PKCS8EncodedKeySpec(keyBytes));

        Signature sig = Signature.getInstance("SHA256withRSA");
        sig.initSign(privateKey);
        sig.update(content.getBytes(StandardCharsets.UTF_8));
        String signature = Base64.getEncoder().encodeToString(sig.sign());

        System.out.println("Signature : " + signature);
        Files.writeString(Path.of("documents/document.sig"), signature);
    }
}