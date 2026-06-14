package s7;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f82467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82468c;

    public d(String str, @Nullable String str2, @Nullable String str3) {
        this.f82466a = str;
        this.f82467b = str2;
        this.f82468c = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return Objects.equals(this.f82466a, dVar.f82466a) && Objects.equals(this.f82467b, dVar.f82467b) && Objects.equals(this.f82468c, dVar.f82468c);
    }

    public int hashCode() {
        int iHashCode = this.f82466a.hashCode() * 31;
        String str = this.f82467b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f82468c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
