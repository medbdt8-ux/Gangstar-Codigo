package f0;

import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.bumptech.glide.load.engine.g;
import com.bumptech.glide.load.engine.q;
import com.bumptech.glide.load.resource.transcode.UnitTranscoder;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final q f54665c = new q(Object.class, Object.class, Object.class, Collections.singletonList(new g(Object.class, Object.class, Object.class, Collections.emptyList(), new UnitTranscoder(), null)), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayMap f54666a = new ArrayMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference f54667b = new AtomicReference();

    private j0.d a(Class cls, Class cls2, Class cls3) {
        j0.d dVar = (j0.d) this.f54667b.getAndSet(null);
        if (dVar == null) {
            dVar = new j0.d();
        }
        dVar.set(cls, cls2, cls3);
        return dVar;
    }

    @Nullable
    public <Data, TResource, Transcode> q get(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        q qVar;
        j0.d dVarA = a(cls, cls2, cls3);
        synchronized (this.f54666a) {
            qVar = (q) this.f54666a.get(dVarA);
        }
        this.f54667b.set(dVarA);
        return qVar;
    }

    public boolean isEmptyLoadPath(@Nullable q qVar) {
        return f54665c.equals(qVar);
    }

    public void put(Class<?> cls, Class<?> cls2, Class<?> cls3, @Nullable q qVar) {
        synchronized (this.f54666a) {
            ArrayMap arrayMap = this.f54666a;
            j0.d dVar = new j0.d(cls, cls2, cls3);
            if (qVar == null) {
                qVar = f54665c;
            }
            arrayMap.put(dVar, qVar);
        }
    }
}
