package s7;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f82480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f82483e;

    public g(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.f82479a = str;
        this.f82480b = str2;
        this.f82481c = str3;
        this.f82482d = str4;
        this.f82483e = str5;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Objects.equals(this.f82479a, gVar.f82479a) && Objects.equals(this.f82480b, gVar.f82480b) && Objects.equals(this.f82481c, gVar.f82481c) && Objects.equals(this.f82482d, gVar.f82482d) && Objects.equals(this.f82483e, gVar.f82483e);
    }

    public int hashCode() {
        String str = this.f82479a;
        int iHashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f82480b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f82481c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f82482d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f82483e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}
