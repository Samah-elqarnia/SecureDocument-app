package ma.enset.security;

import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.security.cert.*;
import java.util.Base64;

public class CertificateSignatureVerifier {
    public static void main(String[] args) throws Exception {
        String content = Files.readString(Path.of("documents/document.txt"));
        byte[] signature = Base64.getDecoder().decode(
                Files.readString(Path.of("documents/document_cert.sig")).trim());

        X509Certificate cert;
        try (FileInputStream fis = new FileInputStream("certificate.cer")) {
            cert = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(fis);
        }
        cert.checkValidity(); // lève une exception si le certificat est expiré

        Signature sig = Signature.getInstance("SHA256withRSA");
        sig.initVerify(cert.getPublicKey());
        sig.update(content.getBytes(StandardCharsets.UTF_8));

        System.out.println(sig.verify(signature)
                ? "DOCUMENT VALIDE : signature vérifiée avec le certificat de " + cert.getSubjectX500Principal()
                : "DOCUMENT NON VALIDE : signature incorrecte");
    }
}