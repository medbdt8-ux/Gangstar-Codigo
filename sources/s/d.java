package s;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;
import com.bumptech.glide.load.Option;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayMap f82373b = new j0.a();

    private static void a(Option option, Object obj, MessageDigest messageDigest) {
        option.update(obj, messageDigest);
    }

    @Override // s.b
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f82373b.equals(((d) obj).f82373b);
        }
        return false;
    }

    @Nullable
    public <T> T get(@NonNull Option<T> option) {
        return this.f82373b.containsKey(option) ? (T) this.f82373b.get(option) : option.getDefaultValue();
    }

    @Override // s.b
    public int hashCode() {
        return this.f82373b.hashCode();
    }

    public void putAll(@NonNull d dVar) {
        this.f82373b.putAll((SimpleArrayMap) dVar.f82373b);
    }

    public d remove(@NonNull Option<?> option) {
        this.f82373b.remove(option);
        return this;
    }

    @NonNull
    public <T> d set(@NonNull Option<T> option, @NonNull T t10) {
        this.f82373b.put(option, t10);
        return this;
    }

    public String toString() {
        return "Options{values=" + this.f82373b + '}';
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // s.b
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        for (int i10 = 0; i10 < this.f82373b.size(); i10++) {
            a((Option) this.f82373b.keyAt(i10), this.f82373b.valueAt(i10), messageDigest);
        }
    }
}
