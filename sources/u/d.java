package u;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j0.b f82703a = new j0.b(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Pools.Pool f82704b = FactoryPools.threadSafe(10, new a());

    class a implements FactoryPools.d {
        a() {
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.d
        public b create() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    private static final class b implements FactoryPools.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MessageDigest f82706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final StateVerifier f82707b = StateVerifier.newInstance();

        b(MessageDigest messageDigest) {
            this.f82706a = messageDigest;
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.f
        @NonNull
        public StateVerifier getVerifier() {
            return this.f82707b;
        }
    }

    private String a(s.b bVar) {
        b bVar2 = (b) Preconditions.checkNotNull(this.f82704b.acquire());
        try {
            bVar.updateDiskCacheKey(bVar2.f82706a);
            return Util.sha256BytesToHex(bVar2.f82706a.digest());
        } finally {
            this.f82704b.release(bVar2);
        }
    }

    public String getSafeKey(s.b bVar) {
        String strA;
        synchronized (this.f82703a) {
            strA = (String) this.f82703a.get(bVar);
        }
        if (strA == null) {
            strA = a(bVar);
        }
        synchronized (this.f82703a) {
            this.f82703a.put(bVar, strA);
        }
        return strA;
    }
}
