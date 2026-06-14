package s7;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f82450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f82452d;

    public b(String str) {
        this(str, str, Integer.MIN_VALUE, 1);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f82451c == bVar.f82451c && this.f82452d == bVar.f82452d && Objects.equals(this.f82449a, bVar.f82449a) && Objects.equals(this.f82450b, bVar.f82450b);
    }

    public int hashCode() {
        return Objects.hash(this.f82449a, this.f82450b, Integer.valueOf(this.f82451c), Integer.valueOf(this.f82452d));
    }

    public b(String str, String str2, int i10, int i11) {
        this.f82449a = str;
        this.f82450b = str2;
        this.f82451c = i10;
        this.f82452d = i11;
    }
}
