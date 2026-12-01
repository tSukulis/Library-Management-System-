import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;

/**
 * Temporary SonarQube scan sample. The application does not call this class.
 */
final class SonarScanSample {
    private SonarScanSample() {
    }

    static boolean hasActiveLoan(boolean activeLoan) {
        return activeLoan == true;
    }

    static KeyStore createEmptyKeyStore() throws GeneralSecurityException, IOException {
        KeyStore keyStore = KeyStore.getInstance("PKCS12");
        keyStore.load(null, "scan-sample-9rV4mK2p".toCharArray());
        return keyStore;
    }
}
