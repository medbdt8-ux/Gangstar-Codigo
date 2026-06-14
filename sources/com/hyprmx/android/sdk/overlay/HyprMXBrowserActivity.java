package com.hyprmx.android.sdk.overlay;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import com.hyprmx.android.sdk.annotation.RetainMethodSignature;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.s0;
import com.ironsource.C3411b4;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class HyprMXBrowserActivity extends AppCompatActivity implements u, k0, o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n0 f32022a = new n0((Context) null, false, 7);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q0 f32023b = new q0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.hyprmx.android.databinding.a f32024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j0 f32025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f32026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.hyprmx.android.sdk.webview.d f32027f;

    @Override // com.hyprmx.android.sdk.overlay.k0
    public final Object a(String str, jc.c cVar) {
        return this.f32022a.a(str, cVar);
    }

    @Override // com.hyprmx.android.sdk.overlay.k0, com.hyprmx.android.sdk.core.a
    @RetainMethodSignature
    public void createCalendarEvent(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f32022a.createCalendarEvent(data);
    }

    @Override // com.hyprmx.android.sdk.overlay.k0
    public final void d() {
        this.f32022a.f32096d = false;
    }

    @Override // com.hyprmx.android.sdk.overlay.k0
    public final void hyprMXBrowserClosed() {
        this.f32022a.hyprMXBrowserClosed();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new s(this, i10, i11, intent, null), 3, null);
    }

    public final void onCloseClicked(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (isFinishing()) {
            HyprMXLog.d("Activity already finishing.  Ignoring close click.");
            return;
        }
        j0 j0Var = this.f32025d;
        if (j0Var != null) {
            j0Var.f32074b.c();
            m0 m0Var = j0Var.f32079g;
            if (m0Var != null) {
                l0 l0Var = m0Var.f32089a.f32097e;
                if (l0Var != null) {
                    l0Var.c();
                }
                m0Var.f32089a.f32096d = false;
            }
            u uVar = j0Var.f32073a;
            if (uVar != null) {
                ((HyprMXBrowserActivity) uVar).f32022a.hyprMXBrowserClosed();
            }
            BuildersKt__Builders_commonKt.launch$default(j0Var, null, null, new z(j0Var, null), 3, null);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v0 ??, still in use, count: 1, list:
          (r13v0 ?? I:java.lang.Object) from 0x00ec: INVOKE (r0v15 ?? I:java.util.Map), (r3v10 ?? I:java.lang.Object), (r13v0 ?? I:java.lang.Object) INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v0 ??, still in use, count: 1, list:
          (r13v0 ?? I:java.lang.Object) from 0x00ec: INVOKE (r0v15 ?? I:java.util.Map), (r3v10 ?? I:java.lang.Object), (r13v0 ?? I:java.lang.Object) INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r15v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:407)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.f32024c = null;
        com.hyprmx.android.sdk.webview.d dVar = this.f32027f;
        if (dVar != null) {
            dVar.a();
        }
        this.f32027f = null;
        j0 j0Var = this.f32025d;
        if (j0Var != null) {
            Intrinsics.checkNotNullParameter("onDestroy", NotificationCompat.CATEGORY_EVENT);
            j0Var.f32076d.e("onDestroy");
        }
        j0 j0Var2 = this.f32025d;
        if (j0Var2 != null) {
            j0Var2.f32074b.destroy();
            j0Var2.f32073a = null;
            j0Var2.f32079g = null;
            j0Var2.f32078f = null;
        }
        this.f32025d = null;
        super.onDestroy();
    }

    public final void onNavigateBackClicked(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        j0 j0Var = this.f32025d;
        if (j0Var != null) {
            j0Var.s();
        }
    }

    public final void onNavigateForwardClicked(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        j0 j0Var = this.f32025d;
        if (j0Var != null) {
            j0Var.A();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        j0 j0Var = this.f32025d;
        if (j0Var != null) {
            Intrinsics.checkNotNullParameter(C3411b4.i.f36681t0, NotificationCompat.CATEGORY_EVENT);
            j0Var.f32076d.e(C3411b4.i.f36681t0);
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i10, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(i10, permissions, grantResults);
        ArrayList permissionResults = new ArrayList();
        int length = permissions.length;
        for (int i11 = 0; i11 < length; i11++) {
            permissionResults.add(new s0(grantResults[i11] == 0, permissions[i11]));
        }
        j0 j0Var = this.f32025d;
        if (j0Var != null) {
            Intrinsics.checkNotNullParameter(permissionResults, "permissionResults");
            j0Var.f32074b.a(permissionResults, i10);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        j0 j0Var = this.f32025d;
        if (j0Var != null) {
            Intrinsics.checkNotNullParameter(C3411b4.i.f36683u0, NotificationCompat.CATEGORY_EVENT);
            j0Var.f32076d.e(C3411b4.i.f36683u0);
        }
        super.onResume();
    }

    public final void onShareSheetClicked(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        j0 j0Var = this.f32025d;
        if (j0Var != null) {
            j0Var.r();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        j0 j0Var = this.f32025d;
        if (j0Var != null) {
            Intrinsics.checkNotNullParameter("onStart", NotificationCompat.CATEGORY_EVENT);
            j0Var.f32076d.e("onStart");
        }
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        j0 j0Var = this.f32025d;
        if (j0Var != null) {
            Intrinsics.checkNotNullParameter("onStop", NotificationCompat.CATEGORY_EVENT);
            j0Var.f32076d.e("onStop");
        }
        super.onStop();
    }

    @Override // com.hyprmx.android.sdk.overlay.k0, com.hyprmx.android.sdk.core.a
    @RetainMethodSignature
    public void openOutsideApplication(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f32022a.openOutsideApplication(url);
    }

    @Override // com.hyprmx.android.sdk.overlay.k0, com.hyprmx.android.sdk.core.a
    @RetainMethodSignature
    public void openShareSheet(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f32022a.openShareSheet(data);
    }

    @Override // com.hyprmx.android.sdk.overlay.k0
    public final void showHyprMXBrowser(String viewModelIdentifier) {
        Intrinsics.checkNotNullParameter(viewModelIdentifier, "viewModelIdentifier");
        this.f32022a.showHyprMXBrowser(viewModelIdentifier);
    }

    @Override // com.hyprmx.android.sdk.overlay.k0
    public final void showPlatformBrowser(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f32022a.showPlatformBrowser(url);
    }

    @Override // com.hyprmx.android.sdk.overlay.k0, com.hyprmx.android.sdk.core.a
    @RetainMethodSignature
    public void showToast(int i10) {
        this.f32022a.showToast(i10);
    }

    @Override // com.hyprmx.android.sdk.overlay.k0, com.hyprmx.android.sdk.core.a
    @RetainMethodSignature
    public void storePicture(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f32022a.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.hyprmx.android.sdk.overlay.o0
    public final void a(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f32023b.a(activity);
    }

    @Override // com.hyprmx.android.sdk.overlay.o0
    public final Object a(Context context, int i10, int i11, Intent intent, com.hyprmx.android.sdk.core.q0 q0Var, jc.c cVar) {
        return this.f32023b.a(context, i10, i11, intent, q0Var, cVar);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle, PersistableBundle persistableBundle) {
        j0 j0Var = this.f32025d;
        if (j0Var != null) {
            Intrinsics.checkNotNullParameter("onCreate", NotificationCompat.CATEGORY_EVENT);
            j0Var.f32076d.e("onCreate");
        }
        super.onCreate(bundle, persistableBundle);
    }
}
