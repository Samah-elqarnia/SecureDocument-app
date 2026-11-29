package ma.enset.security;

import java.io.FileInputStream;
import java.security.PublicKey;
import java.security.cert.*;
import java.util.Base64;

public class CertificateReader {
    public static void main(String[] args) throws Exception {
        try (FileInputStream fis = new FileInputStream("certificate.cer")) {
            CertificateFactory cf = CertificateFactory.getInstance("X.509");
            X509Certificate cert = (X509Certificate) cf.generateCertificate(fis);

            System.out.println(cert);  // toutes les informations
            System.out.println("Sujet     : " + cert.getSubjectX500Principal());
            System.out.println("Émetteur  : " + cert.getIssuerX500Principal());
            System.out.println("Validité  : " + cert.getNotBefore() + " -> " + cert.getNotAfter());

            PublicKey pk = cert.getPublicKey();
            System.out.println("Algorithme: " + pk.getAlgorithm());
            System.out.println("Format    : " + pk.getFormat());
            System.out.println("Base64    : " + Base64.getEncoder().encodeToString(pk.getEncoded()));
        }
    }
}
