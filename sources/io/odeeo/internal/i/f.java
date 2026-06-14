package io.odeeo.internal.i;

import android.net.Uri;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.media3.extractor.ts.TsExtractor;
import io.odeeo.internal.r.c0;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public final class f implements l {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f72519n = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 14};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f72520o = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f72521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f72522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f72523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f72524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f72525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f72526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f72527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f72528i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f72529j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f72531l;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f72530k = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f72532m = TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicBoolean f72533a = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        @GuardedBy("extensionLoaded")
        public Constructor<? extends h> f72534b;

        @Nullable
        public final Constructor<? extends h> a() {
            synchronized (this.f72533a) {
                if (this.f72533a.get()) {
                    return this.f72534b;
                }
                try {
                    if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                        this.f72534b = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(h.class).getConstructor(Integer.TYPE);
                    }
                } catch (ClassNotFoundException unused) {
                } catch (Exception e10) {
                    throw new RuntimeException("Error instantiating FLAC extension", e10);
                }
                this.f72533a.set(true);
                return this.f72534b;
            }
        }

        @Nullable
        public h getExtractor(int i10) {
            Constructor<? extends h> constructorA = a();
            if (constructorA == null) {
                return null;
            }
            try {
                return constructorA.newInstance(Integer.valueOf(i10));
            } catch (Exception e10) {
                throw new IllegalStateException("Unexpected error creating FLAC extractor", e10);
            }
        }
    }

    public final void a(int i10, List<h> list) {
        switch (i10) {
            case 0:
                list.add(new io.odeeo.internal.r.a());
                break;
            case 1:
                list.add(new io.odeeo.internal.r.c());
                break;
            case 2:
                list.add(new io.odeeo.internal.r.e((this.f72522c ? 2 : 0) | this.f72523d | (this.f72521b ? 1 : 0)));
                break;
            case 3:
                list.add(new io.odeeo.internal.j.a((this.f72522c ? 2 : 0) | this.f72524e | (this.f72521b ? 1 : 0)));
                break;
            case 4:
                h extractor = f72520o.getExtractor(this.f72525f);
                if (extractor == null) {
                    list.add(new io.odeeo.internal.k.b(this.f72525f));
                } else {
                    list.add(extractor);
                }
                break;
            case 5:
                list.add(new io.odeeo.internal.l.b());
                break;
            case 6:
                list.add(new io.odeeo.internal.n.d(this.f72526g));
                break;
            case 7:
                list.add(new io.odeeo.internal.o.d((this.f72522c ? 2 : 0) | this.f72529j | (this.f72521b ? 1 : 0)));
                break;
            case 8:
                list.add(new io.odeeo.internal.p.e(this.f72528i));
                list.add(new io.odeeo.internal.p.g(this.f72527h));
                break;
            case 9:
                list.add(new io.odeeo.internal.q.c());
                break;
            case 10:
                list.add(new io.odeeo.internal.r.w());
                break;
            case 11:
                list.add(new c0(this.f72530k, this.f72531l, this.f72532m));
                break;
            case 12:
                list.add(new io.odeeo.internal.s.a());
                break;
            case 14:
                list.add(new io.odeeo.internal.m.a());
                break;
        }
    }

    @Override // io.odeeo.internal.i.l
    public synchronized h[] createExtractors() {
        return createExtractors(Uri.EMPTY, new HashMap());
    }

    public synchronized f setAdtsExtractorFlags(int i10) {
        this.f72523d = i10;
        return this;
    }

    public synchronized f setAmrExtractorFlags(int i10) {
        this.f72524e = i10;
        return this;
    }

    public synchronized f setConstantBitrateSeekingAlwaysEnabled(boolean z10) {
        this.f72522c = z10;
        return this;
    }

    public synchronized f setConstantBitrateSeekingEnabled(boolean z10) {
        this.f72521b = z10;
        return this;
    }

    public synchronized f setFlacExtractorFlags(int i10) {
        this.f72525f = i10;
        return this;
    }

    public synchronized f setFragmentedMp4ExtractorFlags(int i10) {
        this.f72528i = i10;
        return this;
    }

    public synchronized f setMatroskaExtractorFlags(int i10) {
        this.f72526g = i10;
        return this;
    }

    public synchronized f setMp3ExtractorFlags(int i10) {
        this.f72529j = i10;
        return this;
    }

    public synchronized f setMp4ExtractorFlags(int i10) {
        this.f72527h = i10;
        return this;
    }

    public synchronized f setTsExtractorFlags(int i10) {
        this.f72531l = i10;
        return this;
    }

    public synchronized f setTsExtractorMode(int i10) {
        this.f72530k = i10;
        return this;
    }

    public synchronized f setTsExtractorTimestampSearchBytes(int i10) {
        this.f72532m = i10;
        return this;
    }

    @Override // io.odeeo.internal.i.l
    public synchronized h[] createExtractors(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList(14);
            int iInferFileTypeFromResponseHeaders = io.odeeo.internal.s0.k.inferFileTypeFromResponseHeaders(map);
            if (iInferFileTypeFromResponseHeaders != -1) {
                a(iInferFileTypeFromResponseHeaders, arrayList);
            }
            int iInferFileTypeFromUri = io.odeeo.internal.s0.k.inferFileTypeFromUri(uri);
            if (iInferFileTypeFromUri != -1 && iInferFileTypeFromUri != iInferFileTypeFromResponseHeaders) {
                a(iInferFileTypeFromUri, arrayList);
            }
            for (int i10 : f72519n) {
                if (i10 != iInferFileTypeFromResponseHeaders && i10 != iInferFileTypeFromUri) {
                    a(i10, arrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (h[]) arrayList.toArray(new h[arrayList.size()]);
    }
}
