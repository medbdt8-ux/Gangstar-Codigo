package x;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.model.g;
import com.bumptech.glide.load.model.j;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class g implements com.bumptech.glide.load.model.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.model.g f83200a;

    public g(com.bumptech.glide.load.model.g gVar) {
        this.f83200a = gVar;
    }

    @Override // com.bumptech.glide.load.model.g
    public g.a buildLoadData(@NonNull URL url, int i10, int i11, @NonNull s.d dVar) {
        return this.f83200a.buildLoadData(new w.b(url), i10, i11, dVar);
    }

    @Override // com.bumptech.glide.load.model.g
    public boolean handles(@NonNull URL url) {
        return true;
    }

    public static class a implements w.g {
        @Override // w.g
        @NonNull
        public com.bumptech.glide.load.model.g build(j jVar) {
            return new g(jVar.build(w.b.class, InputStream.class));
        }

        @Override // w.g
        public void teardown() {
        }
    }
}
