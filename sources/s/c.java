package s;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class c implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Collection f82372b;

    @SafeVarargs
    public c(@NonNull g... gVarArr) {
        if (gVarArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.f82372b = Arrays.asList(gVarArr);
    }

    @Override // s.b
    public boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f82372b.equals(((c) obj).f82372b);
        }
        return false;
    }

    @Override // s.b
    public int hashCode() {
        return this.f82372b.hashCode();
    }

    @Override // s.g
    @NonNull
    public s transform(@NonNull Context context, @NonNull s sVar, int i10, int i11) {
        Iterator it = this.f82372b.iterator();
        s sVar2 = sVar;
        while (it.hasNext()) {
            s sVarTransform = ((g) it.next()).transform(context, sVar2, i10, i11);
            if (sVar2 != null && !sVar2.equals(sVar) && !sVar2.equals(sVarTransform)) {
                sVar2.recycle();
            }
            sVar2 = sVarTransform;
        }
        return sVar2;
    }

    @Override // s.g, s.b
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        Iterator it = this.f82372b.iterator();
        while (it.hasNext()) {
            ((g) it.next()).updateDiskCacheKey(messageDigest);
        }
    }

    public c(@NonNull Collection<? extends g> collection) {
        if (!collection.isEmpty()) {
            this.f82372b = collection;
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }
}
