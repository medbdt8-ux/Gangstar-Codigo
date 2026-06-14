package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f10740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f10741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0.e f10742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Pools.Pool f10743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f10744e;

    interface a {
        @NonNull
        s onResourceDecoded(@NonNull s sVar);
    }

    public g(Class<Object> cls, Class<Object> cls2, Class<Object> cls3, List<? extends s.e> list, d0.e eVar, Pools.Pool<List<Throwable>> pool) {
        this.f10740a = cls;
        this.f10741b = list;
        this.f10742c = eVar;
        this.f10743d = pool;
        this.f10744e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private s a(com.bumptech.glide.load.data.e eVar, int i10, int i11, s.d dVar) {
        List list = (List) Preconditions.checkNotNull(this.f10743d.acquire());
        try {
            return b(eVar, i10, i11, dVar, list);
        } finally {
            this.f10743d.release(list);
        }
    }

    private s b(com.bumptech.glide.load.data.e eVar, int i10, int i11, s.d dVar, List list) throws GlideException {
        int size = this.f10741b.size();
        s sVarDecode = null;
        for (int i12 = 0; i12 < size; i12++) {
            s.e eVar2 = (s.e) this.f10741b.get(i12);
            try {
                if (eVar2.handles(eVar.rewindAndGet(), dVar)) {
                    sVarDecode = eVar2.decode(eVar.rewindAndGet(), i10, i11, dVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e10) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + eVar2, e10);
                }
                list.add(e10);
            }
            if (sVarDecode != null) {
                break;
            }
        }
        if (sVarDecode != null) {
            return sVarDecode;
        }
        throw new GlideException(this.f10744e, new ArrayList(list));
    }

    public s decode(com.bumptech.glide.load.data.e eVar, int i10, int i11, @NonNull s.d dVar, a aVar) throws GlideException {
        return this.f10742c.transcode(aVar.onResourceDecoded(a(eVar, i10, i11, dVar)), dVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f10740a + ", decoders=" + this.f10741b + ", transcoder=" + this.f10742c + '}';
    }
}
