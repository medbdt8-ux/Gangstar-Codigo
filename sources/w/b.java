package w;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bumptech.glide.util.Preconditions;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b implements s.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f82998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final URL f82999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f83000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f83001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private URL f83002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile byte[] f83003g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f83004h;

    public b(URL url) {
        this(url, c.f83006b);
    }

    private byte[] a() {
        if (this.f83003g == null) {
            this.f83003g = getCacheKey().getBytes(s.b.f82371a);
        }
        return this.f83003g;
    }

    private String b() {
        if (TextUtils.isEmpty(this.f83001e)) {
            String string = this.f83000d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) Preconditions.checkNotNull(this.f82999c)).toString();
            }
            this.f83001e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f83001e;
    }

    private URL c() {
        if (this.f83002f == null) {
            this.f83002f = new URL(b());
        }
        return this.f83002f;
    }

    @Override // s.b
    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return getCacheKey().equals(bVar.getCacheKey()) && this.f82998b.equals(bVar.f82998b);
    }

    public String getCacheKey() {
        String str = this.f83000d;
        return str != null ? str : ((URL) Preconditions.checkNotNull(this.f82999c)).toString();
    }

    public Map<String, String> getHeaders() {
        return this.f82998b.getHeaders();
    }

    @Override // s.b
    public int hashCode() {
        if (this.f83004h == 0) {
            int iHashCode = getCacheKey().hashCode();
            this.f83004h = iHashCode;
            this.f83004h = (iHashCode * 31) + this.f82998b.hashCode();
        }
        return this.f83004h;
    }

    public String toString() {
        return getCacheKey();
    }

    public String toStringUrl() {
        return b();
    }

    public URL toURL() throws MalformedURLException {
        return c();
    }

    @Override // s.b
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(a());
    }

    public b(String str) {
        this(str, c.f83006b);
    }

    public b(URL url, c cVar) {
        this.f82999c = (URL) Preconditions.checkNotNull(url);
        this.f83000d = null;
        this.f82998b = (c) Preconditions.checkNotNull(cVar);
    }

    public b(String str, c cVar) {
        this.f82999c = null;
        this.f83000d = Preconditions.checkNotEmpty(str);
        this.f82998b = (c) Preconditions.checkNotNull(cVar);
    }
}
