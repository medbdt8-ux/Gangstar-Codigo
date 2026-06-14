package y;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public class j implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Object f83289a;

    public j(@NonNull Object obj) {
        this.f83289a = Preconditions.checkNotNull(obj);
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final Object get() {
        return this.f83289a;
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public Class<Object> getResourceClass() {
        return this.f83289a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.s
    public final int getSize() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.s
    public void recycle() {
    }
}
