package ma.enset.security;

import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.Base64;

public class DocumentSignerWithKeystore {
    public static void main(String[] args) throws Exception {
        char[] pwd = "votre_mot_de_passe".toCharArray();
        KeyStore ks = KeyStore.getInstance("PKCS12");
        try (FileInputStream fis = new FileInputStream("secure-app.p12")) { ks.load(fis, pwd); }
        PrivateKey pk = (PrivateKey) ks.getKey("emetteur", pwd);

        String content = Files.readString(Path.of("documents/document.txt"));
        Signature sig = Signature.getInstance("SHA256withRSA");
        sig.initSign(pk);
        sig.update(content.getBytes(StandardCharsets.UTF_8));
        Files.writeString(Path.of("documents/document_cert.sig"),
                Base64.getEncoder().encodeToString(sig.sign()));
        System.out.println("Document signé avec la clé du keystore.");
    }
}

