package ma.enset.security;

import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

public class DocumentSignatureVerifier {
    public static void main(String[] args) throws Exception {
        String content = Files.readString(Path.of("documents/document.txt"));
        try {
            byte[] signature = Base64.getDecoder().decode(
                    Files.readString(Path.of("documents/document.sig")).trim());
            byte[] keyBytes = Base64.getDecoder().decode(
                    Files.readString(Path.of("documents/public.key")).trim());
            PublicKey publicKey = KeyFactory.getInstance("RSA")
                    .generatePublic(new X509EncodedKeySpec(keyBytes));

            Signature sig = Signature.getInstance("SHA256withRSA");
            sig.initVerify(publicKey);
            sig.update(content.getBytes(StandardCharsets.UTF_8));
            System.out.println(sig.verify(signature) ? "SIGNATURE VALIDE" : "SIGNATURE INVALIDE");
        } catch (Exception e) {
            // signature corrompue (Base64 ou format invalide)
            System.out.println("SIGNATURE INVALIDE (" + e.getClass().getSimpleName() + ")");
        }
    }
}
