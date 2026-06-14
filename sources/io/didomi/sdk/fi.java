package io.didomi.sdk;

import android.content.Context;
import android.widget.TextView;
import io.didomi.sdk.vendors.ctv.model.TVDataProcessingLegalType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class fi extends ti {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f65756e = new a(null);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    @Override // io.didomi.sdk.ti
    @NotNull
    public TVDataProcessingLegalType e() {
        return TVDataProcessingLegalType.ADDITIONAL;
    }

    @Override // io.didomi.sdk.ti
    public void h() {
    }

    @Override // io.didomi.sdk.ti
    public void j() {
        p3 p3VarB = b();
        TextView textView = p3VarB != null ? p3VarB.f67197g : null;
        if (textView == null) {
            return;
        }
        textView.setText(f().f0());
    }

    @Override // io.didomi.sdk.ti
    public void l() {
        p3 p3VarB = b();
        TextView textView = p3VarB != null ? p3VarB.f67198h : null;
        if (textView == null) {
            return;
        }
        String upperCase = f().i().toUpperCase(f().q0());
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        textView.setText(upperCase);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        s2 component$android_release = Didomi.Companion.getInstance().getComponent$android_release();
        if (component$android_release != null) {
            component$android_release.a(this);
        }
        super.onAttach(context);
    }
}
