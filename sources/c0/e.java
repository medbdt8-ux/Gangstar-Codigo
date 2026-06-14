package c0;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.o;

/* JADX INFO: loaded from: classes.dex */
public class e extends a0.g implements o {
    public e(c cVar) {
        super(cVar);
    }

    @Override // a0.g, com.bumptech.glide.load.engine.s
    @NonNull
    public Class<c> getResourceClass() {
        return c.class;
    }

    @Override // a0.g, com.bumptech.glide.load.engine.s
    public int getSize() {
        return ((c) this.f3238a).getSize();
    }

    @Override // a0.g, com.bumptech.glide.load.engine.o
    public void initialize() {
        ((c) this.f3238a).getFirstFrame().prepareToDraw();
    }

    @Override // a0.g, com.bumptech.glide.load.engine.s
    public void recycle() {
        ((c) this.f3238a).stop();
        ((c) this.f3238a).recycle();
    }
}
