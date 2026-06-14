package t9;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import io.bidmachine.rendering.internal.controller.u;
import io.bidmachine.rendering.internal.controller.v;
import io.bidmachine.rendering.internal.controller.w;
import io.bidmachine.rendering.internal.n;
import io.bidmachine.rendering.model.AdPhaseParams;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.rendering.model.Error;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.rendering.utils.UiUtils;
import io.bidmachine.util.ViewUtils;

/* JADX INFO: loaded from: classes9.dex */
public class k extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w9.d f82665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f82666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u f82667c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f82668e;

    private final class c implements w {
        private c() {
        }

        @Override // io.bidmachine.rendering.internal.controller.w
        public void a() {
        }

        @Override // io.bidmachine.rendering.internal.controller.w
        public void b() {
            k.this.f();
        }

        @Override // io.bidmachine.rendering.internal.controller.w
        public void d() {
            k.this.f82666b.c();
        }

        @Override // io.bidmachine.rendering.internal.controller.w
        public void e() {
            k.this.f();
        }

        @Override // io.bidmachine.rendering.internal.controller.w
        public void f() {
            k.this.f82666b.a();
        }

        @Override // io.bidmachine.rendering.internal.controller.w
        public void a(PrivacySheetParams privacySheetParams) {
        }

        @Override // io.bidmachine.rendering.internal.controller.w
        public void a(BrokenCreativeEvent brokenCreativeEvent) {
            k.this.j(brokenCreativeEvent);
        }

        @Override // io.bidmachine.rendering.internal.controller.w
        public void c() {
        }

        @Override // io.bidmachine.rendering.internal.controller.w
        public void g() {
        }
    }

    public interface d {
        void a();

        void a(BrokenCreativeEvent brokenCreativeEvent);

        void onLoaded();
    }

    public k(Context context, AdPhaseParams adPhaseParams, io.bidmachine.rendering.internal.animation.b bVar) {
        super(context);
        w9.d dVar = new w9.d("PlaceholderView");
        this.f82665a = dVar;
        AdPhaseParams adPhaseParamsA = adPhaseParams == null ? io.bidmachine.rendering.internal.h.a() : adPhaseParams;
        w9.d dVar2 = new w9.d("PlaceholderViewAdPhaseController");
        this.f82667c = new io.bidmachine.rendering.internal.controller.h(context, adPhaseParamsA, dVar, dVar2, new io.bidmachine.rendering.internal.state.c(dVar2.toString(), io.bidmachine.rendering.internal.g.f()), new b(), bVar);
        e eVar = new e(context);
        this.f82666b = eVar;
        addView(eVar, ViewUtils.createMatchParentParams());
        eVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(BrokenCreativeEvent brokenCreativeEvent) {
        d dVar = this.f82668e;
        if (dVar != null) {
            dVar.a(brokenCreativeEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
        d dVar = this.f82668e;
        if (dVar != null) {
            dVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        d dVar = this.f82668e;
        if (dVar != null) {
            dVar.onLoaded();
        }
    }

    private void m() {
        n.b(this.f82665a, "notifyPlaceholderClosed", new Object[0]);
        UiUtils.onUiThread(new Runnable() { // from class: t9.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f82662a.k();
            }
        });
    }

    public void e() {
        n.b(this.f82665a, "load", new Object[0]);
        this.f82667c.c();
    }

    void f() {
        m();
    }

    public void h() {
        this.f82667c.onShown();
    }

    public void j() {
        this.f82667c.d();
    }

    void n() {
        n.b(this.f82665a, "notifyPlaceholderLoaded", new Object[0]);
        UiUtils.onUiThread(new Runnable() { // from class: t9.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f82663a.l();
            }
        });
    }

    public void setListener(@Nullable d dVar) {
        this.f82668e = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final BrokenCreativeEvent brokenCreativeEvent) {
        n.b(this.f82665a, "notifyBrokenCreativeEvent", new Object[0]);
        UiUtils.onUiThread(new Runnable() { // from class: t9.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f82660a.g(brokenCreativeEvent);
            }
        });
    }

    public void b() {
        this.f82668e = null;
        this.f82667c.a();
        UiUtils.onUiThread(new Runnable() { // from class: t9.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f82664a.removeAllViews();
            }
        });
    }

    public void i() {
        this.f82667c.a(true);
    }

    private final class b implements v {
        private b() {
        }

        @Override // io.bidmachine.rendering.internal.controller.v
        public void a(u uVar) {
            n.b(k.this.f82665a, "onAdPhaseLoaded (%s)", uVar);
            if (uVar.a(k.this)) {
                uVar.a(new c());
                k.this.n();
            }
        }

        @Override // io.bidmachine.rendering.internal.controller.v
        public void a(u uVar, Error error) {
            n.a(k.this.f82665a, "onAdPhaseFailToLoad (%s) - %s", uVar, error);
            uVar.a();
        }
    }
}
