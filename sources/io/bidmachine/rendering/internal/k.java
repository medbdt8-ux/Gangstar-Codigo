package io.bidmachine.rendering.internal;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import io.bidmachine.rendering.internal.y;
import io.bidmachine.rendering.model.AdPhaseParams;
import io.bidmachine.util.ViewUtils;
import io.bidmachine.util.ViewUtilsKt;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t9.f;

/* JADX INFO: loaded from: classes9.dex */
public final class k {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f64044g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f64045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdPhaseParams f64046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashSet f64047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y f64048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ViewGroup f64049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f64050f;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public k(Object assetsHolder, Context context, io.bidmachine.rendering.a repository, AdPhaseParams adPhaseParams) {
        y yVarA;
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(adPhaseParams, "adPhaseParams");
        this.f64045a = assetsHolder;
        this.f64046b = adPhaseParams;
        this.f64047c = new HashSet();
        v9.c background = adPhaseParams.getBackground();
        if (background != null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            yVarA = z.a(background, applicationContext, repository);
        } else {
            yVarA = null;
        }
        this.f64048d = yVarA;
        this.f64050f = -1;
    }

    private final void d() {
        y yVar;
        ViewGroup viewGroup = this.f64049e;
        if (viewGroup == null || (yVar = this.f64048d) == null) {
            return;
        }
        yVar.a(this.f64045a, viewGroup, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? null : null, (12 & 16) != 0, (12 & 32) != 0 ? null : new y.a(0L, null, 3, null));
    }

    public final boolean a(ViewGroup rootContainer, List ads, List controls) {
        kotlin.m mVar;
        Intrinsics.checkNotNullParameter(rootContainer, "rootContainer");
        Intrinsics.checkNotNullParameter(ads, "ads");
        Intrinsics.checkNotNullParameter(controls, "controls");
        Context context = rootContainer.getContext();
        a();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(ViewUtils.generateViewId());
        y yVar = this.f64048d;
        if (yVar != null) {
            yVar.a(this.f64045a, frameLayout, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? null : null, (12 & 16) != 0, (12 & 32) != 0 ? null : null);
            mVar = kotlin.m.f77947a;
        } else {
            mVar = null;
        }
        if (mVar == null) {
            ViewUtilsKt.setBackgroundColorSafely(frameLayout, this.f64046b.getBackgroundColor());
        }
        this.f64049e = frameLayout;
        t9.f fVar = new t9.f(context);
        int iGenerateViewId = ViewUtils.generateViewId();
        this.f64050f = iGenerateViewId;
        fVar.setId(iGenerateViewId);
        fVar.setTag(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS);
        Iterator it = ads.iterator();
        while (it.hasNext()) {
            f fVar2 = (f) it.next();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            a(context, rootContainer, fVar, ads, fVar2);
        }
        ViewGroup viewGroup = this.f64049e;
        if (viewGroup != null) {
            viewGroup.addView(fVar, ViewUtils.createMatchParentParams());
        }
        t9.f fVar3 = new t9.f(context);
        fVar3.setTag("controls");
        Iterator it2 = controls.iterator();
        while (it2.hasNext()) {
            f fVar4 = (f) it2.next();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            a(context, rootContainer, fVar3, controls, fVar4);
        }
        ViewGroup viewGroup2 = this.f64049e;
        if (viewGroup2 != null) {
            viewGroup2.addView(fVar3, ViewUtils.createMatchParentParams());
        }
        rootContainer.addView(this.f64049e, 0, ViewUtils.createMatchParentParams());
        return true;
    }

    public final AdPhaseParams b() {
        return this.f64046b;
    }

    public final ViewGroup c() {
        return this.f64049e;
    }

    public final void a() {
        y yVar = this.f64048d;
        if (yVar != null) {
            yVar.a();
        }
        this.f64047c.clear();
        this.f64050f = -1;
        ViewGroup viewGroup = this.f64049e;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            ViewUtilsKt.removeFromParent(viewGroup);
        }
        this.f64049e = null;
    }

    public final void a(Context context, ViewGroup rootContainer, t9.f elementsContainer, List adElements, f adElement) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootContainer, "rootContainer");
        Intrinsics.checkNotNullParameter(elementsContainer, "elementsContainer");
        Intrinsics.checkNotNullParameter(adElements, "adElements");
        Intrinsics.checkNotNullParameter(adElement, "adElement");
        View viewJ = adElement.j();
        if (viewJ == null) {
            return;
        }
        v9.n elementLayoutParams = adElement.h().getElementLayoutParams();
        int widthPx = elementLayoutParams.getWidthPx(context);
        int heightPx = elementLayoutParams.getHeightPx(context);
        if (widthPx <= 0) {
            widthPx = -1;
        }
        if (heightPx <= 0) {
            heightPx = -1;
        }
        f.a aVar = new f.a(widthPx, heightPx);
        aVar.a(context, elementLayoutParams, adElements);
        elementsContainer.addView(viewJ, aVar);
        try {
            adElement.a(rootContainer);
            if (elementsContainer.getId() == this.f64050f) {
                this.f64047c.add(adElement);
            }
        } catch (Throwable th) {
            n.b(th);
        }
    }

    public final void a(f9.a adForm) {
        Intrinsics.checkNotNullParameter(adForm, "adForm");
        this.f64047c.remove(adForm);
        if (this.f64047c.isEmpty()) {
            d();
        }
    }
}
