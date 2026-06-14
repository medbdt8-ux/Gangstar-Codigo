package j0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.Util;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class f77299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class f77300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class f77301c;

    public d() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f77299a.equals(dVar.f77299a) && this.f77300b.equals(dVar.f77300b) && Util.bothNullOrEqual(this.f77301c, dVar.f77301c);
    }

    public int hashCode() {
        int iHashCode = ((this.f77299a.hashCode() * 31) + this.f77300b.hashCode()) * 31;
        Class cls = this.f77301c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public void set(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
        set(cls, cls2, null);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f77299a + ", second=" + this.f77300b + '}';
    }

    public d(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
        set(cls, cls2);
    }

    public void set(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        this.f77299a = cls;
        this.f77300b = cls2;
        this.f77301c = cls3;
    }

    public d(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        set(cls, cls2, cls3);
    }
}
