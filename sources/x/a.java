package x;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.data.j;
import com.bumptech.glide.load.model.g;

/* JADX INFO: loaded from: classes.dex */
public class a implements com.bumptech.glide.load.model.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Option f83176b = Option.memory("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w.f f83177a;

    public a() {
        this(null);
    }

    public a(@Nullable w.f fVar) {
        this.f83177a = fVar;
    }

    @Override // com.bumptech.glide.load.model.g
    public g.a buildLoadData(@NonNull w.b bVar, int i10, int i11, @NonNull s.d dVar) {
        w.f fVar = this.f83177a;
        if (fVar != null) {
            w.b bVar2 = (w.b) fVar.get(bVar, 0, 0);
            if (bVar2 == null) {
                this.f83177a.put(bVar, 0, 0, bVar);
            } else {
                bVar = bVar2;
            }
        }
        return new g.a(bVar, new j(bVar, ((Integer) dVar.get(f83176b)).intValue()));
    }

    @Override // com.bumptech.glide.load.model.g
    public boolean handles(@NonNull w.b bVar) {
        return true;
    }

    /* JADX INFO: renamed from: x.a$a, reason: collision with other inner class name */
    public static class C1130a implements w.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w.f f83178a = new w.f(500);

        @Override // w.g
        @NonNull
        public com.bumptech.glide.load.model.g build(com.bumptech.glide.load.model.j jVar) {
            return new a(this.f83178a);
        }

        @Override // w.g
        public void teardown() {
        }
    }
}
