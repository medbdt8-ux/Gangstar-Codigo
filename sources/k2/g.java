package k2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Format f77391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Format f77392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f77393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f77394e;

    public g(String str, Format format, Format format2, int i10, int i11) {
        Assertions.checkArgument(i10 == 0 || i11 == 0);
        this.f77390a = Assertions.checkNotEmpty(str);
        this.f77391b = (Format) Assertions.checkNotNull(format);
        this.f77392c = (Format) Assertions.checkNotNull(format2);
        this.f77393d = i10;
        this.f77394e = i11;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return this.f77393d == gVar.f77393d && this.f77394e == gVar.f77394e && this.f77390a.equals(gVar.f77390a) && this.f77391b.equals(gVar.f77391b) && this.f77392c.equals(gVar.f77392c);
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f77393d) * 31) + this.f77394e) * 31) + this.f77390a.hashCode()) * 31) + this.f77391b.hashCode()) * 31) + this.f77392c.hashCode();
    }
}
