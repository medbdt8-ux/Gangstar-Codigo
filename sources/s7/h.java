package s7;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.util.UriUtil;

/* JADX INFO: loaded from: classes9.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f82484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f82485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f82486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f82487d;

    public h(@Nullable String str, long j10, long j11) {
        this.f82486c = str == null ? "" : str;
        this.f82484a = j10;
        this.f82485b = j11;
    }

    @Nullable
    public h attemptMerge(@Nullable h hVar, String str) {
        String strResolveUriString = resolveUriString(str);
        if (hVar != null && strResolveUriString.equals(hVar.resolveUriString(str))) {
            long j10 = this.f82485b;
            if (j10 != -1) {
                long j11 = this.f82484a;
                if (j11 + j10 == hVar.f82484a) {
                    long j12 = hVar.f82485b;
                    return new h(strResolveUriString, j11, j12 != -1 ? j10 + j12 : -1L);
                }
            }
            long j13 = hVar.f82485b;
            if (j13 != -1) {
                long j14 = hVar.f82484a;
                if (j14 + j13 == this.f82484a) {
                    return new h(strResolveUriString, j14, j10 != -1 ? j13 + j10 : -1L);
                }
            }
        }
        return null;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        return this.f82484a == hVar.f82484a && this.f82485b == hVar.f82485b && this.f82486c.equals(hVar.f82486c);
    }

    public int hashCode() {
        if (this.f82487d == 0) {
            this.f82487d = ((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + ((int) this.f82484a)) * 31) + ((int) this.f82485b)) * 31) + this.f82486c.hashCode();
        }
        return this.f82487d;
    }

    public Uri resolveUri(String str) {
        return UriUtil.resolveToUri(str, this.f82486c);
    }

    public String resolveUriString(String str) {
        return UriUtil.resolve(str, this.f82486c);
    }

    public String toString() {
        return "RangedUri(referenceUri=" + this.f82486c + ", start=" + this.f82484a + ", length=" + this.f82485b + ")";
    }
}
