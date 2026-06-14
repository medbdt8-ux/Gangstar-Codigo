package i0;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;
import s.b;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f55061b;

    public a(@NonNull Object obj) {
        this.f55061b = Preconditions.checkNotNull(obj);
    }

    @Override // s.b
    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f55061b.equals(((a) obj).f55061b);
        }
        return false;
    }

    @Override // s.b
    public int hashCode() {
        return this.f55061b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f55061b + '}';
    }

    @Override // s.b
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.f55061b.toString().getBytes(b.f82371a));
    }
}
