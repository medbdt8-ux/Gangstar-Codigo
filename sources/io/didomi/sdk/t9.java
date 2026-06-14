package io.didomi.sdk;

import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import io.didomi.sdk.oc;
import io.didomi.sdk.uk;
import io.didomi.sdk.v0;
import io.didomi.sdk.y0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class t9 implements uk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f67808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final kotlinx.coroutines.flow.m f67809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final kotlinx.coroutines.flow.m f67810c;

    public t9(@NotNull n0 configurationRepository) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        this.f67808a = configurationRepository;
        Boolean bool = Boolean.FALSE;
        this.f67809b = StateFlowKt.MutableStateFlow(bool);
        this.f67810c = StateFlowKt.MutableStateFlow(bool);
    }

    @Override // io.didomi.sdk.uk
    public boolean a() {
        return uk.a.d(this);
    }

    @Override // io.didomi.sdk.uk
    public void b() {
        uk.a.e(this);
    }

    @Override // io.didomi.sdk.uk
    @NotNull
    public kotlinx.coroutines.flow.u c() {
        return uk.a.a(this);
    }

    @Override // io.didomi.sdk.uk
    @NotNull
    public kotlinx.coroutines.flow.m d() {
        return this.f67810c;
    }

    @Override // io.didomi.sdk.uk
    public void e() {
        uk.a.f(this);
    }

    @Override // io.didomi.sdk.uk
    @NotNull
    public kotlinx.coroutines.flow.u f() {
        return uk.a.b(this);
    }

    @Override // io.didomi.sdk.uk
    public boolean g() {
        return uk.a.c(this);
    }

    @Override // io.didomi.sdk.uk
    @NotNull
    public kotlinx.coroutines.flow.m h() {
        return this.f67809b;
    }

    private final boolean b(FragmentActivity fragmentActivity) {
        return fragmentActivity.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED);
    }

    @Override // io.didomi.sdk.uk
    public boolean a(@NotNull SharedPreferences sharedPreferences) {
        return uk.a.a(this, sharedPreferences);
    }

    @Override // io.didomi.sdk.uk
    public void a(@NotNull FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (g()) {
            return;
        }
        if (b(activity)) {
            if (o0.k(this.f67808a)) {
                v0.a aVar = v0.f68137i;
                FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                aVar.a(supportFragmentManager);
            } else {
                y0.a aVar2 = y0.f68483h;
                FragmentManager supportFragmentManager2 = activity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                aVar2.a(supportFragmentManager2);
            }
            uk.a.a(this, activity);
            return;
        }
        Log.w$default("Activity is not resumed, cannot show notice.", null, 2, null);
    }

    @Override // io.didomi.sdk.uk
    public void a(@NotNull FragmentActivity activity, @NotNull ke subScreenType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(subScreenType, "subScreenType");
        if (a()) {
            return;
        }
        if (b(activity)) {
            oc.a aVar = oc.f67039k;
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            aVar.a(supportFragmentManager, subScreenType);
            uk.a.a(this, activity, subScreenType);
            return;
        }
        Log.w$default("Activity is not resumed, cannot show preferences.", null, 2, null);
    }
}
