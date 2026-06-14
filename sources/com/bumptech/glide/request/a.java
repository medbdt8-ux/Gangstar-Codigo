package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.bitmap.j;
import com.bumptech.glide.load.resource.bitmap.k;
import com.bumptech.glide.load.resource.bitmap.l;
import com.bumptech.glide.load.resource.bitmap.p;
import com.bumptech.glide.load.resource.bitmap.r;
import com.bumptech.glide.load.resource.bitmap.t;
import com.bumptech.glide.signature.EmptySignature;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import com.google.android.material.color.utilities.Contrast;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Cloneable {
    private boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11163a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f11167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11168g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Drawable f11169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11170i;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f11175n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Drawable f11177p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f11178q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f11182u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Resources.Theme f11183v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f11184w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f11185x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f11186y;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f11164b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.load.engine.h f11165c = com.bumptech.glide.load.engine.h.f10749e;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Priority f11166e = Priority.NORMAL;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f11171j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f11172k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f11173l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private s.b f11174m = EmptySignature.obtain();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f11176o = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private s.d f11179r = new s.d();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Map f11180s = new j0.a();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Class f11181t = Object.class;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f11187z = true;

    private boolean c(int i10) {
        return d(this.f11163a, i10);
    }

    private static boolean d(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    private a e(DownsampleStrategy downsampleStrategy, s.g gVar) {
        return i(downsampleStrategy, gVar, false);
    }

    private a h(DownsampleStrategy downsampleStrategy, s.g gVar) {
        return i(downsampleStrategy, gVar, true);
    }

    private a i(DownsampleStrategy downsampleStrategy, s.g gVar, boolean z10) {
        a aVarL = z10 ? l(downsampleStrategy, gVar) : f(downsampleStrategy, gVar);
        aVarL.f11187z = true;
        return aVarL;
    }

    private a j() {
        return this;
    }

    protected final boolean a() {
        return this.f11184w;
    }

    @NonNull
    @CheckResult
    public a apply(@NonNull a aVar) {
        if (this.f11184w) {
            return mo4612clone().apply(aVar);
        }
        if (d(aVar.f11163a, 2)) {
            this.f11164b = aVar.f11164b;
        }
        if (d(aVar.f11163a, 262144)) {
            this.f11185x = aVar.f11185x;
        }
        if (d(aVar.f11163a, 1048576)) {
            this.A = aVar.A;
        }
        if (d(aVar.f11163a, 4)) {
            this.f11165c = aVar.f11165c;
        }
        if (d(aVar.f11163a, 8)) {
            this.f11166e = aVar.f11166e;
        }
        if (d(aVar.f11163a, 16)) {
            this.f11167f = aVar.f11167f;
            this.f11168g = 0;
            this.f11163a &= -33;
        }
        if (d(aVar.f11163a, 32)) {
            this.f11168g = aVar.f11168g;
            this.f11167f = null;
            this.f11163a &= -17;
        }
        if (d(aVar.f11163a, 64)) {
            this.f11169h = aVar.f11169h;
            this.f11170i = 0;
            this.f11163a &= -129;
        }
        if (d(aVar.f11163a, 128)) {
            this.f11170i = aVar.f11170i;
            this.f11169h = null;
            this.f11163a &= -65;
        }
        if (d(aVar.f11163a, 256)) {
            this.f11171j = aVar.f11171j;
        }
        if (d(aVar.f11163a, 512)) {
            this.f11173l = aVar.f11173l;
            this.f11172k = aVar.f11172k;
        }
        if (d(aVar.f11163a, 1024)) {
            this.f11174m = aVar.f11174m;
        }
        if (d(aVar.f11163a, 4096)) {
            this.f11181t = aVar.f11181t;
        }
        if (d(aVar.f11163a, 8192)) {
            this.f11177p = aVar.f11177p;
            this.f11178q = 0;
            this.f11163a &= -16385;
        }
        if (d(aVar.f11163a, 16384)) {
            this.f11178q = aVar.f11178q;
            this.f11177p = null;
            this.f11163a &= -8193;
        }
        if (d(aVar.f11163a, 32768)) {
            this.f11183v = aVar.f11183v;
        }
        if (d(aVar.f11163a, 65536)) {
            this.f11176o = aVar.f11176o;
        }
        if (d(aVar.f11163a, 131072)) {
            this.f11175n = aVar.f11175n;
        }
        if (d(aVar.f11163a, 2048)) {
            this.f11180s.putAll(aVar.f11180s);
            this.f11187z = aVar.f11187z;
        }
        if (d(aVar.f11163a, 524288)) {
            this.f11186y = aVar.f11186y;
        }
        if (!this.f11176o) {
            this.f11180s.clear();
            int i10 = this.f11163a;
            this.f11175n = false;
            this.f11163a = i10 & (-133121);
            this.f11187z = true;
        }
        this.f11163a |= aVar.f11163a;
        this.f11179r.putAll(aVar.f11179r);
        return k();
    }

    @NonNull
    public a autoClone() {
        if (this.f11182u && !this.f11184w) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f11184w = true;
        return lock();
    }

    boolean b() {
        return this.f11187z;
    }

    @NonNull
    @CheckResult
    public a centerCrop() {
        return l(DownsampleStrategy.f10959e, new j());
    }

    @NonNull
    @CheckResult
    public a centerInside() {
        return h(DownsampleStrategy.f10958d, new k());
    }

    @NonNull
    @CheckResult
    public a circleCrop() {
        return l(DownsampleStrategy.f10958d, new l());
    }

    @NonNull
    @CheckResult
    public a decode(@NonNull Class<?> cls) {
        if (this.f11184w) {
            return mo4612clone().decode(cls);
        }
        this.f11181t = (Class) Preconditions.checkNotNull(cls);
        this.f11163a |= 4096;
        return k();
    }

    @NonNull
    @CheckResult
    public a disallowHardwareConfig() {
        return set(p.f11024j, Boolean.FALSE);
    }

    @NonNull
    @CheckResult
    public a diskCacheStrategy(@NonNull com.bumptech.glide.load.engine.h hVar) {
        if (this.f11184w) {
            return mo4612clone().diskCacheStrategy(hVar);
        }
        this.f11165c = (com.bumptech.glide.load.engine.h) Preconditions.checkNotNull(hVar);
        this.f11163a |= 4;
        return k();
    }

    @NonNull
    @CheckResult
    public a dontAnimate() {
        return set(c0.i.f5038b, Boolean.TRUE);
    }

    @NonNull
    @CheckResult
    public a dontTransform() {
        if (this.f11184w) {
            return mo4612clone().dontTransform();
        }
        this.f11180s.clear();
        int i10 = this.f11163a;
        this.f11175n = false;
        this.f11176o = false;
        this.f11163a = (i10 & (-133121)) | 65536;
        this.f11187z = true;
        return k();
    }

    @NonNull
    @CheckResult
    public a downsample(@NonNull DownsampleStrategy downsampleStrategy) {
        return set(DownsampleStrategy.f10962h, Preconditions.checkNotNull(downsampleStrategy));
    }

    @NonNull
    @CheckResult
    public a encodeFormat(@NonNull Bitmap.CompressFormat compressFormat) {
        return set(com.bumptech.glide.load.resource.bitmap.c.f11012c, Preconditions.checkNotNull(compressFormat));
    }

    @NonNull
    @CheckResult
    public a encodeQuality(@IntRange(from = 0, to = AndroidComposeViewAccessibilityDelegateCompat.SendRecurringAccessibilityEventsIntervalMillis) int i10) {
        return set(com.bumptech.glide.load.resource.bitmap.c.f11011b, Integer.valueOf(i10));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(aVar.f11164b, this.f11164b) == 0 && this.f11168g == aVar.f11168g && Util.bothNullOrEqual(this.f11167f, aVar.f11167f) && this.f11170i == aVar.f11170i && Util.bothNullOrEqual(this.f11169h, aVar.f11169h) && this.f11178q == aVar.f11178q && Util.bothNullOrEqual(this.f11177p, aVar.f11177p) && this.f11171j == aVar.f11171j && this.f11172k == aVar.f11172k && this.f11173l == aVar.f11173l && this.f11175n == aVar.f11175n && this.f11176o == aVar.f11176o && this.f11185x == aVar.f11185x && this.f11186y == aVar.f11186y && this.f11165c.equals(aVar.f11165c) && this.f11166e == aVar.f11166e && this.f11179r.equals(aVar.f11179r) && this.f11180s.equals(aVar.f11180s) && this.f11181t.equals(aVar.f11181t) && Util.bothNullOrEqual(this.f11174m, aVar.f11174m) && Util.bothNullOrEqual(this.f11183v, aVar.f11183v);
    }

    @NonNull
    @CheckResult
    public a error(@Nullable Drawable drawable) {
        if (this.f11184w) {
            return mo4612clone().error(drawable);
        }
        this.f11167f = drawable;
        int i10 = this.f11163a | 16;
        this.f11168g = 0;
        this.f11163a = i10 & (-33);
        return k();
    }

    final a f(DownsampleStrategy downsampleStrategy, s.g gVar) {
        if (this.f11184w) {
            return mo4612clone().f(downsampleStrategy, gVar);
        }
        downsample(downsampleStrategy);
        return n(gVar, false);
    }

    @NonNull
    @CheckResult
    public a fallback(@Nullable Drawable drawable) {
        if (this.f11184w) {
            return mo4612clone().fallback(drawable);
        }
        this.f11177p = drawable;
        int i10 = this.f11163a | 8192;
        this.f11178q = 0;
        this.f11163a = i10 & (-16385);
        return k();
    }

    @NonNull
    @CheckResult
    public a fitCenter() {
        return h(DownsampleStrategy.f10957c, new t());
    }

    @NonNull
    @CheckResult
    public a format(@NonNull DecodeFormat decodeFormat) {
        Preconditions.checkNotNull(decodeFormat);
        return set(p.f11020f, decodeFormat).set(c0.i.f5037a, decodeFormat);
    }

    @NonNull
    @CheckResult
    public a frame(@IntRange(from = 0) long j10) {
        return set(VideoDecoder.f10996d, Long.valueOf(j10));
    }

    a g(Option option) {
        if (this.f11184w) {
            return mo4612clone().g(option);
        }
        this.f11179r.remove(option);
        return k();
    }

    @NonNull
    public final com.bumptech.glide.load.engine.h getDiskCacheStrategy() {
        return this.f11165c;
    }

    public final int getErrorId() {
        return this.f11168g;
    }

    @Nullable
    public final Drawable getErrorPlaceholder() {
        return this.f11167f;
    }

    @Nullable
    public final Drawable getFallbackDrawable() {
        return this.f11177p;
    }

    public final int getFallbackId() {
        return this.f11178q;
    }

    public final boolean getOnlyRetrieveFromCache() {
        return this.f11186y;
    }

    @NonNull
    public final s.d getOptions() {
        return this.f11179r;
    }

    public final int getOverrideHeight() {
        return this.f11172k;
    }

    public final int getOverrideWidth() {
        return this.f11173l;
    }

    @Nullable
    public final Drawable getPlaceholderDrawable() {
        return this.f11169h;
    }

    public final int getPlaceholderId() {
        return this.f11170i;
    }

    @NonNull
    public final Priority getPriority() {
        return this.f11166e;
    }

    @NonNull
    public final Class<?> getResourceClass() {
        return this.f11181t;
    }

    @NonNull
    public final s.b getSignature() {
        return this.f11174m;
    }

    public final float getSizeMultiplier() {
        return this.f11164b;
    }

    @Nullable
    public final Resources.Theme getTheme() {
        return this.f11183v;
    }

    @NonNull
    public final Map<Class<?>, s.g> getTransformations() {
        return this.f11180s;
    }

    public final boolean getUseAnimationPool() {
        return this.A;
    }

    public final boolean getUseUnlimitedSourceGeneratorsPool() {
        return this.f11185x;
    }

    public int hashCode() {
        return Util.hashCode(this.f11183v, Util.hashCode(this.f11174m, Util.hashCode(this.f11181t, Util.hashCode(this.f11180s, Util.hashCode(this.f11179r, Util.hashCode(this.f11166e, Util.hashCode(this.f11165c, Util.hashCode(this.f11186y, Util.hashCode(this.f11185x, Util.hashCode(this.f11176o, Util.hashCode(this.f11175n, Util.hashCode(this.f11173l, Util.hashCode(this.f11172k, Util.hashCode(this.f11171j, Util.hashCode(this.f11177p, Util.hashCode(this.f11178q, Util.hashCode(this.f11169h, Util.hashCode(this.f11170i, Util.hashCode(this.f11167f, Util.hashCode(this.f11168g, Util.hashCode(this.f11164b)))))))))))))))))))));
    }

    public final boolean isDiskCacheStrategySet() {
        return c(4);
    }

    public final boolean isLocked() {
        return this.f11182u;
    }

    public final boolean isMemoryCacheable() {
        return this.f11171j;
    }

    public final boolean isPrioritySet() {
        return c(8);
    }

    public final boolean isSkipMemoryCacheSet() {
        return c(256);
    }

    public final boolean isTransformationAllowed() {
        return this.f11176o;
    }

    public final boolean isTransformationRequired() {
        return this.f11175n;
    }

    public final boolean isTransformationSet() {
        return c(2048);
    }

    public final boolean isValidOverride() {
        return Util.isValidDimensions(this.f11173l, this.f11172k);
    }

    protected final a k() {
        if (this.f11182u) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return j();
    }

    final a l(DownsampleStrategy downsampleStrategy, s.g gVar) {
        if (this.f11184w) {
            return mo4612clone().l(downsampleStrategy, gVar);
        }
        downsample(downsampleStrategy);
        return transform(gVar);
    }

    @NonNull
    public a lock() {
        this.f11182u = true;
        return j();
    }

    a m(Class cls, s.g gVar, boolean z10) {
        if (this.f11184w) {
            return mo4612clone().m(cls, gVar, z10);
        }
        Preconditions.checkNotNull(cls);
        Preconditions.checkNotNull(gVar);
        this.f11180s.put(cls, gVar);
        int i10 = this.f11163a;
        this.f11176o = true;
        this.f11163a = 67584 | i10;
        this.f11187z = false;
        if (z10) {
            this.f11163a = i10 | 198656;
            this.f11175n = true;
        }
        return k();
    }

    a n(s.g gVar, boolean z10) {
        if (this.f11184w) {
            return mo4612clone().n(gVar, z10);
        }
        r rVar = new r(gVar, z10);
        m(Bitmap.class, gVar, z10);
        m(Drawable.class, rVar, z10);
        m(BitmapDrawable.class, rVar.asBitmapDrawable(), z10);
        m(c0.c.class, new c0.f(gVar), z10);
        return k();
    }

    @NonNull
    @CheckResult
    public a onlyRetrieveFromCache(boolean z10) {
        if (this.f11184w) {
            return mo4612clone().onlyRetrieveFromCache(z10);
        }
        this.f11186y = z10;
        this.f11163a |= 524288;
        return k();
    }

    @NonNull
    @CheckResult
    public a optionalCenterCrop() {
        return f(DownsampleStrategy.f10959e, new j());
    }

    @NonNull
    @CheckResult
    public a optionalCenterInside() {
        return e(DownsampleStrategy.f10958d, new k());
    }

    @NonNull
    @CheckResult
    public a optionalCircleCrop() {
        return f(DownsampleStrategy.f10959e, new l());
    }

    @NonNull
    @CheckResult
    public a optionalFitCenter() {
        return e(DownsampleStrategy.f10957c, new t());
    }

    @NonNull
    @CheckResult
    public a optionalTransform(@NonNull s.g gVar) {
        return n(gVar, false);
    }

    @NonNull
    @CheckResult
    public a override(int i10, int i11) {
        if (this.f11184w) {
            return mo4612clone().override(i10, i11);
        }
        this.f11173l = i10;
        this.f11172k = i11;
        this.f11163a |= 512;
        return k();
    }

    @NonNull
    @CheckResult
    public a placeholder(@Nullable Drawable drawable) {
        if (this.f11184w) {
            return mo4612clone().placeholder(drawable);
        }
        this.f11169h = drawable;
        int i10 = this.f11163a | 64;
        this.f11170i = 0;
        this.f11163a = i10 & (-129);
        return k();
    }

    @NonNull
    @CheckResult
    public a priority(@NonNull Priority priority) {
        if (this.f11184w) {
            return mo4612clone().priority(priority);
        }
        this.f11166e = (Priority) Preconditions.checkNotNull(priority);
        this.f11163a |= 8;
        return k();
    }

    @NonNull
    @CheckResult
    public <Y> a set(@NonNull Option<Y> option, @NonNull Y y10) {
        if (this.f11184w) {
            return mo4612clone().set(option, y10);
        }
        Preconditions.checkNotNull(option);
        Preconditions.checkNotNull(y10);
        this.f11179r.set(option, y10);
        return k();
    }

    @NonNull
    @CheckResult
    public a signature(@NonNull s.b bVar) {
        if (this.f11184w) {
            return mo4612clone().signature(bVar);
        }
        this.f11174m = (s.b) Preconditions.checkNotNull(bVar);
        this.f11163a |= 1024;
        return k();
    }

    @NonNull
    @CheckResult
    public a sizeMultiplier(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10) {
        if (this.f11184w) {
            return mo4612clone().sizeMultiplier(f10);
        }
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f11164b = f10;
        this.f11163a |= 2;
        return k();
    }

    @NonNull
    @CheckResult
    public a skipMemoryCache(boolean z10) {
        if (this.f11184w) {
            return mo4612clone().skipMemoryCache(true);
        }
        this.f11171j = !z10;
        this.f11163a |= 256;
        return k();
    }

    @NonNull
    @CheckResult
    public a theme(@Nullable Resources.Theme theme) {
        if (this.f11184w) {
            return mo4612clone().theme(theme);
        }
        this.f11183v = theme;
        if (theme != null) {
            this.f11163a |= 32768;
            return set(a0.i.f3239b, theme);
        }
        this.f11163a &= -32769;
        return g(a0.i.f3239b);
    }

    @NonNull
    @CheckResult
    public a timeout(@IntRange(from = 0) int i10) {
        return set(x.a.f83176b, Integer.valueOf(i10));
    }

    @NonNull
    @CheckResult
    public a transform(@NonNull s.g gVar) {
        return n(gVar, true);
    }

    @NonNull
    @CheckResult
    @Deprecated
    public a transforms(@NonNull s.g... gVarArr) {
        return n(new s.c(gVarArr), true);
    }

    @NonNull
    @CheckResult
    public a useAnimationPool(boolean z10) {
        if (this.f11184w) {
            return mo4612clone().useAnimationPool(z10);
        }
        this.A = z10;
        this.f11163a |= 1048576;
        return k();
    }

    @NonNull
    @CheckResult
    public a useUnlimitedSourceGeneratorsPool(boolean z10) {
        if (this.f11184w) {
            return mo4612clone().useUnlimitedSourceGeneratorsPool(z10);
        }
        this.f11185x = z10;
        this.f11163a |= 262144;
        return k();
    }

    @Override // 
    @CheckResult
    /* JADX INFO: renamed from: clone */
    public a mo4612clone() {
        try {
            a aVar = (a) super.clone();
            s.d dVar = new s.d();
            aVar.f11179r = dVar;
            dVar.putAll(this.f11179r);
            j0.a aVar2 = new j0.a();
            aVar.f11180s = aVar2;
            aVar2.putAll(this.f11180s);
            aVar.f11182u = false;
            aVar.f11184w = false;
            return aVar;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    @NonNull
    @CheckResult
    public <Y> a optionalTransform(@NonNull Class<Y> cls, @NonNull s.g gVar) {
        return m(cls, gVar, false);
    }

    @NonNull
    @CheckResult
    public a transform(@NonNull s.g... gVarArr) {
        return gVarArr.length > 1 ? n(new s.c(gVarArr), true) : gVarArr.length == 1 ? transform(gVarArr[0]) : k();
    }

    @NonNull
    @CheckResult
    public a override(int i10) {
        return override(i10, i10);
    }

    @NonNull
    @CheckResult
    public <Y> a transform(@NonNull Class<Y> cls, @NonNull s.g gVar) {
        return m(cls, gVar, true);
    }

    @NonNull
    @CheckResult
    public a error(@DrawableRes int i10) {
        if (this.f11184w) {
            return mo4612clone().error(i10);
        }
        this.f11168g = i10;
        int i11 = this.f11163a | 32;
        this.f11167f = null;
        this.f11163a = i11 & (-17);
        return k();
    }

    @NonNull
    @CheckResult
    public a fallback(@DrawableRes int i10) {
        if (this.f11184w) {
            return mo4612clone().fallback(i10);
        }
        this.f11178q = i10;
        int i11 = this.f11163a | 16384;
        this.f11177p = null;
        this.f11163a = i11 & (-8193);
        return k();
    }

    @NonNull
    @CheckResult
    public a placeholder(@DrawableRes int i10) {
        if (this.f11184w) {
            return mo4612clone().placeholder(i10);
        }
        this.f11170i = i10;
        int i11 = this.f11163a | 128;
        this.f11169h = null;
        this.f11163a = i11 & (-65);
        return k();
    }
}
