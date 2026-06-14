package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.u;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import com.ironsource.C3411b4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Option f11020f = Option.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.f10538c);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Option f11021g = Option.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Option f11022h = DownsampleStrategy.f10962h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Option f11023i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Option f11024j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Set f11025k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final b f11026l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Set f11027m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Queue f11028n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t.d f11029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DisplayMetrics f11030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t.b f11031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f11032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HardwareConfigState f11033e = HardwareConfigState.getInstance();

    public interface b {
        void onDecodeComplete(t.d dVar, Bitmap bitmap) throws IOException;

        void onObtainBounds();
    }

    static {
        Boolean bool = Boolean.FALSE;
        f11023i = Option.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f11024j = Option.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        f11025k = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f11026l = new a();
        f11027m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        f11028n = Util.createQueue(0);
    }

    public p(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, t.d dVar, t.b bVar) {
        this.f11032d = list;
        this.f11030b = (DisplayMetrics) Preconditions.checkNotNull(displayMetrics);
        this.f11029a = (t.d) Preconditions.checkNotNull(dVar);
        this.f11031c = (t.b) Preconditions.checkNotNull(bVar);
    }

    private static int a(double d10) {
        int i10 = i(d10);
        int iR = r(((double) i10) * d10);
        return r((d10 / ((double) (iR / i10))) * ((double) iR));
    }

    private void b(u uVar, DecodeFormat decodeFormat, boolean z10, boolean z11, BitmapFactory.Options options, int i10, int i11) {
        boolean zHasAlpha;
        if (this.f11033e.g(i10, i11, options, z10, z11)) {
            return;
        }
        if (decodeFormat == DecodeFormat.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = uVar.getImageType().hasAlpha();
        } catch (IOException e10) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + decodeFormat, e10);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    private static void c(ImageHeaderParser.ImageType imageType, u uVar, b bVar, t.d dVar, DownsampleStrategy downsampleStrategy, int i10, int i11, int i12, int i13, int i14, BitmapFactory.Options options) {
        int i15;
        int i16;
        int iFloor;
        int iFloor2;
        if (i11 <= 0 || i12 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Unable to determine dimensions for: " + imageType + " with target [" + i13 + "x" + i14 + C3411b4.j.f36702e);
                return;
            }
            return;
        }
        if (l(i10)) {
            i16 = i11;
            i15 = i12;
        } else {
            i15 = i11;
            i16 = i12;
        }
        float scaleFactor = downsampleStrategy.getScaleFactor(i15, i16, i13, i14);
        if (scaleFactor <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + scaleFactor + " from: " + downsampleStrategy + ", source: [" + i11 + "x" + i12 + "], target: [" + i13 + "x" + i14 + C3411b4.j.f36702e);
        }
        DownsampleStrategy.SampleSizeRounding sampleSizeRounding = downsampleStrategy.getSampleSizeRounding(i15, i16, i13, i14);
        if (sampleSizeRounding == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f10 = i15;
        float f11 = i16;
        int iR = i15 / r(scaleFactor * f10);
        int iR2 = i16 / r(scaleFactor * f11);
        DownsampleStrategy.SampleSizeRounding sampleSizeRounding2 = DownsampleStrategy.SampleSizeRounding.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(sampleSizeRounding == sampleSizeRounding2 ? Math.max(iR, iR2) : Math.min(iR, iR2)));
        if (sampleSizeRounding == sampleSizeRounding2 && iMax < 1.0f / scaleFactor) {
            iMax <<= 1;
        }
        options.inSampleSize = iMax;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            iFloor = (int) Math.ceil(f10 / fMin);
            iFloor2 = (int) Math.ceil(f11 / fMin);
            int i17 = iMax / 8;
            if (i17 > 0) {
                iFloor /= i17;
                iFloor2 /= i17;
            }
        } else if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
            float f12 = iMax;
            iFloor = (int) Math.floor(f10 / f12);
            iFloor2 = (int) Math.floor(f11 / f12);
        } else if (imageType.isWebp()) {
            float f13 = iMax;
            iFloor = Math.round(f10 / f13);
            iFloor2 = Math.round(f11 / f13);
        } else if (i15 % iMax == 0 && i16 % iMax == 0) {
            iFloor = i15 / iMax;
            iFloor2 = i16 / iMax;
        } else {
            int[] iArrJ = j(uVar, options, bVar, dVar);
            iFloor = iArrJ[0];
            iFloor2 = iArrJ[1];
        }
        double scaleFactor2 = downsampleStrategy.getScaleFactor(iFloor, iFloor2, i13, i14);
        options.inTargetDensity = a(scaleFactor2);
        options.inDensity = i(scaleFactor2);
        if (m(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        if (Log.isLoggable("Downsampler", 2)) {
            Log.v("Downsampler", "Calculate scaling, source: [" + i11 + "x" + i12 + "], degreesToRotate: " + i10 + ", target: [" + i13 + "x" + i14 + "], power of two scaled: [" + iFloor + "x" + iFloor2 + "], exact scale factor: " + scaleFactor + ", power of 2 sample size: " + iMax + ", adjusted scale factor: " + scaleFactor2 + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
        }
    }

    private com.bumptech.glide.load.engine.s d(u uVar, int i10, int i11, s.d dVar, b bVar) {
        byte[] bArr = (byte[]) this.f11031c.get(65536, byte[].class);
        BitmapFactory.Options optionsH = h();
        optionsH.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) dVar.get(f11020f);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) dVar.get(f11021g);
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) dVar.get(DownsampleStrategy.f10962h);
        boolean zBooleanValue = ((Boolean) dVar.get(f11023i)).booleanValue();
        Option option = f11024j;
        try {
            return BitmapResource.obtain(e(uVar, optionsH, downsampleStrategy, decodeFormat, preferredColorSpace, dVar.get(option) != null && ((Boolean) dVar.get(option)).booleanValue(), i10, i11, zBooleanValue, bVar), this.f11029a);
        } finally {
            p(optionsH);
            this.f11031c.put(bArr);
        }
    }

    private Bitmap e(u uVar, BitmapFactory.Options options, DownsampleStrategy downsampleStrategy, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z10, int i10, int i11, boolean z11, b bVar) throws IOException {
        int i12;
        int i13;
        String str;
        int i14;
        int iRound;
        int i15;
        int i16;
        long logTime = LogTime.getLogTime();
        int[] iArrJ = j(uVar, options, bVar, this.f11029a);
        int i17 = iArrJ[0];
        int i18 = iArrJ[1];
        String str2 = options.outMimeType;
        boolean z12 = (i17 == -1 || i18 == -1) ? false : z10;
        int imageOrientation = uVar.getImageOrientation();
        int exifOrientationDegrees = TransformationUtils.getExifOrientationDegrees(imageOrientation);
        boolean zIsExifOrientationRequired = TransformationUtils.isExifOrientationRequired(imageOrientation);
        if (i10 == Integer.MIN_VALUE) {
            i12 = i11;
            i13 = l(exifOrientationDegrees) ? i18 : i17;
        } else {
            i12 = i11;
            i13 = i10;
        }
        int i19 = i12 == Integer.MIN_VALUE ? l(exifOrientationDegrees) ? i17 : i18 : i12;
        ImageHeaderParser.ImageType imageType = uVar.getImageType();
        c(imageType, uVar, bVar, this.f11029a, downsampleStrategy, exifOrientationDegrees, i17, i18, i13, i19, options);
        b(uVar, decodeFormat, z12, zIsExifOrientationRequired, options, i13, i19);
        int i20 = Build.VERSION.SDK_INT;
        if (t(imageType)) {
            if (i17 < 0 || i18 < 0 || !z11) {
                float f10 = m(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i21 = options.inSampleSize;
                float f11 = i21;
                int iCeil = (int) Math.ceil(i17 / f11);
                int iCeil2 = (int) Math.ceil(i18 / f11);
                int iRound2 = Math.round(iCeil * f10);
                iRound = Math.round(iCeil2 * f10);
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Calculated target [");
                    sb2.append(iRound2);
                    sb2.append("x");
                    sb2.append(iRound);
                    i15 = iRound2;
                    sb2.append("] for source [");
                    sb2.append(i17);
                    sb2.append("x");
                    sb2.append(i18);
                    sb2.append("], sampleSize: ");
                    sb2.append(i21);
                    sb2.append(", targetDensity: ");
                    sb2.append(options.inTargetDensity);
                    sb2.append(", density: ");
                    sb2.append(options.inDensity);
                    sb2.append(", density multiplier: ");
                    sb2.append(f10);
                    Log.v(str, sb2.toString());
                } else {
                    i15 = iRound2;
                }
                i16 = i15;
            } else {
                str = "Downsampler";
                i16 = i13;
                iRound = i19;
            }
            if (i16 > 0 && iRound > 0) {
                s(options, this.f11029a, i16, iRound);
            }
        } else {
            str = "Downsampler";
        }
        if (preferredColorSpace != null) {
            if (i20 >= 28) {
                options.inPreferredColorSpace = ColorSpace.get((preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && options.outColorSpace != null && options.outColorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            } else if (i20 >= 26) {
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        Bitmap bitmapF = f(uVar, options, bVar, this.f11029a);
        bVar.onDecodeComplete(this.f11029a, bitmapF);
        if (Log.isLoggable(str, 2)) {
            i14 = imageOrientation;
            n(i17, i18, str2, options, bitmapF, i10, i11, logTime);
        } else {
            i14 = imageOrientation;
        }
        if (bitmapF == null) {
            return null;
        }
        bitmapF.setDensity(this.f11030b.densityDpi);
        Bitmap bitmapRotateImageExif = TransformationUtils.rotateImageExif(this.f11029a, bitmapF, i14);
        if (bitmapF.equals(bitmapRotateImageExif)) {
            return bitmapRotateImageExif;
        }
        this.f11029a.put(bitmapF);
        return bitmapRotateImageExif;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.Bitmap f(com.bumptech.glide.load.resource.bitmap.u r5, android.graphics.BitmapFactory.Options r6, com.bumptech.glide.load.resource.bitmap.p.b r7, t.d r8) {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r6.inJustDecodeBounds
            if (r1 != 0) goto Lc
            r7.onObtainBounds()
            r5.stopGrowingBuffers()
        Lc:
            int r1 = r6.outWidth
            int r2 = r6.outHeight
            java.lang.String r3 = r6.outMimeType
            java.util.concurrent.locks.Lock r4 = com.bumptech.glide.load.resource.bitmap.TransformationUtils.getBitmapDrawableLock()
            r4.lock()
            android.graphics.Bitmap r5 = r5.decodeBitmap(r6)     // Catch: java.lang.Throwable -> L25 java.lang.IllegalArgumentException -> L27
            java.util.concurrent.locks.Lock r6 = com.bumptech.glide.load.resource.bitmap.TransformationUtils.getBitmapDrawableLock()
            r6.unlock()
            return r5
        L25:
            r5 = move-exception
            goto L50
        L27:
            r4 = move-exception
            java.io.IOException r1 = o(r4, r1, r2, r3, r6)     // Catch: java.lang.Throwable -> L25
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)     // Catch: java.lang.Throwable -> L25
            if (r2 == 0) goto L38
            java.lang.String r2 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r2, r1)     // Catch: java.lang.Throwable -> L25
        L38:
            android.graphics.Bitmap r0 = r6.inBitmap     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L4f
            r8.put(r0)     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L4e
            r0 = 0
            r6.inBitmap = r0     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L4e
            android.graphics.Bitmap r5 = f(r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L4e
            java.util.concurrent.locks.Lock r6 = com.bumptech.glide.load.resource.bitmap.TransformationUtils.getBitmapDrawableLock()
            r6.unlock()
            return r5
        L4e:
            throw r1     // Catch: java.lang.Throwable -> L25
        L4f:
            throw r1     // Catch: java.lang.Throwable -> L25
        L50:
            java.util.concurrent.locks.Lock r6 = com.bumptech.glide.load.resource.bitmap.TransformationUtils.getBitmapDrawableLock()
            r6.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.p.f(com.bumptech.glide.load.resource.bitmap.u, android.graphics.BitmapFactory$Options, com.bumptech.glide.load.resource.bitmap.p$b, t.d):android.graphics.Bitmap");
    }

    private static String g(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return C3411b4.j.f36700d + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    private static synchronized BitmapFactory.Options h() {
        BitmapFactory.Options options;
        Queue queue = f11028n;
        synchronized (queue) {
            options = (BitmapFactory.Options) queue.poll();
        }
        if (options == null) {
            options = new BitmapFactory.Options();
            q(options);
        }
        return options;
    }

    private static int i(double d10) {
        if (d10 > 1.0d) {
            d10 = 1.0d / d10;
        }
        return (int) Math.round(d10 * 2.147483647E9d);
    }

    private static int[] j(u uVar, BitmapFactory.Options options, b bVar, t.d dVar) {
        options.inJustDecodeBounds = true;
        f(uVar, options, bVar, dVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    private static String k(BitmapFactory.Options options) {
        return g(options.inBitmap);
    }

    private static boolean l(int i10) {
        return i10 == 90 || i10 == 270;
    }

    private static boolean m(BitmapFactory.Options options) {
        int i10;
        int i11 = options.inTargetDensity;
        return i11 > 0 && (i10 = options.inDensity) > 0 && i11 != i10;
    }

    private static void n(int i10, int i11, String str, BitmapFactory.Options options, Bitmap bitmap, int i12, int i13, long j10) {
        Log.v("Downsampler", "Decoded " + g(bitmap) + " from [" + i10 + "x" + i11 + "] " + str + " with inBitmap " + k(options) + " for [" + i12 + "x" + i13 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + LogTime.getElapsedMillis(j10));
    }

    private static IOException o(IllegalArgumentException illegalArgumentException, int i10, int i11, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i10 + ", outHeight: " + i11 + ", outMimeType: " + str + ", inBitmap: " + k(options), illegalArgumentException);
    }

    private static void p(BitmapFactory.Options options) {
        q(options);
        Queue queue = f11028n;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    private static void q(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    private static int r(double d10) {
        return (int) (d10 + 0.5d);
    }

    private static void s(BitmapFactory.Options options, t.d dVar, int i10, int i11) {
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT < 26) {
            config = null;
        } else if (options.inPreferredConfig == Bitmap.Config.HARDWARE) {
            return;
        } else {
            config = options.outConfig;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = dVar.getDirty(i10, i11, config);
    }

    private boolean t(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    public com.bumptech.glide.load.engine.s decode(InputStream inputStream, int i10, int i11, s.d dVar) throws IOException {
        return decode(inputStream, i10, i11, dVar, f11026l);
    }

    public boolean handles(InputStream inputStream) {
        return true;
    }

    public com.bumptech.glide.load.engine.s decode(ByteBuffer byteBuffer, int i10, int i11, s.d dVar) throws IOException {
        return d(new u.a(byteBuffer, this.f11032d, this.f11031c), i10, i11, dVar, f11026l);
    }

    public boolean handles(ByteBuffer byteBuffer) {
        return true;
    }

    public com.bumptech.glide.load.engine.s decode(InputStream inputStream, int i10, int i11, s.d dVar, b bVar) throws IOException {
        return d(new u.b(inputStream, this.f11032d, this.f11031c), i10, i11, dVar, bVar);
    }

    public boolean handles(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.isSupported();
    }

    @RequiresApi(21)
    public com.bumptech.glide.load.engine.s decode(ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, s.d dVar) throws IOException {
        return d(new u.c(parcelFileDescriptor, this.f11032d, this.f11031c), i10, i11, dVar, f11026l);
    }

    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.p.b
        public void onObtainBounds() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.p.b
        public void onDecodeComplete(t.d dVar, Bitmap bitmap) {
        }
    }
}
