package ea;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f54649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f54650b;

    public b(@NonNull String str) {
        this.f54649a = str;
    }

    @NonNull
    public String toString() {
        if (this.f54650b == null) {
            this.f54650b = this.f54649a + " @" + Integer.toHexString(hashCode());
        }
        return this.f54650b;
    }
}
