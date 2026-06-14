package l2;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.extractor.ts.f0;
import com.google.android.exoplayer2.extractor.ts.y;
import com.google.android.exoplayer2.util.FileTypes;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements j {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f79691n = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final a f79692o = new a(new a.InterfaceC1077a() { // from class: l2.b
        @Override // l2.d.a.InterfaceC1077a
        public final Constructor getConstructor() {
            return d.e();
        }
    });

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final a f79693p = new a(new a.InterfaceC1077a() { // from class: l2.c
        @Override // l2.d.a.InterfaceC1077a
        public final Constructor getConstructor() {
            return d.f();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f79694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f79695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f79696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f79697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f79698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f79699g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f79700h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f79701i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f79702j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f79704l;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f79703k = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f79705m = TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC1077a f79706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f79707b = new AtomicBoolean(false);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Constructor f79708c;

        /* JADX INFO: renamed from: l2.d$a$a, reason: collision with other inner class name */
        public interface InterfaceC1077a {
            @Nullable
            Constructor<? extends f> getConstructor() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException;
        }

        public a(InterfaceC1077a interfaceC1077a) {
            this.f79706a = interfaceC1077a;
        }

        private Constructor a() {
            synchronized (this.f79707b) {
                if (this.f79707b.get()) {
                    return this.f79708c;
                }
                try {
                    return this.f79706a.getConstructor();
                } catch (ClassNotFoundException unused) {
                    this.f79707b.set(true);
                    return this.f79708c;
                } catch (Exception e10) {
                    throw new RuntimeException("Error instantiating extension", e10);
                }
            }
        }

        @Nullable
        public f getExtractor(Object... objArr) {
            Constructor constructorA = a();
            if (constructorA == null) {
                return null;
            }
            try {
                return (f) constructorA.newInstance(objArr);
            } catch (Exception e10) {
                throw new IllegalStateException("Unexpected error creating extractor", e10);
            }
        }
    }

    private void d(int i10, List list) {
        switch (i10) {
            case 0:
                list.add(new com.google.android.exoplayer2.extractor.ts.b());
                break;
            case 1:
                list.add(new com.google.android.exoplayer2.extractor.ts.e());
                break;
            case 2:
                list.add(new com.google.android.exoplayer2.extractor.ts.h((this.f79695c ? 2 : 0) | this.f79696d | (this.f79694b ? 1 : 0)));
                break;
            case 3:
                list.add(new m2.b((this.f79695c ? 2 : 0) | this.f79697e | (this.f79694b ? 1 : 0)));
                break;
            case 4:
                f extractor = f79692o.getExtractor(Integer.valueOf(this.f79698f));
                if (extractor == null) {
                    list.add(new n2.d(this.f79698f));
                } else {
                    list.add(extractor);
                }
                break;
            case 5:
                list.add(new com.google.android.exoplayer2.extractor.flv.b());
                break;
            case 6:
                list.add(new com.google.android.exoplayer2.extractor.mkv.e(this.f79699g));
                break;
            case 7:
                list.add(new com.google.android.exoplayer2.extractor.mp3.e((this.f79695c ? 2 : 0) | this.f79702j | (this.f79694b ? 1 : 0)));
                break;
            case 8:
                list.add(new com.google.android.exoplayer2.extractor.mp4.d(this.f79701i));
                list.add(new com.google.android.exoplayer2.extractor.mp4.g(this.f79700h));
                break;
            case 9:
                list.add(new com.google.android.exoplayer2.extractor.ogg.c());
                break;
            case 10:
                list.add(new y());
                break;
            case 11:
                list.add(new f0(this.f79703k, this.f79704l, this.f79705m));
                break;
            case 12:
                list.add(new com.google.android.exoplayer2.extractor.wav.b());
                break;
            case 14:
                list.add(new com.google.android.exoplayer2.extractor.jpeg.a());
                break;
            case 15:
                f extractor2 = f79693p.getExtractor(new Object[0]);
                if (extractor2 != null) {
                    list.add(extractor2);
                }
                break;
            case 16:
                list.add(new com.google.android.exoplayer2.extractor.avi.b());
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor e() {
        if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
            return Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(f.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor f() {
        return Class.forName("com.google.android.exoplayer2.decoder.midi.MidiExtractor").asSubclass(f.class).getConstructor(null);
    }

    @Override // l2.j
    public synchronized f[] createExtractors() {
        return createExtractors(Uri.EMPTY, new HashMap());
    }

    public synchronized d setAdtsExtractorFlags(int i10) {
        this.f79696d = i10;
        return this;
    }

    public synchronized d setAmrExtractorFlags(int i10) {
        this.f79697e = i10;
        return this;
    }

    public synchronized d setConstantBitrateSeekingAlwaysEnabled(boolean z10) {
        this.f79695c = z10;
        return this;
    }

    public synchronized d setConstantBitrateSeekingEnabled(boolean z10) {
        this.f79694b = z10;
        return this;
    }

    public synchronized d setFlacExtractorFlags(int i10) {
        this.f79698f = i10;
        return this;
    }

    public synchronized d setFragmentedMp4ExtractorFlags(int i10) {
        this.f79701i = i10;
        return this;
    }

    public synchronized d setMatroskaExtractorFlags(int i10) {
        this.f79699g = i10;
        return this;
    }

    public synchronized d setMp3ExtractorFlags(int i10) {
        this.f79702j = i10;
        return this;
    }

    public synchronized d setMp4ExtractorFlags(int i10) {
        this.f79700h = i10;
        return this;
    }

    public synchronized d setTsExtractorFlags(int i10) {
        this.f79704l = i10;
        return this;
    }

    public synchronized d setTsExtractorMode(int i10) {
        this.f79703k = i10;
        return this;
    }

    public synchronized d setTsExtractorTimestampSearchBytes(int i10) {
        this.f79705m = i10;
        return this;
    }

    @Override // l2.j
    public synchronized f[] createExtractors(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        try {
            int[] iArr = f79691n;
            arrayList = new ArrayList(iArr.length);
            int iInferFileTypeFromResponseHeaders = FileTypes.inferFileTypeFromResponseHeaders(map);
            if (iInferFileTypeFromResponseHeaders != -1) {
                d(iInferFileTypeFromResponseHeaders, arrayList);
            }
            int iInferFileTypeFromUri = FileTypes.inferFileTypeFromUri(uri);
            if (iInferFileTypeFromUri != -1 && iInferFileTypeFromUri != iInferFileTypeFromResponseHeaders) {
                d(iInferFileTypeFromUri, arrayList);
            }
            for (int i10 : iArr) {
                if (i10 != iInferFileTypeFromResponseHeaders && i10 != iInferFileTypeFromUri) {
                    d(i10, arrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (f[]) arrayList.toArray(new f[arrayList.size()]);
    }
}
