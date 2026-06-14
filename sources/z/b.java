package z;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public class b implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f83459a;

    public b(byte[] bArr) {
        this.f83459a = (byte[]) Preconditions.checkNotNull(bArr);
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public Class<byte[]> getResourceClass() {
        return byte[].class;
    }

    @Override // com.bumptech.glide.load.engine.s
    public int getSize() {
        return this.f83459a.length;
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public byte[] get() {
        return this.f83459a;
    }

    @Override // com.bumptech.glide.load.engine.s
    public void recycle() {
    }
}
