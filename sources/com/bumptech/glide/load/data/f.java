package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.e;
import com.bumptech.glide.util.Preconditions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e.a f10572b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f10573a = new HashMap();

    class a implements e.a {
        a() {
        }

        @Override // com.bumptech.glide.load.data.e.a
        @NonNull
        public e build(@NonNull Object obj) {
            return new b(obj);
        }

        @Override // com.bumptech.glide.load.data.e.a
        @NonNull
        public Class<Object> getDataClass() {
            throw new UnsupportedOperationException("Not implemented");
        }
    }

    private static final class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f10574a;

        b(Object obj) {
            this.f10574a = obj;
        }

        @Override // com.bumptech.glide.load.data.e
        public void cleanup() {
        }

        @Override // com.bumptech.glide.load.data.e
        @NonNull
        public Object rewindAndGet() {
            return this.f10574a;
        }
    }

    @NonNull
    public synchronized <T> e build(@NonNull T t10) {
        e.a aVar;
        try {
            Preconditions.checkNotNull(t10);
            aVar = (e.a) this.f10573a.get(t10.getClass());
            if (aVar == null) {
                Iterator it = this.f10573a.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    e.a aVar2 = (e.a) it.next();
                    if (aVar2.getDataClass().isAssignableFrom(t10.getClass())) {
                        aVar = aVar2;
                        break;
                    }
                }
            }
            if (aVar == null) {
                aVar = f10572b;
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVar.build(t10);
    }

    public synchronized void register(@NonNull e.a aVar) {
        this.f10573a.put(aVar.getDataClass(), aVar);
    }
}
