package com.bumptech.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.SingleRequest;
import com.bumptech.glide.request.target.PreloadTarget;
import com.bumptech.glide.request.target.ViewTarget;
import com.bumptech.glide.signature.AndroidResourceSignature;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import g0.i;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class f extends com.bumptech.glide.request.a implements Cloneable, d {
    protected static final RequestOptions P = (RequestOptions) ((RequestOptions) ((RequestOptions) new RequestOptions().diskCacheStrategy(com.bumptech.glide.load.engine.h.f10747c)).priority(Priority.LOW)).skipMemoryCache(true);
    private final Context B;
    private final g C;
    private final Class D;
    private final Glide E;
    private final b F;
    private h G;
    private Object H;
    private List I;
    private f J;
    private f K;
    private Float L;
    private boolean M;
    private boolean N;
    private boolean O;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f10511b;

        static {
            int[] iArr = new int[Priority.values().length];
            f10511b = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10511b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10511b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10511b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f10510a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10510a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10510a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10510a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10510a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10510a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f10510a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f10510a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    protected f(Glide glide, g gVar, Class cls, Context context) {
        this.M = true;
        this.E = glide;
        this.C = gVar;
        this.D = cls;
        this.B = context;
        this.G = gVar.c(cls);
        this.F = glide.d();
        v(gVar.a());
        apply((com.bumptech.glide.request.a) gVar.b());
    }

    private f A(Uri uri, f fVar) {
        return (uri == null || !"android.resource".equals(uri.getScheme())) ? fVar : o(fVar);
    }

    private com.bumptech.glide.request.e B(Object obj, i iVar, com.bumptech.glide.request.g gVar, com.bumptech.glide.request.a aVar, RequestCoordinator requestCoordinator, h hVar, Priority priority, int i10, int i11, Executor executor) {
        Context context = this.B;
        b bVar = this.F;
        return SingleRequest.obtain(context, bVar, obj, this.H, this.D, aVar, i10, i11, priority, iVar, gVar, this.I, requestCoordinator, bVar.getEngine(), hVar.a(), executor);
    }

    private f o(f fVar) {
        return (f) ((f) fVar.theme(this.B.getTheme())).signature(AndroidResourceSignature.obtain(this.B));
    }

    private com.bumptech.glide.request.e p(i iVar, com.bumptech.glide.request.g gVar, com.bumptech.glide.request.a aVar, Executor executor) {
        return q(new Object(), iVar, gVar, null, this.G, aVar.getPriority(), aVar.getOverrideWidth(), aVar.getOverrideHeight(), aVar, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private com.bumptech.glide.request.e q(Object obj, i iVar, com.bumptech.glide.request.g gVar, RequestCoordinator requestCoordinator, h hVar, Priority priority, int i10, int i11, com.bumptech.glide.request.a aVar, Executor executor) {
        RequestCoordinator requestCoordinator2;
        RequestCoordinator bVar;
        if (this.K != null) {
            bVar = new com.bumptech.glide.request.b(obj, requestCoordinator);
            requestCoordinator2 = bVar;
        } else {
            requestCoordinator2 = null;
            bVar = requestCoordinator;
        }
        com.bumptech.glide.request.e eVarR = r(obj, iVar, gVar, bVar, hVar, priority, i10, i11, aVar, executor);
        if (requestCoordinator2 == null) {
            return eVarR;
        }
        int overrideWidth = this.K.getOverrideWidth();
        int overrideHeight = this.K.getOverrideHeight();
        if (Util.isValidDimensions(i10, i11) && !this.K.isValidOverride()) {
            overrideWidth = aVar.getOverrideWidth();
            overrideHeight = aVar.getOverrideHeight();
        }
        f fVar = this.K;
        com.bumptech.glide.request.b bVar2 = requestCoordinator2;
        bVar2.setRequests(eVarR, fVar.q(obj, iVar, gVar, bVar2, fVar.G, fVar.getPriority(), overrideWidth, overrideHeight, this.K, executor));
        return bVar2;
    }

    private com.bumptech.glide.request.e r(Object obj, i iVar, com.bumptech.glide.request.g gVar, RequestCoordinator requestCoordinator, h hVar, Priority priority, int i10, int i11, com.bumptech.glide.request.a aVar, Executor executor) {
        f fVar = this.J;
        if (fVar == null) {
            if (this.L == null) {
                return B(obj, iVar, gVar, aVar, requestCoordinator, hVar, priority, i10, i11, executor);
            }
            com.bumptech.glide.request.i iVar2 = new com.bumptech.glide.request.i(obj, requestCoordinator);
            iVar2.setRequests(B(obj, iVar, gVar, aVar, iVar2, hVar, priority, i10, i11, executor), B(obj, iVar, gVar, aVar.mo4612clone().sizeMultiplier(this.L.floatValue()), iVar2, hVar, u(priority), i10, i11, executor));
            return iVar2;
        }
        if (this.O) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        h hVar2 = fVar.M ? hVar : fVar.G;
        Priority priority2 = fVar.isPrioritySet() ? this.J.getPriority() : u(priority);
        int overrideWidth = this.J.getOverrideWidth();
        int overrideHeight = this.J.getOverrideHeight();
        if (Util.isValidDimensions(i10, i11) && !this.J.isValidOverride()) {
            overrideWidth = aVar.getOverrideWidth();
            overrideHeight = aVar.getOverrideHeight();
        }
        com.bumptech.glide.request.i iVar3 = new com.bumptech.glide.request.i(obj, requestCoordinator);
        com.bumptech.glide.request.e eVarB = B(obj, iVar, gVar, aVar, iVar3, hVar, priority, i10, i11, executor);
        this.O = true;
        f fVar2 = this.J;
        com.bumptech.glide.request.e eVarQ = fVar2.q(obj, iVar, gVar, iVar3, hVar2, priority2, overrideWidth, overrideHeight, fVar2, executor);
        this.O = false;
        iVar3.setRequests(eVarB, eVarQ);
        return iVar3;
    }

    private f s() {
        return mo4612clone().error((f) null).thumbnail((f) null);
    }

    private Priority u(Priority priority) {
        int i10 = a.f10511b[priority.ordinal()];
        if (i10 == 1) {
            return Priority.NORMAL;
        }
        if (i10 == 2) {
            return Priority.HIGH;
        }
        if (i10 == 3 || i10 == 4) {
            return Priority.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + getPriority());
    }

    private void v(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            addListener((com.bumptech.glide.request.g) it.next());
        }
    }

    private i w(i iVar, com.bumptech.glide.request.g gVar, com.bumptech.glide.request.a aVar, Executor executor) {
        Preconditions.checkNotNull(iVar);
        if (!this.N) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        com.bumptech.glide.request.e eVarP = p(iVar, gVar, aVar, executor);
        com.bumptech.glide.request.e request = iVar.getRequest();
        if (eVarP.isEquivalentTo(request) && !y(aVar, request)) {
            if (!((com.bumptech.glide.request.e) Preconditions.checkNotNull(request)).isRunning()) {
                request.begin();
            }
            return iVar;
        }
        this.C.clear(iVar);
        iVar.setRequest(eVarP);
        this.C.e(iVar, eVarP);
        return iVar;
    }

    private boolean y(com.bumptech.glide.request.a aVar, com.bumptech.glide.request.e eVar) {
        return !aVar.isMemoryCacheable() && eVar.isComplete();
    }

    private f z(Object obj) {
        if (a()) {
            return mo4612clone().z(obj);
        }
        this.H = obj;
        this.N = true;
        return (f) k();
    }

    @NonNull
    @CheckResult
    public f addListener(@Nullable com.bumptech.glide.request.g gVar) {
        if (a()) {
            return mo4612clone().addListener(gVar);
        }
        if (gVar != null) {
            if (this.I == null) {
                this.I = new ArrayList();
            }
            this.I.add(gVar);
        }
        return (f) k();
    }

    @CheckResult
    @Deprecated
    public <Y extends i> Y downloadOnly(@NonNull Y y10) {
        return (Y) t().into(y10);
    }

    @Override // com.bumptech.glide.request.a
    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return super.equals(fVar) && Objects.equals(this.D, fVar.D) && this.G.equals(fVar.G) && Objects.equals(this.H, fVar.H) && Objects.equals(this.I, fVar.I) && Objects.equals(this.J, fVar.J) && Objects.equals(this.K, fVar.K) && Objects.equals(this.L, fVar.L) && this.M == fVar.M && this.N == fVar.N;
    }

    @NonNull
    public f error(@Nullable f fVar) {
        if (a()) {
            return mo4612clone().error(fVar);
        }
        this.K = fVar;
        return (f) k();
    }

    @Override // com.bumptech.glide.request.a
    public int hashCode() {
        return Util.hashCode(this.N, Util.hashCode(this.M, Util.hashCode(this.L, Util.hashCode(this.K, Util.hashCode(this.J, Util.hashCode(this.I, Util.hashCode(this.H, Util.hashCode(this.G, Util.hashCode(this.D, super.hashCode())))))))));
    }

    @NonNull
    public <Y extends i> Y into(@NonNull Y y10) {
        return (Y) x(y10, null, Executors.mainThreadExecutor());
    }

    @NonNull
    @CheckResult
    public f listener(@Nullable com.bumptech.glide.request.g gVar) {
        if (a()) {
            return mo4612clone().listener(gVar);
        }
        this.I = null;
        return addListener(gVar);
    }

    @NonNull
    public i preload(int i10, int i11) {
        return into(PreloadTarget.obtain(this.C, i10, i11));
    }

    @NonNull
    public com.bumptech.glide.request.d submit() {
        return submit(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    protected f t() {
        return new f(File.class, this).apply((com.bumptech.glide.request.a) P);
    }

    @NonNull
    @CheckResult
    public f thumbnail(@Nullable f fVar) {
        if (a()) {
            return mo4612clone().thumbnail(fVar);
        }
        this.J = fVar;
        return (f) k();
    }

    @NonNull
    @CheckResult
    public f transition(@NonNull h hVar) {
        if (a()) {
            return mo4612clone().transition(hVar);
        }
        this.G = (h) Preconditions.checkNotNull(hVar);
        this.M = false;
        return (f) k();
    }

    i x(i iVar, com.bumptech.glide.request.g gVar, Executor executor) {
        return w(iVar, gVar, this, executor);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public f apply(@NonNull com.bumptech.glide.request.a aVar) {
        Preconditions.checkNotNull(aVar);
        return (f) super.apply(aVar);
    }

    @CheckResult
    @Deprecated
    public com.bumptech.glide.request.d downloadOnly(int i10, int i11) {
        return t().submit(i10, i11);
    }

    @NonNull
    public ViewTarget<ImageView, Object> into(@NonNull ImageView imageView) {
        com.bumptech.glide.request.a aVarOptionalCenterCrop;
        Util.assertMainThread();
        Preconditions.checkNotNull(imageView);
        if (!isTransformationSet() && isTransformationAllowed() && imageView.getScaleType() != null) {
            switch (a.f10510a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVarOptionalCenterCrop = mo4612clone().optionalCenterCrop();
                    break;
                case 2:
                    aVarOptionalCenterCrop = mo4612clone().optionalCenterInside();
                    break;
                case 3:
                case 4:
                case 5:
                    aVarOptionalCenterCrop = mo4612clone().optionalFitCenter();
                    break;
                case 6:
                    aVarOptionalCenterCrop = mo4612clone().optionalCenterInside();
                    break;
                default:
                    aVarOptionalCenterCrop = this;
                    break;
            }
        } else {
            aVarOptionalCenterCrop = this;
        }
        return (ViewTarget) w(this.F.buildImageViewTarget(imageView, this.D), null, aVarOptionalCenterCrop, Executors.mainThreadExecutor());
    }

    @NonNull
    public com.bumptech.glide.request.d submit(int i10, int i11) {
        com.bumptech.glide.request.f fVar = new com.bumptech.glide.request.f(i10, i11);
        return (com.bumptech.glide.request.d) x(fVar, fVar, Executors.directExecutor());
    }

    @Override // com.bumptech.glide.request.a
    @CheckResult
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public f mo4612clone() {
        f fVar = (f) super.mo4612clone();
        fVar.G = fVar.G.m4613clone();
        if (fVar.I != null) {
            fVar.I = new ArrayList(fVar.I);
        }
        f fVar2 = fVar.J;
        if (fVar2 != null) {
            fVar.J = fVar2.mo4612clone();
        }
        f fVar3 = fVar.K;
        if (fVar3 != null) {
            fVar.K = fVar3.mo4612clone();
        }
        return fVar;
    }

    @NonNull
    public i preload() {
        return preload(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @NonNull
    @CheckResult
    public f error(Object obj) {
        if (obj == null) {
            return error((f) null);
        }
        return error(s().load(obj));
    }

    @NonNull
    @CheckResult
    public f thumbnail(@Nullable f... fVarArr) {
        if (fVarArr != null && fVarArr.length != 0) {
            return thumbnail(Arrays.asList(fVarArr));
        }
        return thumbnail((f) null);
    }

    @NonNull
    @CheckResult
    public f thumbnail(@Nullable List<f> list) {
        f fVarThumbnail = null;
        if (list != null && !list.isEmpty()) {
            for (int size = list.size() - 1; size >= 0; size--) {
                f fVar = list.get(size);
                if (fVar != null) {
                    fVarThumbnail = fVarThumbnail == null ? fVar : fVar.thumbnail(fVarThumbnail);
                }
            }
            return thumbnail(fVarThumbnail);
        }
        return thumbnail((f) null);
    }

    @Override // com.bumptech.glide.d
    @NonNull
    @CheckResult
    public f load(@Nullable Object obj) {
        return z(obj);
    }

    protected f(Class cls, f fVar) {
        this(fVar.E, fVar.C, cls, fVar.B);
        this.H = fVar.H;
        this.N = fVar.N;
        apply((com.bumptech.glide.request.a) fVar);
    }

    @Override // com.bumptech.glide.d
    @NonNull
    @CheckResult
    public f load(@Nullable Bitmap bitmap) {
        return z(bitmap).apply((com.bumptech.glide.request.a) RequestOptions.diskCacheStrategyOf(com.bumptech.glide.load.engine.h.f10746b));
    }

    @Override // com.bumptech.glide.d
    @NonNull
    @CheckResult
    public f load(@Nullable Drawable drawable) {
        return z(drawable).apply((com.bumptech.glide.request.a) RequestOptions.diskCacheStrategyOf(com.bumptech.glide.load.engine.h.f10746b));
    }

    @Override // com.bumptech.glide.d
    @NonNull
    @CheckResult
    public f load(@Nullable String str) {
        return z(str);
    }

    @Override // com.bumptech.glide.d
    @NonNull
    @CheckResult
    public f load(@Nullable Uri uri) {
        return A(uri, z(uri));
    }

    @NonNull
    @CheckResult
    @Deprecated
    public f thumbnail(float f10) {
        if (a()) {
            return mo4612clone().thumbnail(f10);
        }
        if (f10 >= 0.0f && f10 <= 1.0f) {
            this.L = Float.valueOf(f10);
            return (f) k();
        }
        throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
    }

    @Override // com.bumptech.glide.d
    @NonNull
    @CheckResult
    public f load(@Nullable File file) {
        return z(file);
    }

    @Deprecated
    public com.bumptech.glide.request.d into(int i10, int i11) {
        return submit(i10, i11);
    }

    @Override // com.bumptech.glide.d
    @NonNull
    @CheckResult
    public f load(@Nullable @DrawableRes @RawRes Integer num) {
        return o(z(num));
    }

    @Override // com.bumptech.glide.d
    @CheckResult
    @Deprecated
    public f load(@Nullable URL url) {
        return z(url);
    }

    @Override // com.bumptech.glide.d
    @NonNull
    @CheckResult
    public f load(@Nullable byte[] bArr) {
        f fVarZ = z(bArr);
        if (!fVarZ.isDiskCacheStrategySet()) {
            fVarZ = fVarZ.apply((com.bumptech.glide.request.a) RequestOptions.diskCacheStrategyOf(com.bumptech.glide.load.engine.h.f10746b));
        }
        return !fVarZ.isSkipMemoryCacheSet() ? fVarZ.apply((com.bumptech.glide.request.a) RequestOptions.skipMemoryCacheOf(true)) : fVarZ;
    }
}
