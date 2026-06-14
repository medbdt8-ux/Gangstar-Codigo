package io.bidmachine.media3.exoplayer;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes9.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f59883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Format f59884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Format f59885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f59886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f59887e;

    public j(String str, Format format, Format format2, int i10, int i11) {
        Assertions.checkArgument(i10 == 0 || i11 == 0);
        this.f59883a = Assertions.checkNotEmpty(str);
        this.f59884b = (Format) Assertions.checkNotNull(format);
        this.f59885c = (Format) Assertions.checkNotNull(format2);
        this.f59886d = i10;
        this.f59887e = i11;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return this.f59886d == jVar.f59886d && this.f59887e == jVar.f59887e && this.f59883a.equals(jVar.f59883a) && this.f59884b.equals(jVar.f59884b) && this.f59885c.equals(jVar.f59885c);
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f59886d) * 31) + this.f59887e) * 31) + this.f59883a.hashCode()) * 31) + this.f59884b.hashCode()) * 31) + this.f59885c.hashCode();
    }
}
