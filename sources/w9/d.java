package w9;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f83163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f83164b;

    public d(@NonNull String str) {
        this.f83163a = str;
    }

    @NonNull
    public String toString() {
        if (this.f83164b == null) {
            this.f83164b = this.f83163a + " @" + Integer.toHexString(hashCode());
        }
        return this.f83164b;
    }
}
