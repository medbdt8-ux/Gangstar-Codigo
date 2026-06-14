package d1;

import android.util.Pair;
import com.digitalturbine.ignite.encryption.d;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f54206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f54207c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SecretKey f54205a = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AlgorithmParameterSpec f54208d = new e1.a().a();

    public final void a() throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        com.digitalturbine.ignite.authenticator.logger.a.a("%s : init", "EncryptionManager");
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (!keyStore.containsAlias("dtx_ignite_service_storage")) {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(this.f54208d);
            keyGenerator.generateKey();
        }
        Key key = keyStore.getKey("dtx_ignite_service_storage", null);
        if (key instanceof SecretKey) {
            this.f54205a = (SecretKey) key;
            this.f54206b = new d();
            this.f54207c = new a();
        }
    }

    public final Pair a(String str) {
        if (this.f54206b != null) {
            return d.a(this.f54205a, str);
        }
        return null;
    }

    public final String a(String str, byte[] bArr) {
        if (this.f54207c != null) {
            return com.digitalturbine.ignite.encryption.a.a(com.digitalturbine.ignite.encryption.a.a(2, bArr, this.f54205a), str);
        }
        return null;
    }
}
