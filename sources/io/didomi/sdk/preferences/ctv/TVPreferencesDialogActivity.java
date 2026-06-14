package io.didomi.sdk.preferences.ctv;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import io.didomi.sdk.Didomi;
import io.didomi.sdk.Log;
import io.didomi.sdk.R;
import io.didomi.sdk.ba;
import io.didomi.sdk.gk;
import io.didomi.sdk.h1;
import io.didomi.sdk.ia;
import io.didomi.sdk.ik;
import io.didomi.sdk.jf;
import io.didomi.sdk.kh;
import io.didomi.sdk.km;
import io.didomi.sdk.mh;
import io.didomi.sdk.q2;
import io.didomi.sdk.s;
import io.didomi.sdk.s2;
import io.didomi.sdk.tk;
import io.didomi.sdk.u6;
import io.didomi.sdk.uk;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class TVPreferencesDialogActivity extends s implements ia, jf {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final View.OnClickListener f67280d = new View.OnClickListener() { // from class: io.didomi.sdk.preferences.ctv.b
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TVPreferencesDialogActivity.c(this.f67294a, view);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final View.OnClickListener f67281e = new View.OnClickListener() { // from class: io.didomi.sdk.preferences.ctv.c
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TVPreferencesDialogActivity.a(this.f67295a, view);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final View.OnClickListener f67282f = new View.OnClickListener() { // from class: io.didomi.sdk.preferences.ctv.d
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TVPreferencesDialogActivity.b(this.f67296a, view);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67283g = kotlin.g.lazy(new b());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final a f67284h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public mh f67285i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ik f67286j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public uk f67287k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ba f67288l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private q2 f67289m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private u6 f67290n;

    public static final class a extends OnBackPressedCallback {
        a() {
            super(true);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            if (TVPreferencesDialogActivity.this.getSupportFragmentManager().getFragments().size() > 1) {
                TVPreferencesDialogActivity.this.getSupportFragmentManager().popBackStack();
                TVPreferencesDialogActivity.this.m();
                return;
            }
            View currentFocus = TVPreferencesDialogActivity.this.getCurrentFocus();
            u6 u6Var = null;
            ViewParent parent = currentFocus != null ? currentFocus.getParent() : null;
            q2 q2Var = TVPreferencesDialogActivity.this.f67289m;
            if (q2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                q2Var = null;
            }
            if (!Intrinsics.areEqual(parent, q2Var.f67331d.getRoot()) && h1.c(TVPreferencesDialogActivity.this)) {
                Fragment fragmentFindFragmentByTag = TVPreferencesDialogActivity.this.getSupportFragmentManager().findFragmentByTag("io.didomi.dialog.VENDORS");
                if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isVisible()) {
                    TVPreferencesDialogActivity.this.d();
                    return;
                } else {
                    TVPreferencesDialogActivity.this.b();
                    return;
                }
            }
            Fragment fragmentFindFragmentByTag2 = TVPreferencesDialogActivity.this.getSupportFragmentManager().findFragmentByTag("io.didomi.dialog.VENDORS");
            if (fragmentFindFragmentByTag2 == null || !fragmentFindFragmentByTag2.isVisible()) {
                TVPreferencesDialogActivity.this.p().b();
                return;
            }
            u6 u6Var2 = TVPreferencesDialogActivity.this.f67290n;
            if (u6Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingMenu");
            } else {
                u6Var = u6Var2;
            }
            Button button = u6Var.f67969e;
            button.setFocusable(true);
            button.setFocusableInTouchMode(true);
            button.requestFocus();
        }
    }

    static final class b extends Lambda implements oc.a {
        b() {
            super(0);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
        @Override // oc.a
        @org.jetbrains.annotations.NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Boolean invoke() {
            /*
                r4 = this;
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 33
                r2 = 0
                java.lang.String r3 = "OPEN_SUBSCREEN"
                if (r0 < r1) goto L25
                io.didomi.sdk.preferences.ctv.TVPreferencesDialogActivity r0 = io.didomi.sdk.preferences.ctv.TVPreferencesDialogActivity.this
                android.content.Intent r0 = r0.getIntent()
                if (r0 == 0) goto L20
                android.os.Bundle r0 = r0.getExtras()
                if (r0 == 0) goto L20
                java.lang.Class<io.didomi.sdk.ke> r1 = io.didomi.sdk.ke.class
                java.io.Serializable r0 = io.didomi.sdk.hq.a(r0, r3, r1)
                r2 = r0
                io.didomi.sdk.ke r2 = (io.didomi.sdk.ke) r2
            L20:
                io.didomi.sdk.ke r0 = io.didomi.sdk.ke.f66331a
                if (r2 != r0) goto L3d
                goto L3b
            L25:
                io.didomi.sdk.preferences.ctv.TVPreferencesDialogActivity r0 = io.didomi.sdk.preferences.ctv.TVPreferencesDialogActivity.this
                android.content.Intent r0 = r0.getIntent()
                if (r0 == 0) goto L37
                android.os.Bundle r0 = r0.getExtras()
                if (r0 == 0) goto L37
                java.lang.Object r2 = r0.get(r3)
            L37:
                io.didomi.sdk.ke r0 = io.didomi.sdk.ke.f66331a
                if (r2 != r0) goto L3d
            L3b:
                r0 = 1
                goto L3e
            L3d:
                r0 = 0
            L3e:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.preferences.ctv.TVPreferencesDialogActivity.b.invoke():java.lang.Boolean");
        }
    }

    private final void A() {
        u6 u6Var = this.f67290n;
        if (u6Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingMenu");
            u6Var = null;
        }
        final Button button = u6Var.f67969e;
        Intrinsics.checkNotNull(button);
        km.a(button, q().I1());
        button.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.preferences.ctv.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TVPreferencesDialogActivity.d(this.f67300a, view);
            }
        });
        button.setOnKeyListener(new View.OnKeyListener() { // from class: io.didomi.sdk.preferences.ctv.i
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
                return TVPreferencesDialogActivity.a(button, view, i10, keyEvent);
            }
        });
        button.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.preferences.ctv.j
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                TVPreferencesDialogActivity.a(this.f67302a, view, z10);
            }
        });
        button.setText(q().J1());
    }

    private final void B() {
        u6 u6Var = this.f67290n;
        if (u6Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingMenu");
            u6Var = null;
        }
        Button button = u6Var.f67968d;
        Intrinsics.checkNotNull(button);
        km.a(button, q().p0());
        button.setOnClickListener(this.f67280d);
        button.setText(q().n0());
    }

    private final void C() {
        u6 u6Var = this.f67290n;
        if (u6Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingMenu");
            u6Var = null;
        }
        final Button button = u6Var.f67970f;
        if (!t().c0()) {
            Intrinsics.checkNotNull(button);
            button.setVisibility(8);
            return;
        }
        Intrinsics.checkNotNull(button);
        km.a(button, t().P0());
        button.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.preferences.ctv.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TVPreferencesDialogActivity.e(this.f67293a, view);
            }
        });
        button.setOnKeyListener(new View.OnKeyListener() { // from class: io.didomi.sdk.preferences.ctv.e
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
                return TVPreferencesDialogActivity.b(button, view, i10, keyEvent);
            }
        });
        button.setVisibility(0);
        button.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.preferences.ctv.f
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                TVPreferencesDialogActivity.b(this.f67298a, view, z10);
            }
        });
        button.setText(t().T0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(TVPreferencesDialogActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.o();
    }

    private final void y() {
        u6 u6Var = this.f67290n;
        if (u6Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingMenu");
            u6Var = null;
        }
        Button button = u6Var.f67966b;
        if (q().U()) {
            Intrinsics.checkNotNull(button);
            button.setVisibility(8);
            return;
        }
        Intrinsics.checkNotNull(button);
        km.a(button, q().z(), q().q(), null, false, null, 0, null, null, 252, null);
        button.setOnClickListener(this.f67281e);
        button.setVisibility(0);
        button.setText(q().z());
    }

    private final void z() {
        u6 u6Var = this.f67290n;
        if (u6Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingMenu");
            u6Var = null;
        }
        Button button = u6Var.f67967c;
        if (q().U()) {
            Intrinsics.checkNotNull(button);
            button.setVisibility(8);
            return;
        }
        Intrinsics.checkNotNull(button);
        km.a(button, q().O(), q().N(), null, false, null, 0, null, null, 252, null);
        button.setOnClickListener(this.f67282f);
        button.setVisibility(0);
        button.setText(q().O());
    }

    @Override // io.didomi.sdk.ia
    public void d() {
        u6 u6Var = this.f67290n;
        if (u6Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingMenu");
            u6Var = null;
        }
        u6Var.f67969e.requestFocus();
        a(this, true, true, false, 4, null);
        a(false);
    }

    @Override // io.didomi.sdk.ia
    public void f() {
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        kotlin.m mVar;
        super.onCreate(bundle);
        q2 q2VarA = q2.a(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(q2VarA, "inflate(...)");
        this.f67289m = q2VarA;
        q2 q2Var = null;
        if (q2VarA == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            q2VarA = null;
        }
        u6 u6VarA = u6.a(q2VarA.getRoot());
        Intrinsics.checkNotNullExpressionValue(u6VarA, "bind(...)");
        this.f67290n = u6VarA;
        s2 component$android_release = Didomi.Companion.getInstance().getComponent$android_release();
        if (component$android_release != null) {
            component$android_release.a(this);
            mVar = kotlin.m.f77947a;
        } else {
            mVar = null;
        }
        if (mVar == null) {
            Log.w$default("Didomi SDK is not correctly initialized, preferences cannot be displayed", null, 2, null);
            finish();
            return;
        }
        getWindow().setBackgroundDrawable(new InsetDrawable((Drawable) new ColorDrawable(ContextCompat.getColor(this, R.color.didomi_tv_background_a)), 0, 0, 0, 0));
        q2 q2Var2 = this.f67289m;
        if (q2Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            q2Var2 = null;
        }
        setContentView(q2Var2.getRoot());
        q2 q2Var3 = this.f67289m;
        if (q2Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            q2Var = q2Var3;
        }
        View viewCtvPreferencesBackground = q2Var.f67332e;
        Intrinsics.checkNotNullExpressionValue(viewCtvPreferencesBackground, "viewCtvPreferencesBackground");
        a(viewCtvPreferencesBackground);
        getOnBackPressedDispatcher().addCallback(this, this.f67284h);
        getSupportFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() { // from class: io.didomi.sdk.preferences.ctv.g
            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final void onBackStackChanged() {
                this.f67299a.u();
            }
        });
        mh mhVarQ = q();
        mhVarQ.w1();
        mhVarQ.g1();
        mhVarQ.V0();
        mhVarQ.O0();
        A();
        C();
        y();
        z();
        B();
        v();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        u6 u6Var = this.f67290n;
        if (u6Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingMenu");
            u6Var = null;
        }
        u6Var.f67969e.setOnFocusChangeListener(null);
        u6Var.f67970f.setOnFocusChangeListener(null);
        if (this.f67287k != null) {
            s().e();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(TVPreferencesDialogActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.q().Y0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(TVPreferencesDialogActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.q().b1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(TVPreferencesDialogActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.q().h1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(TVPreferencesDialogActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.b(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void l() {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        Fragment fragment = (Fragment) b0.lastOrNull((List) fragments);
        if (fragment == 0) {
            return;
        }
        if (fragment instanceof tk) {
            ((tk) fragment).a();
            return;
        }
        View view = fragment.getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view;
        viewGroup.setDescendantFocusability(131072);
        viewGroup.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        if (getSupportFragmentManager().getFragments().isEmpty()) {
            finish();
        }
    }

    private final void n() {
        a(this, false, true, false, 5, null);
        a(true);
        u6 u6Var = this.f67290n;
        if (u6Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingMenu");
            u6Var = null;
        }
        u6Var.f67969e.clearFocus();
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("TVPurposesFragment");
        kh khVar = fragmentFindFragmentByTag instanceof kh ? (kh) fragmentFindFragmentByTag : null;
        if (khVar != null) {
            khVar.a();
        }
    }

    private final void o() {
        if (t().c0()) {
            a(this, false, false, true, 3, null);
            a(true);
            u6 u6Var = this.f67290n;
            if (u6Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingMenu");
                u6Var = null;
            }
            u6Var.f67970f.clearFocus();
            Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("io.didomi.dialog.VENDORS");
            gk gkVar = fragmentFindFragmentByTag instanceof gk ? (gk) fragmentFindFragmentByTag : null;
            if (gkVar != null) {
                gkVar.a();
            }
        }
    }

    private final boolean r() {
        return ((Boolean) this.f67283g.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        q2 q2Var = null;
        if (getSupportFragmentManager().getFragments().size() > 1) {
            b(false);
            g();
            q2 q2Var2 = this.f67289m;
            if (q2Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                q2Var2 = null;
            }
            q2Var2.getRoot().postDelayed(new Runnable() { // from class: io.didomi.sdk.preferences.ctv.k
                @Override // java.lang.Runnable
                public final void run() {
                    TVPreferencesDialogActivity.d(this.f67303a);
                }
            }, 300L);
        } else {
            q2 q2Var3 = this.f67289m;
            if (q2Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                q2Var3 = null;
            }
            q2Var3.getRoot().postDelayed(new Runnable() { // from class: io.didomi.sdk.preferences.ctv.l
                @Override // java.lang.Runnable
                public final void run() {
                    TVPreferencesDialogActivity.e(this.f67304a);
                }
            }, 300L);
            q2 q2Var4 = this.f67289m;
            if (q2Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                q2Var4 = null;
            }
            FrameLayout containerCtvPreferencesPrimary = q2Var4.f67329b;
            Intrinsics.checkNotNullExpressionValue(containerCtvPreferencesPrimary, "containerCtvPreferencesPrimary");
            containerCtvPreferencesPrimary.setVisibility(0);
            h();
        }
        q2 q2Var5 = this.f67289m;
        if (q2Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            q2Var = q2Var5;
        }
        q2Var.getRoot().post(new Runnable() { // from class: io.didomi.sdk.preferences.ctv.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f67305a.l();
            }
        });
    }

    private final void v() {
        if (r() && t().c0()) {
            b();
        } else {
            d();
        }
    }

    private final void w() {
        if (isFinishing()) {
            return;
        }
        a(this, true, true, false, 4, null);
        a(false);
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("TVPurposesFragment");
        if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isVisible()) {
            q().g2();
            getSupportFragmentManager().beginTransaction().replace(R.id.container_ctv_preferences_primary, new kh(), "TVPurposesFragment").commit();
        }
    }

    private final void x() {
        if (!t().c0() || isFinishing()) {
            return;
        }
        a(this, true, false, true, 2, null);
        a(false);
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("io.didomi.dialog.VENDORS");
        if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isVisible()) {
            t().U0();
            getSupportFragmentManager().beginTransaction().replace(R.id.container_ctv_preferences_primary, new gk(), "io.didomi.dialog.VENDORS").commit();
        }
    }

    @NotNull
    public final ba p() {
        ba baVar = this.f67288l;
        if (baVar != null) {
            return baVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationManager");
        return null;
    }

    @NotNull
    public final mh q() {
        mh mhVar = this.f67285i;
        if (mhVar != null) {
            return mhVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("purposesModel");
        return null;
    }

    @NotNull
    public final uk s() {
        uk ukVar = this.f67287k;
        if (ukVar != null) {
            return ukVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiProvider");
        return null;
    }

    @NotNull
    public final ik t() {
        ik ikVar = this.f67286j;
        if (ikVar != null) {
            return ikVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vendorsModel");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(Button this_apply, View view, int i10, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        if (i10 != 22) {
            return false;
        }
        if (keyEvent.getAction() == 1) {
            this_apply.performClick();
        }
        return true;
    }

    @Override // io.didomi.sdk.jf
    public void b() {
        u6 u6Var = this.f67290n;
        if (u6Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingMenu");
            u6Var = null;
        }
        u6Var.f67970f.requestFocus();
        a(this, true, false, true, 2, null);
        a(false);
    }

    @Override // io.didomi.sdk.jf
    public void c() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(TVPreferencesDialogActivity this$0, View view, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z10) {
            if (view == null || !view.isActivated()) {
                this$0.w();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(TVPreferencesDialogActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(TVPreferencesDialogActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        q2 q2Var = this$0.f67289m;
        if (q2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            q2Var = null;
        }
        FrameLayout containerCtvPreferencesPrimary = q2Var.f67329b;
        Intrinsics.checkNotNullExpressionValue(containerCtvPreferencesPrimary, "containerCtvPreferencesPrimary");
        containerCtvPreferencesPrimary.setVisibility(8);
    }

    static /* synthetic */ void a(TVPreferencesDialogActivity tVPreferencesDialogActivity, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            z12 = false;
        }
        tVPreferencesDialogActivity.a(z10, z11, z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(Button this_apply, View view, int i10, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        if (i10 != 22) {
            return false;
        }
        if (keyEvent.getAction() == 1) {
            this_apply.performClick();
        }
        return true;
    }

    private final void a(boolean z10, boolean z11, boolean z12) {
        boolean z13 = false;
        int i10 = z10 ? 0 : 2;
        u6 u6Var = this.f67290n;
        q2 q2Var = null;
        if (u6Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingMenu");
            u6Var = null;
        }
        u6Var.f67969e.setActivated(z11);
        u6Var.f67969e.setFocusable(z10 || !z12);
        u6Var.f67969e.setFocusableInTouchMode(z10 || !z12);
        u6Var.f67970f.setActivated(t().c0() && z12);
        u6Var.f67970f.setFocusable(t().c0() && (z10 || !z11));
        Button button = u6Var.f67970f;
        if (t().c0() && (z10 || !z11)) {
            z13 = true;
        }
        button.setFocusableInTouchMode(z13);
        u6Var.f67969e.setImportantForAccessibility(i10);
        u6Var.f67970f.setImportantForAccessibility(t().c0() ? i10 : 2);
        u6Var.f67968d.setImportantForAccessibility(i10);
        u6Var.f67966b.setImportantForAccessibility(i10);
        u6Var.f67967c.setImportantForAccessibility(i10);
        q2 q2Var2 = this.f67289m;
        if (q2Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            q2Var = q2Var2;
        }
        q2Var.f67331d.getRoot().setImportantForAccessibility(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(TVPreferencesDialogActivity this$0, View view, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z10) {
            if (view == null || !view.isActivated()) {
                this$0.x();
            }
        }
    }

    private final void b(boolean z10) {
        u6 u6Var = this.f67290n;
        if (u6Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingMenu");
            u6Var = null;
        }
        u6Var.f67969e.setEnabled(z10);
        u6Var.f67970f.setEnabled(t().c0() && z10);
        u6Var.f67968d.setEnabled(z10);
        u6Var.f67966b.setEnabled(z10);
        u6Var.f67967c.setEnabled(z10);
    }

    private final void a(boolean z10) {
        q2 q2Var = this.f67289m;
        if (q2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            q2Var = null;
        }
        q2Var.f67329b.setImportantForAccessibility(z10 ? 0 : 4);
    }
}
