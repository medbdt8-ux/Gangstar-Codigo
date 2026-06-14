package io.didomi.sdk;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.didomi.sdk.vendors.ctv.model.TVDataProcessingLegalType;
import io.didomi.sdk.view.mobile.DidomiToggle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class qi extends ti {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f67413e = new a(null);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(View view, int i10, KeyEvent keyEvent) {
        return i10 == 21 || i10 == 22;
    }

    @Override // io.didomi.sdk.ti
    @NotNull
    public TVDataProcessingLegalType e() {
        return TVDataProcessingLegalType.CONSENT;
    }

    @Override // io.didomi.sdk.ti
    public void h() {
        ViewStub viewStub;
        p3 p3VarB = b();
        if (p3VarB != null && (viewStub = p3VarB.f67195e) != null) {
            viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: io.didomi.sdk.mq
                @Override // android.view.ViewStub.OnInflateListener
                public final void onInflate(ViewStub viewStub2, View view) {
                    qi.a(this.f66674a, viewStub2, view);
                }
            });
            viewStub.setLayoutResource(R.layout.didomi_view_tv_item_switch);
            viewStub.inflate();
        }
        final t6 t6VarC = c();
        if (t6VarC != null) {
            t6VarC.f67800d.setText(f().F0());
            t6VarC.f67798b.setText(f().b(f().L().getValue() == DidomiToggle.State.ENABLED));
            TextView textSwitchTvItemSubtitle = t6VarC.f67799c;
            Intrinsics.checkNotNullExpressionValue(textSwitchTvItemSubtitle, "textSwitchTvItemSubtitle");
            textSwitchTvItemSubtitle.setVisibility(8);
            ConstraintLayout root = t6VarC.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            km.a(root, f().K());
            t6VarC.getRoot().setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.nq
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    qi.a(this.f67006a, t6VarC, view);
                }
            });
            t6VarC.getRoot().setOnKeyListener(new View.OnKeyListener() { // from class: io.didomi.sdk.oq
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
                    return qi.a(view, i10, keyEvent);
                }
            });
            ConstraintLayout root2 = t6VarC.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            a(root2);
        }
    }

    @Override // io.didomi.sdk.ti
    public void j() {
        p3 p3VarB = b();
        TextView textView = p3VarB != null ? p3VarB.f67197g : null;
        if (textView == null) {
            return;
        }
        textView.setText(f().g0());
    }

    @Override // io.didomi.sdk.ti
    public void l() {
        p3 p3VarB = b();
        TextView textView = p3VarB != null ? p3VarB.f67198h : null;
        if (textView == null) {
            return;
        }
        String upperCase = f().r().toUpperCase(f().q0());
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

    @Override // io.didomi.sdk.ti, io.didomi.sdk.tk
    public void a() {
        ConstraintLayout root;
        p3 p3VarB = b();
        if (p3VarB != null) {
            Context context = p3VarB.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (h1.c(context)) {
                TextView textCtvVendorDataTitle = p3VarB.f67199i;
                Intrinsics.checkNotNullExpressionValue(textCtvVendorDataTitle, "textCtvVendorDataTitle");
                km.a(textCtvVendorDataTitle, (oc.l) null, 1, (Object) null);
            } else {
                t6 t6VarC = c();
                if (t6VarC == null || (root = t6VarC.getRoot()) == null) {
                    return;
                }
                root.requestFocus();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(qi this$0, ViewStub viewStub, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a(t6.a(view));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(qi this$0, t6 this_apply, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        boolean z10 = !(this$0.f().L().getValue() == DidomiToggle.State.ENABLED);
        this$0.f().d(z10);
        this_apply.f67798b.setText(this$0.f().b(z10));
        ConstraintLayout root = this_apply.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        km.a(root, this$0.f().K());
    }
}
