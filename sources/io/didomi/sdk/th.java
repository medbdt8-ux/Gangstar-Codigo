package io.didomi.sdk;

import android.content.Intent;
import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import io.didomi.sdk.notice.ctv.TVNoticeDialogActivity;
import io.didomi.sdk.preferences.ctv.TVPreferencesDialogActivity;
import io.didomi.sdk.uk;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class th implements uk {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f67883c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final kotlinx.coroutines.flow.m f67884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final kotlinx.coroutines.flow.m f67885b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public th() {
        Boolean bool = Boolean.FALSE;
        this.f67884a = StateFlowKt.MutableStateFlow(bool);
        this.f67885b = StateFlowKt.MutableStateFlow(bool);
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
        return this.f67885b;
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
        return this.f67884a;
    }

    @Override // io.didomi.sdk.uk
    public boolean a(@NotNull SharedPreferences sharedPreferences) {
        return uk.a.a(this, sharedPreferences);
    }

    @Override // io.didomi.sdk.uk
    public void a(@NotNull FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.startActivity(new Intent(activity.getApplicationContext(), (Class<?>) TVNoticeDialogActivity.class).addFlags(0));
        uk.a.a(this, activity);
    }

    @Override // io.didomi.sdk.uk
    public void a(@NotNull FragmentActivity activity, @NotNull ke subScreenType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(subScreenType, "subScreenType");
        activity.startActivity(new Intent(activity.getApplicationContext(), (Class<?>) TVPreferencesDialogActivity.class).addFlags(0).putExtra("OPEN_SUBSCREEN", subScreenType));
        uk.a.a(this, activity, subScreenType);
    }
}
