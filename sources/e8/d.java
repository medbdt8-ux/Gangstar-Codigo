package e8;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.extractor.ts.TsExtractor;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.FileTypes;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.extractor.mkv.MatroskaExtractor;
import io.bidmachine.media3.extractor.mp4.FragmentedMp4Extractor;
import io.bidmachine.media3.extractor.mp4.Mp4Extractor;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import io.bidmachine.media3.extractor.ts.z;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements i {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int[] f54588s = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final a f54589t = new a(new a.InterfaceC0769a() { // from class: e8.b
        @Override // e8.d.a.InterfaceC0769a
        public final Constructor getConstructor() {
            return d.e();
        }
    });

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final a f54590u = new a(new a.InterfaceC0769a() { // from class: e8.c
        @Override // e8.d.a.InterfaceC0769a
        public final Constructor getConstructor() {
            return d.f();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f54591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f54592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f54593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f54594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f54595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f54596g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f54597h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f54598i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f54599j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f54601l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ImmutableList f54602m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f54606q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f54607r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f54600k = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f54603n = TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private SubtitleParser.a f54605p = new io.bidmachine.media3.extractor.text.a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f54604o = true;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0769a f54608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f54609b = new AtomicBoolean(false);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Constructor f54610c;

        /* JADX INFO: renamed from: e8.d$a$a, reason: collision with other inner class name */
        public interface InterfaceC0769a {
            @Nullable
            Constructor<? extends e> getConstructor() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException;
        }

        public a(InterfaceC0769a interfaceC0769a) {
            this.f54608a = interfaceC0769a;
        }

        private Constructor a() {
            synchronized (this.f54609b) {
                if (this.f54609b.get()) {
                    return this.f54610c;
                }
                try {
                    return this.f54608a.getConstructor();
                } catch (ClassNotFoundException unused) {
                    this.f54609b.set(true);
                    return this.f54610c;
                } catch (Exception e10) {
                    throw new RuntimeException("Error instantiating extension", e10);
                }
            }
        }

        @Nullable
        public e getExtractor(Object... objArr) {
            Constructor constructorA = a();
            if (constructorA == null) {
                return null;
            }
            try {
                return (e) constructorA.newInstance(objArr);
            } catch (Exception e10) {
                throw new IllegalStateException("Unexpected error creating extractor", e10);
            }
        }
    }

    private void d(int i10, List list) {
        switch (i10) {
            case 0:
                list.add(new io.bidmachine.media3.extractor.ts.b());
                break;
            case 1:
                list.add(new io.bidmachine.media3.extractor.ts.e());
                break;
            case 2:
                list.add(new io.bidmachine.media3.extractor.ts.h((this.f54592c ? 2 : 0) | this.f54593d | (this.f54591b ? 1 : 0)));
                break;
            case 3:
                list.add(new f8.b((this.f54592c ? 2 : 0) | this.f54594e | (this.f54591b ? 1 : 0)));
                break;
            case 4:
                e extractor = f54589t.getExtractor(Integer.valueOf(this.f54595f));
                if (extractor == null) {
                    list.add(new i8.d(this.f54595f));
                } else {
                    list.add(extractor);
                }
                break;
            case 5:
                list.add(new io.bidmachine.media3.extractor.flv.b());
                break;
            case 6:
                list.add(new MatroskaExtractor(this.f54605p, (this.f54604o ? 0 : 2) | this.f54596g));
                break;
            case 7:
                list.add(new io.bidmachine.media3.extractor.mp3.e((this.f54592c ? 2 : 0) | this.f54599j | (this.f54591b ? 1 : 0)));
                break;
            case 8:
                list.add(new FragmentedMp4Extractor(this.f54605p, this.f54598i | FragmentedMp4Extractor.codecsToParseWithinGopSampleDependenciesAsFlags(this.f54606q) | (this.f54604o ? 0 : 32)));
                list.add(new Mp4Extractor(this.f54605p, (this.f54604o ? 0 : 16) | this.f54597h | Mp4Extractor.codecsToParseWithinGopSampleDependenciesAsFlags(this.f54606q)));
                break;
            case 9:
                list.add(new io.bidmachine.media3.extractor.ogg.c());
                break;
            case 10:
                list.add(new z());
                break;
            case 11:
                if (this.f54602m == null) {
                    this.f54602m = ImmutableList.of();
                }
                list.add(new io.bidmachine.media3.extractor.ts.TsExtractor(this.f54600k, !this.f54604o ? 1 : 0, this.f54605p, new TimestampAdjuster(0L), new io.bidmachine.media3.extractor.ts.i(this.f54601l, this.f54602m), this.f54603n));
                break;
            case 12:
                list.add(new io.bidmachine.media3.extractor.wav.b());
                break;
            case 14:
                list.add(new io.bidmachine.media3.extractor.jpeg.a(this.f54607r));
                break;
            case 15:
                e extractor2 = f54590u.getExtractor(new Object[0]);
                if (extractor2 != null) {
                    list.add(extractor2);
                }
                break;
            case 16:
                list.add(new io.bidmachine.media3.extractor.avi.b(!this.f54604o ? 1 : 0, this.f54605p));
                break;
            case 17:
                list.add(new u8.a());
                break;
            case 18:
                list.add(new a9.a());
                break;
            case 19:
                list.add(new h8.a());
                break;
            case 20:
                int i11 = this.f54597h;
                if ((i11 & 2) == 0 && (i11 & 4) == 0) {
                    list.add(new k8.a());
                    break;
                }
                break;
            case 21:
                list.add(new g8.a());
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor e() {
        if (Boolean.TRUE.equals(Class.forName("io.bidmachine.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
            return Class.forName("io.bidmachine.media3.decoder.flac.FlacExtractor").asSubclass(e.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor f() {
        return Class.forName("io.bidmachine.media3.decoder.midi.MidiExtractor").asSubclass(e.class).getConstructor(null);
    }

    @Override // e8.i
    public synchronized e[] createExtractors() {
        return createExtractors(Uri.EMPTY, new HashMap());
    }

    public synchronized d setAdtsExtractorFlags(int i10) {
        this.f54593d = i10;
        return this;
    }

    public synchronized d setAmrExtractorFlags(int i10) {
        this.f54594e = i10;
        return this;
    }

    public synchronized d setConstantBitrateSeekingAlwaysEnabled(boolean z10) {
        this.f54592c = z10;
        return this;
    }

    public synchronized d setConstantBitrateSeekingEnabled(boolean z10) {
        this.f54591b = z10;
        return this;
    }

    public synchronized d setFlacExtractorFlags(int i10) {
        this.f54595f = i10;
        return this;
    }

    public synchronized d setFragmentedMp4ExtractorFlags(int i10) {
        this.f54598i = i10;
        return this;
    }

    public synchronized d setJpegExtractorFlags(int i10) {
        this.f54607r = i10;
        return this;
    }

    public synchronized d setMatroskaExtractorFlags(int i10) {
        this.f54596g = i10;
        return this;
    }

    public synchronized d setMp3ExtractorFlags(int i10) {
        this.f54599j = i10;
        return this;
    }

    public synchronized d setMp4ExtractorFlags(int i10) {
        this.f54597h = i10;
        return this;
    }

    @Deprecated
    public synchronized d setTextTrackTranscodingEnabled(boolean z10) {
        return experimentalSetTextTrackTranscodingEnabled(z10);
    }

    public synchronized d setTsExtractorFlags(int i10) {
        this.f54601l = i10;
        return this;
    }

    public synchronized d setTsExtractorMode(int i10) {
        this.f54600k = i10;
        return this;
    }

    public synchronized d setTsExtractorTimestampSearchBytes(int i10) {
        this.f54603n = i10;
        return this;
    }

    public synchronized d setTsSubtitleFormats(List<Format> list) {
        this.f54602m = ImmutableList.copyOf((Collection) list);
        return this;
    }

    @Override // e8.i
    public synchronized e[] createExtractors(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        try {
            int[] iArr = f54588s;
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
        return (e[]) arrayList.toArray(new e[arrayList.size()]);
    }

    @Override // e8.i
    public synchronized d experimentalSetCodecsToParseWithinGopSampleDependencies(int i10) {
        this.f54606q = i10;
        return this;
    }

    @Override // e8.i
    @Deprecated
    public synchronized d experimentalSetTextTrackTranscodingEnabled(boolean z10) {
        this.f54604o = z10;
        return this;
    }

    @Override // e8.i
    public synchronized d setSubtitleParserFactory(SubtitleParser.a aVar) {
        this.f54605p = aVar;
        return this;
    }
}
