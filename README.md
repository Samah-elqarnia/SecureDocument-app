# 🔐 SecureDocumentApp

Application Java pour **sécuriser la transmission de documents numériques** : intégrité (HMAC), authenticité et non-répudiation (signature RSA) et distribution de clés publiques via **certificats X.509**.

---

## Contexte

Une organisation souhaite échanger des documents numériques entre utilisateurs. À la réception d'un document, le destinataire doit pouvoir vérifier :

- ✅ que le contenu n'a **pas été modifié** ;
- ✅ que le document provient bien de **l'émetteur annoncé** ;
- ✅ que la **signature** associée est valide ;
- ✅ que la **clé publique** utilisée provient d'un **certificat numérique**.

---

## Concepts abordés

| Concept | Technologie |
|---|---|
| Intégrité avec clé secrète partagée | HMAC – `HmacSHA256` |
| Paires de clés asymétriques | RSA 2048 bits |
| Signature numérique | `SHA256withRSA` |
| Certificats numériques | X.509, `keytool`, `CertificateFactory` |

---

## Structure du projet

```
SecureDocumentApp/
├── documents/
│   ├── document.txt          # Document original
│   ├── document.hmac         # HMAC (Base64)
│   ├── document.sig          # Signature RSA (Base64)
│   ├── private.key           # Clé privée RSA (Base64)
│   ├── public.key            # Clé publique RSA (Base64)
│   ├── secure-app.p12        # Keystore PKCS12
│   └── certificate.cer       # Certificat public exporté
└── src/
    └── ma/enset/security/
        ├── DocumentHMacGenerator.java
        ├── DocumentHMacVerifier.java
        ├── RSAKeyGenerator.java
        ├── DocumentSigner.java
        ├── DocumentSignatureVerifier.java
        ├── CertificateReader.java
        └── CertificateSignatureVerifier.java
```

---

## ⚙️ Prérequis

- **JDK 11+** (JDK 17 recommandé)
- Un IDE (IntelliJ IDEA, Eclipse) ou `javac` / `java` en ligne de commande
- `keytool` (fourni avec le JDK)

---

## 🚀 Installation

```bash
git clone https://github.com/Samah-elqarnia/SecureDocument-app.git
cd SecureDocument-app
```

Ajouter au `.gitignore` :

```
documents/private.key
documents/secure-app.p12
out/
```