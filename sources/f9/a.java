package f9;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import io.bidmachine.rendering.internal.f;
import io.bidmachine.rendering.internal.f0;
import io.bidmachine.rendering.internal.y;
import io.bidmachine.rendering.internal.z;
import io.bidmachine.rendering.model.AdElementParams;
import io.bidmachine.rendering.model.AdElementType;
import io.bidmachine.rendering.model.AppearanceParams;
import io.bidmachine.rendering.model.Padding;
import io.bidmachine.rendering.model.PaddingKt;
import io.bidmachine.util.ViewUtils;
import io.bidmachine.util.ViewUtilsKt;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import w9.g;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a extends f0 implements f, View.OnClickListener, g {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C0771a f54780r = new C0771a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final AdElementType[] f54781s = {AdElementType.Image, AdElementType.Label};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f54782c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final io.bidmachine.rendering.a f54783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AdElementParams f54784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c f54785g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.detector.brokencreative.a f54786h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Context f54787i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AppearanceParams f54788j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final y f54789k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AtomicBoolean f54790l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ViewGroup f54791m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile boolean f54792n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private volatile boolean f54793o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile boolean f54794p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile boolean f54795q;

    /* JADX INFO: renamed from: f9.a$a, reason: collision with other inner class name */
    public static final class C0771a {
        public /* synthetic */ C0771a(l lVar) {
            this();
        }

        private C0771a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, Object assetsHolder, io.bidmachine.rendering.a repository, AdElementParams adElementParams, c adFormListener, io.bidmachine.rendering.internal.event.b eventCallback, io.bidmachine.rendering.internal.detector.brokencreative.a aVar) {
        super(eventCallback);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(adElementParams, "adElementParams");
        Intrinsics.checkNotNullParameter(adFormListener, "adFormListener");
        Intrinsics.checkNotNullParameter(eventCallback, "eventCallback");
        this.f54782c = assetsHolder;
        this.f54783e = repository;
        this.f54784f = adElementParams;
        this.f54785g = adFormListener;
        this.f54786h = aVar;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.f54787i = applicationContext;
        AppearanceParams appearanceParams = adElementParams.getAppearanceParams();
        this.f54788j = appearanceParams;
        v9.c background = appearanceParams.getBackground();
        this.f54789k = background != null ? z.a(background, applicationContext, repository) : null;
        this.f54790l = new AtomicBoolean(false);
        this.f54793o = true;
        this.f54795q = this.f54793o;
    }

    public final void A() {
        this.f54792n = false;
        r();
    }

    public void B() {
        this.f54792n = true;
        r();
    }

    public final void C() {
        io.bidmachine.rendering.internal.detector.brokencreative.a aVar = this.f54786h;
        if (aVar != null) {
            aVar.i();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean D() {
        View viewX = x();
        if (viewX == 0) {
            return false;
        }
        Padding padding = this.f54788j.getPadding();
        if (padding != null && !padding.isZero()) {
            FrameLayout frameLayout = new FrameLayout(this.f54787i);
            frameLayout.setId(ViewUtils.generateViewId());
            PaddingKt.setPadding(frameLayout, padding);
            frameLayout.addView(viewX, new FrameLayout.LayoutParams(-1, -1));
            this.f54791m = frameLayout;
        }
        View viewJ = j();
        if (viewJ == null) {
            return false;
        }
        viewJ.setId(ViewUtils.generateViewId());
        viewJ.setTag(this.f54784f.getName());
        Boolean clickable = this.f54788j.getClickable();
        if (clickable != null && clickable.booleanValue()) {
            viewJ.setOnClickListener(this);
        }
        Boolean visible = this.f54788j.getVisible();
        if (visible != null) {
            setVisibility(visible.booleanValue());
        }
        if (viewX instanceof io.bidmachine.rendering.internal.l) {
            ((io.bidmachine.rendering.internal.l) viewX).a(this.f54788j);
            return true;
        }
        c(viewX, this.f54789k);
        return true;
    }

    @Override // io.bidmachine.rendering.internal.f
    public /* bridge */ /* synthetic */ void a(ViewGroup viewGroup) {
        super.a(viewGroup);
    }

    @Override // io.bidmachine.rendering.internal.f
    public abstract /* synthetic */ void c();

    protected void c(View view, y yVar) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (yVar != null) {
            yVar.a(this.f54782c, view, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? null : null, (12 & 16) != 0, (12 & 32) != 0 ? null : null);
            return;
        }
        Integer backgroundColor = this.f54788j.getBackgroundColor();
        if (backgroundColor == null || n.contains(f54781s, this.f54784f.getAdElementType())) {
            return;
        }
        ViewUtilsKt.setBackgroundColorSafely(view, backgroundColor);
    }

    protected final void d(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        io.bidmachine.rendering.internal.n.a(q(), message, new Object[0]);
    }

    @Override // io.bidmachine.rendering.internal.f
    public void f() {
        A();
    }

    @Override // io.bidmachine.rendering.internal.f
    public final AdElementParams h() {
        return this.f54784f;
    }

    @Override // io.bidmachine.rendering.internal.f
    public boolean i() {
        return this.f54795q;
    }

    @Override // io.bidmachine.rendering.internal.f
    public View j() {
        ViewGroup viewGroup = this.f54791m;
        return viewGroup != null ? viewGroup : x();
    }

    @Override // w9.g
    public void lockVisibility(boolean z10) {
        setVisibility(z10);
        this.f54794p = true;
    }

    @Override // io.bidmachine.rendering.internal.f
    public void m() {
        y();
    }

    @Override // io.bidmachine.rendering.internal.f
    public /* bridge */ /* synthetic */ void o() {
        super.o();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        y();
    }

    @Override // io.bidmachine.rendering.internal.f0
    public String q() {
        return this.f54784f.getName();
    }

    public final void r() {
        View viewX = x();
        if (viewX == null) {
            return;
        }
        if (this.f54795q && this.f54792n) {
            if (this.f54790l.compareAndSet(false, true)) {
                a(viewX);
            }
        } else if (this.f54790l.compareAndSet(true, false)) {
            C();
        }
    }

    protected final c s() {
        return this.f54785g;
    }

    @Override // w9.g
    public void setVisibility(boolean z10) {
        this.f54793o = z10;
        if (this.f54794p) {
            return;
        }
        if (z10) {
            ViewUtilsKt.showViewSafely(j());
        } else {
            ViewUtilsKt.hideViewSafely(j());
        }
        this.f54795q = z10;
        r();
    }

    public final AppearanceParams t() {
        return this.f54788j;
    }

    public String toString() {
        return "type - " + this.f54784f.getAdElementType() + ", name - " + this.f54784f.getName();
    }

    public final Context u() {
        return this.f54787i;
    }

    @Override // w9.g
    public void unlockVisibility() {
        this.f54794p = false;
        setVisibility(this.f54793o);
    }

    public final Object v() {
        return this.f54782c;
    }

    protected final io.bidmachine.rendering.a w() {
        return this.f54783e;
    }

    public abstract View x();

    public void y() {
        io.bidmachine.rendering.internal.event.b bVarP = p();
        View viewX = x();
        bVarP.a(viewX != null ? viewX.getId() : -1);
    }

    public final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        y yVar = this.f54789k;
        if (yVar != null) {
            yVar.a(this.f54782c, view, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? null : null, (12 & 16) != 0, (12 & 32) != 0 ? null : new y.a(0L, null, 3, null));
        }
        io.bidmachine.rendering.internal.detector.brokencreative.a aVar = this.f54786h;
        if (aVar != null) {
            aVar.a(view);
        }
        this.f54785g.a(this);
    }

    @Override // io.bidmachine.rendering.internal.f
    public void d() {
        B();
    }

    @Override // io.bidmachine.rendering.internal.f0, io.bidmachine.rendering.internal.f
    public void a() {
        super.a();
        y yVar = this.f54789k;
        if (yVar != null) {
            yVar.a();
        }
        io.bidmachine.rendering.internal.detector.brokencreative.a aVar = this.f54786h;
        if (aVar != null) {
            aVar.c();
        }
        z();
    }

    protected void z() {
    }
}
