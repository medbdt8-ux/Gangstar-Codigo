package coil.decode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import androidx.media3.common.MimeTypes;
import coil.ImageLoader;
import coil.decode.ImageSource;
import coil.decode.d;
import coil.fetch.SourceResult;
import coil.request.Options;
import coil.size.Size;
import coil.size.Sizes;
import coil.util.Bitmaps;
import coil.util.Utils;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.ranges.m;
import kotlinx.coroutines.sync.SemaphoreKt;
import okio.Buffer;
import okio.Okio;
import okio.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class BitmapFactoryDecoder implements d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f5445e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageSource f5446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Options f5447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlinx.coroutines.sync.e f5448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ExifOrientationPolicy f5449d;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    private static final class b extends okio.j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Exception f5450b;

        public b(@NotNull z zVar) {
            super(zVar);
        }

        @Nullable
        public final Exception getException() {
            return this.f5450b;
        }

        @Override // okio.j, okio.z
        public long read(@NotNull Buffer buffer, long j10) throws Exception {
            try {
                return super.read(buffer, j10);
            } catch (Exception e10) {
                this.f5450b = e10;
                throw e10;
            }
        }
    }

    /* JADX INFO: renamed from: coil.decode.BitmapFactoryDecoder$decode$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "coil.decode.BitmapFactoryDecoder", f = "BitmapFactoryDecoder.kt", i = {0, 0, 1}, l = {232, 46}, m = "decode", n = {"this", "$this$withPermit$iv", "$this$withPermit$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BitmapFactoryDecoder.this.decode(this);
        }
    }

    public BitmapFactoryDecoder(@NotNull ImageSource imageSource, @NotNull Options options, @NotNull kotlinx.coroutines.sync.e eVar, @NotNull ExifOrientationPolicy exifOrientationPolicy) {
        this.f5446a = imageSource;
        this.f5447b = options;
        this.f5448c = eVar;
        this.f5449d = exifOrientationPolicy;
    }

    private final void a(BitmapFactory.Options options, e eVar) {
        Bitmap.Config config = this.f5447b.getConfig();
        if (eVar.isFlipped() || ExifUtilsKt.isRotated(eVar)) {
            config = Bitmaps.toSoftware(config);
        }
        if (this.f5447b.getAllowRgb565() && config == Bitmap.Config.ARGB_8888 && Intrinsics.areEqual(options.outMimeType, MimeTypes.IMAGE_JPEG)) {
            config = Bitmap.Config.RGB_565;
        }
        if (Build.VERSION.SDK_INT >= 26 && options.outConfig == Bitmap.Config.RGBA_F16 && config != Bitmap.Config.HARDWARE) {
            config = Bitmap.Config.RGBA_F16;
        }
        options.inPreferredConfig = config;
    }

    private final void b(BitmapFactory.Options options, e eVar) {
        ImageSource.a metadata = this.f5446a.getMetadata();
        if ((metadata instanceof i) && Sizes.isOriginal(this.f5447b.getSize())) {
            options.inSampleSize = 1;
            options.inScaled = true;
            options.inDensity = ((i) metadata).getDensity();
            options.inTargetDensity = this.f5447b.getContext().getResources().getDisplayMetrics().densityDpi;
            return;
        }
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            options.inSampleSize = 1;
            options.inScaled = false;
            return;
        }
        int i10 = ExifUtilsKt.isSwapped(eVar) ? options.outHeight : options.outWidth;
        int i11 = ExifUtilsKt.isSwapped(eVar) ? options.outWidth : options.outHeight;
        Size size = this.f5447b.getSize();
        int px = Sizes.isOriginal(size) ? i10 : Utils.toPx(size.getWidth(), this.f5447b.getScale());
        Size size2 = this.f5447b.getSize();
        int px2 = Sizes.isOriginal(size2) ? i11 : Utils.toPx(size2.getHeight(), this.f5447b.getScale());
        int iCalculateInSampleSize = DecodeUtils.calculateInSampleSize(i10, i11, px, px2, this.f5447b.getScale());
        options.inSampleSize = iCalculateInSampleSize;
        double dComputeSizeMultiplier = DecodeUtils.computeSizeMultiplier(((double) i10) / ((double) iCalculateInSampleSize), ((double) i11) / ((double) iCalculateInSampleSize), px, px2, this.f5447b.getScale());
        if (this.f5447b.getAllowInexactSize()) {
            dComputeSizeMultiplier = m.coerceAtMost(dComputeSizeMultiplier, 1.0d);
        }
        boolean z10 = dComputeSizeMultiplier == 1.0d;
        options.inScaled = !z10;
        if (z10) {
            return;
        }
        if (dComputeSizeMultiplier > 1.0d) {
            options.inDensity = kotlin.math.b.roundToInt(((double) Integer.MAX_VALUE) / dComputeSizeMultiplier);
            options.inTargetDensity = Integer.MAX_VALUE;
        } else {
            options.inDensity = Integer.MAX_VALUE;
            options.inTargetDensity = kotlin.math.b.roundToInt(((double) Integer.MAX_VALUE) * dComputeSizeMultiplier);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DecodeResult c(BitmapFactory.Options options) throws Exception {
        b bVar = new b(this.f5446a.source());
        okio.e eVarBuffer = Okio.buffer(bVar);
        boolean z10 = true;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(eVarBuffer.peek().inputStream(), null, options);
        Exception exception = bVar.getException();
        if (exception != null) {
            throw exception;
        }
        options.inJustDecodeBounds = false;
        g gVar = g.f5473a;
        e exifData = gVar.getExifData(options.outMimeType, eVarBuffer, this.f5449d);
        Exception exception2 = bVar.getException();
        if (exception2 != null) {
            throw exception2;
        }
        options.inMutable = false;
        if (Build.VERSION.SDK_INT >= 26 && this.f5447b.getColorSpace() != null) {
            options.inPreferredColorSpace = this.f5447b.getColorSpace();
        }
        options.inPremultiplied = this.f5447b.getPremultipliedAlpha();
        a(options, exifData);
        b(options, exifData);
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(eVarBuffer.inputStream(), null, options);
            CloseableKt.closeFinally(eVarBuffer, null);
            Exception exception3 = bVar.getException();
            if (exception3 != null) {
                throw exception3;
            }
            if (bitmapDecodeStream == null) {
                throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
            }
            bitmapDecodeStream.setDensity(this.f5447b.getContext().getResources().getDisplayMetrics().densityDpi);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f5447b.getContext().getResources(), gVar.reverseTransformations(bitmapDecodeStream, exifData));
            if (options.inSampleSize <= 1 && !options.inScaled) {
                z10 = false;
            }
            return new DecodeResult(bitmapDrawable, z10);
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // coil.decode.d
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object decode(@org.jetbrains.annotations.NotNull jc.c<? super coil.decode.DecodeResult> r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof coil.decode.BitmapFactoryDecoder.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            coil.decode.BitmapFactoryDecoder$decode$1 r0 = (coil.decode.BitmapFactoryDecoder.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            coil.decode.BitmapFactoryDecoder$decode$1 r0 = new coil.decode.BitmapFactoryDecoder$decode$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L47
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.e r0 = (kotlinx.coroutines.sync.e) r0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L30
            goto L70
        L30:
            r8 = move-exception
            goto L7a
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3a:
            java.lang.Object r2 = r0.L$1
            kotlinx.coroutines.sync.e r2 = (kotlinx.coroutines.sync.e) r2
            java.lang.Object r5 = r0.L$0
            coil.decode.BitmapFactoryDecoder r5 = (coil.decode.BitmapFactoryDecoder) r5
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r2
            goto L5a
        L47:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.sync.e r8 = r7.f5448c
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r2 = r8.acquire(r0)
            if (r2 != r1) goto L59
            return r1
        L59:
            r5 = r7
        L5a:
            coil.decode.BitmapFactoryDecoder$decode$2$1 r2 = new coil.decode.BitmapFactoryDecoder$decode$2$1     // Catch: java.lang.Throwable -> L76
            r2.<init>()     // Catch: java.lang.Throwable -> L76
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L76
            r5 = 0
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L76
            r0.label = r3     // Catch: java.lang.Throwable -> L76
            java.lang.Object r0 = kotlinx.coroutines.InterruptibleKt.runInterruptible$default(r5, r2, r0, r4, r5)     // Catch: java.lang.Throwable -> L76
            if (r0 != r1) goto L6d
            return r1
        L6d:
            r6 = r0
            r0 = r8
            r8 = r6
        L70:
            coil.decode.DecodeResult r8 = (coil.decode.DecodeResult) r8     // Catch: java.lang.Throwable -> L30
            r0.release()
            return r8
        L76:
            r0 = move-exception
            r6 = r0
            r0 = r8
            r8 = r6
        L7a:
            r0.release()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.decode.BitmapFactoryDecoder.decode(jc.c):java.lang.Object");
    }

    public static final class c implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ExifOrientationPolicy f5451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final kotlinx.coroutines.sync.e f5452b;

        public c(int i10, @NotNull ExifOrientationPolicy exifOrientationPolicy) {
            this.f5451a = exifOrientationPolicy;
            this.f5452b = SemaphoreKt.Semaphore$default(i10, 0, 2, null);
        }

        @Override // coil.decode.d.a
        @NotNull
        public d create(@NotNull SourceResult sourceResult, @NotNull Options options, @NotNull ImageLoader imageLoader) {
            return new BitmapFactoryDecoder(sourceResult.getSource(), options, this.f5452b, this.f5451a);
        }

        public boolean equals(@Nullable Object obj) {
            return obj instanceof c;
        }

        public int hashCode() {
            return c.class.hashCode();
        }

        public /* synthetic */ c(int i10, ExifOrientationPolicy exifOrientationPolicy, int i11, l lVar) {
            this((i11 & 1) != 0 ? 4 : i10, (i11 & 2) != 0 ? ExifOrientationPolicy.RESPECT_PERFORMANCE : exifOrientationPolicy);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c() {
            this(0, null, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ c(int i10) {
            this(i10, null, 2, 0 == true ? 1 : 0);
        }

        public /* synthetic */ c(int i10, int i11, l lVar) {
            this((i11 & 1) != 0 ? 4 : i10);
        }
    }

    public /* synthetic */ BitmapFactoryDecoder(ImageSource imageSource, Options options, kotlinx.coroutines.sync.e eVar, ExifOrientationPolicy exifOrientationPolicy, int i10, l lVar) {
        this(imageSource, options, (i10 & 4) != 0 ? SemaphoreKt.Semaphore$default(Integer.MAX_VALUE, 0, 2, null) : eVar, (i10 & 8) != 0 ? ExifOrientationPolicy.RESPECT_PERFORMANCE : exifOrientationPolicy);
    }

    public /* synthetic */ BitmapFactoryDecoder(ImageSource imageSource, Options options) {
        this(imageSource, options, null, null, 12, null);
    }

    public /* synthetic */ BitmapFactoryDecoder(ImageSource imageSource, Options options, kotlinx.coroutines.sync.e eVar, int i10, l lVar) {
        this(imageSource, options, (i10 & 4) != 0 ? SemaphoreKt.Semaphore$default(Integer.MAX_VALUE, 0, 2, null) : eVar);
    }

    public /* synthetic */ BitmapFactoryDecoder(ImageSource imageSource, Options options, kotlinx.coroutines.sync.e eVar) {
        this(imageSource, options, eVar, null, 8, null);
    }
}
