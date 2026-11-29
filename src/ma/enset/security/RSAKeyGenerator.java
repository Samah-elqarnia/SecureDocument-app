package ma.enset.security;


import java.nio.file.*;
import java.security.*;
import java.util.Base64;

public class RSAKeyGenerator {
    public static void main(String[] args) throws Exception {
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("RSA");
        kpg.initialize(2048);
        KeyPair kp = kpg.generateKeyPair();

        String priv = Base64.getEncoder().encodeToString(kp.getPrivate().getEncoded());
        String pub  = Base64.getEncoder().encodeToString(kp.getPublic().getEncoded());

        Files.writeString(Path.of("documents/private.key"), priv);
        Files.writeString(Path.of("documents/public.key"), pub);
        System.out.println("Clés générées.");
    }
}

