package io.didomi.sdk;

import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import io.didomi.sdk.om;
import io.didomi.sdk.uk;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class sm implements uk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final kotlinx.coroutines.flow.m f67698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final kotlinx.coroutines.flow.m f67699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private tm f67700c;

    public sm() {
        Boolean bool = Boolean.FALSE;
        this.f67698a = StateFlowKt.MutableStateFlow(bool);
        this.f67699b = StateFlowKt.MutableStateFlow(bool);
    }

    public final void a(@Nullable tm tmVar) {
        this.f67700c = tmVar;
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
        return this.f67699b;
    }

    @Override // io.didomi.sdk.uk
    public void e() {
        tm tmVar;
        tm tmVar2;
        uk.a.f(this);
        if (!((Boolean) c().getValue()).booleanValue() || (tmVar = this.f67700c) == null || !tmVar.c() || (tmVar2 = this.f67700c) == null) {
            return;
        }
        tmVar2.g();
    }

    @Override // io.didomi.sdk.uk
    @NotNull
    public kotlinx.coroutines.flow.u f() {
        return uk.a.b(this);
    }

    @Override // io.didomi.sdk.uk
    public boolean g() {
        tm tmVar;
        return uk.a.c(this) && (tmVar = this.f67700c) != null && tmVar.b() && !tmVar.c();
    }

    @Override // io.didomi.sdk.uk
    @NotNull
    public kotlinx.coroutines.flow.m h() {
        return this.f67698a;
    }

    public final boolean i() {
        return uk.a.d(this);
    }

    @Override // io.didomi.sdk.uk
    public void a(@NotNull FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (g()) {
            return;
        }
        uk.a.a(this, activity);
        om.a aVar = om.f67157j;
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        om.a.a(aVar, supportFragmentManager, null, 2, null);
    }

    @Override // io.didomi.sdk.uk
    public void a(@NotNull FragmentActivity activity, @NotNull ke subScreenType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(subScreenType, "subScreenType");
        if (a()) {
            return;
        }
        uk.a.a(this, activity, subScreenType);
        int i10 = subScreenType == ke.f66331a ? 1 : 0;
        om.a aVar = om.f67157j;
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        aVar.a(supportFragmentManager, Integer.valueOf(i10));
    }

    @Override // io.didomi.sdk.uk
    public boolean a() {
        tm tmVar;
        return (uk.a.c(this) || uk.a.d(this)) && (tmVar = this.f67700c) != null && tmVar.c();
    }

    @Override // io.didomi.sdk.uk
    public boolean a(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        return !sharedPreferences.getBoolean("Didomi_WebSdk_Cached", false);
    }
}
