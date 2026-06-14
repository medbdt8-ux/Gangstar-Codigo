package com.hyprmx.android.sdk.overlay;

import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.webkit.internal.AssetHelper;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.a1;
import com.hyprmx.android.sdk.utility.b1;
import com.hyprmx.android.sdk.utility.h1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes7.dex */
public final class n0 implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f32093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.hyprmx.android.sdk.calendar.f f32094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f32095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l0 f32097e;

    public n0(Context context, com.hyprmx.android.sdk.calendar.f calendarEventController, boolean z10) {
        Intrinsics.checkNotNullParameter(calendarEventController, "calendarEventController");
        this.f32093a = context;
        this.f32094b = calendarEventController;
        this.f32095c = z10;
    }

    @Override // com.hyprmx.android.sdk.overlay.k0
    public final Object a(String str, jc.c cVar) {
        Context context = this.f32093a;
        if (context == null) {
            return kotlin.m.f77947a;
        }
        com.hyprmx.android.sdk.core.x xVar = com.hyprmx.android.sdk.core.n0.f31712a.f31662i;
        b1 b1VarA = xVar != null ? xVar.f31753a.A() : null;
        if (b1VarA == null) {
            return kotlin.m.f77947a;
        }
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new a1(context, b1VarA, str, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    @Override // com.hyprmx.android.sdk.overlay.k0, com.hyprmx.android.sdk.core.a
    public final void createCalendarEvent(String data) {
        l0 l0Var;
        Intrinsics.checkNotNullParameter(data, "data");
        Context context = this.f32093a;
        if (context == null || !this.f32094b.a(context, data) || (l0Var = this.f32097e) == null) {
            return;
        }
        l0Var.b();
    }

    @Override // com.hyprmx.android.sdk.overlay.k0
    public final void d() {
        this.f32096d = false;
    }

    @Override // com.hyprmx.android.sdk.overlay.k0
    public final void hyprMXBrowserClosed() {
        l0 l0Var = this.f32097e;
        if (l0Var != null) {
            l0Var.c();
        }
    }

    @Override // com.hyprmx.android.sdk.overlay.k0, com.hyprmx.android.sdk.core.a
    public final void openOutsideApplication(String url) {
        l0 l0Var;
        Intrinsics.checkNotNullParameter(url, "url");
        Context context = this.f32093a;
        if (context == null || !h1.a(context, url) || (l0Var = this.f32097e) == null) {
            return;
        }
        l0Var.b();
    }

    @Override // com.hyprmx.android.sdk.overlay.k0, com.hyprmx.android.sdk.core.a
    public final void openShareSheet(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Context context = this.f32093a;
        if (context == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", data);
        intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
        context.startActivity(Intent.createChooser(intent, null));
        l0 l0Var = this.f32097e;
        if (l0Var != null) {
            l0Var.b();
        }
    }

    @Override // com.hyprmx.android.sdk.overlay.k0
    public final void showHyprMXBrowser(String viewModelIdentifier) {
        Intrinsics.checkNotNullParameter(viewModelIdentifier, "viewModelIdentifier");
        Context context = this.f32093a;
        if (context == null) {
            return;
        }
        com.hyprmx.android.sdk.core.x xVar = com.hyprmx.android.sdk.core.n0.f31712a.f31662i;
        com.hyprmx.android.sdk.presentation.r rVarJ = xVar != null ? xVar.f31753a.j() : null;
        if (rVarJ == null) {
            return;
        }
        if (this.f32095c && this.f32096d) {
            HyprMXLog.d("HyprMX Overlay already presented.");
            return;
        }
        com.hyprmx.android.sdk.presentation.k kVar = (com.hyprmx.android.sdk.presentation.k) rVarJ;
        Intrinsics.checkNotNullParameter(viewModelIdentifier, "viewModelIdentifier");
        j0 j0Var = (j0) kVar.f32207c.get(viewModelIdentifier);
        if (j0Var != null) {
            kVar.f32207c.remove(viewModelIdentifier);
        } else {
            com.hyprmx.android.sdk.core.js.a aVar = kVar.f32205a;
            kotlinx.coroutines.s sVar = kVar.f32206b;
            com.hyprmx.android.sdk.presentation.l lVarB = com.hyprmx.android.sdk.presentation.q.b(aVar, viewModelIdentifier);
            j0Var = new j0(null, viewModelIdentifier, aVar, sVar, lVarB, new com.hyprmx.android.sdk.mvp.b(lVarB, sVar), new q(lVarB));
            kVar.f32207c.put(viewModelIdentifier, j0Var);
        }
        String strA = j0Var.f32074b.a();
        j0Var.f32078f = context;
        j0Var.f32079g = new m0(this);
        j0Var.f32074b.q();
        Intent intent = new Intent(context, (Class<?>) HyprMXBrowserActivity.class);
        intent.putExtra("baseAdId", strA);
        intent.addFlags(268435456);
        try {
            context.startActivity(intent);
            m0 m0Var = j0Var.f32079g;
            if (m0Var != null) {
                l0 l0Var = m0Var.f32089a.f32097e;
                if (l0Var != null) {
                    l0Var.a();
                }
                m0Var.f32089a.f32096d = true;
            }
        } catch (Exception unused) {
            HyprMXLog.d("Could not launch activity");
        }
    }

    @Override // com.hyprmx.android.sdk.overlay.k0
    public final void showPlatformBrowser(String url) {
        StringBuilder sb2;
        Intrinsics.checkNotNullParameter(url, "url");
        Context context = this.f32093a;
        if (context == null) {
            return;
        }
        if (this.f32095c && this.f32096d) {
            HyprMXLog.d("HyprMX Overlay already presented.");
            return;
        }
        CustomTabsIntent customTabsIntentBuild = new CustomTabsIntent.Builder().build();
        Intrinsics.checkNotNullExpressionValue(customTabsIntentBuild, "builder.build()");
        try {
            if (context instanceof Application) {
                customTabsIntentBuild.intent.addFlags(268435456);
            }
            customTabsIntentBuild.launchUrl(context, Uri.parse(url));
            l0 l0Var = this.f32097e;
            if (l0Var != null) {
                l0Var.b();
            }
            this.f32096d = true;
        } catch (ActivityNotFoundException e10) {
            e = e10;
            sb2 = new StringBuilder("Could not find custom tab activity: ");
            sb2.append(e.getLocalizedMessage());
            HyprMXLog.d(sb2.toString());
        } catch (Exception e11) {
            e = e11;
            sb2 = new StringBuilder("Could not launch custom tab: ");
            sb2.append(e.getLocalizedMessage());
            HyprMXLog.d(sb2.toString());
        }
    }

    @Override // com.hyprmx.android.sdk.overlay.k0, com.hyprmx.android.sdk.core.a
    public final void showToast(int i10) {
        Context context = this.f32093a;
        if (context == null) {
            return;
        }
        Toast.makeText(context, context.getString(i10), 0).show();
    }

    @Override // com.hyprmx.android.sdk.overlay.k0, com.hyprmx.android.sdk.core.a
    public final void storePicture(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public /* synthetic */ n0(Context context, boolean z10, int i10) {
        this((i10 & 1) != 0 ? null : context, (i10 & 2) != 0 ? new com.hyprmx.android.sdk.calendar.f() : null, (i10 & 4) != 0 ? false : z10);
    }
}
