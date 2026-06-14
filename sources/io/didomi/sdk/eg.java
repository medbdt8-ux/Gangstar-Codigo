package io.didomi.sdk;

import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.didomi.sdk.cg;
import io.didomi.sdk.vf;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class eg extends gg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final r4 f65638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private t6 f65639b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg(@NotNull r4 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f65638a = binding;
    }

    public final void a(@NotNull final cg.f consent, @NotNull final vf.a callback) {
        Intrinsics.checkNotNullParameter(consent, "consent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.f65639b != null) {
            b(consent, callback);
            return;
        }
        ViewStub viewStub = this.f65638a.f67478b;
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: io.didomi.sdk.sn
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                eg.a(this.f67701a, consent, callback, viewStub2, view);
            }
        });
        viewStub.setLayoutResource(R.layout.didomi_view_tv_item_switch);
        viewStub.inflate();
    }

    private final void b(final cg.f fVar, final vf.a aVar) {
        final t6 t6Var = this.f65639b;
        if (t6Var != null) {
            t6Var.f67800d.setText(fVar.h());
            TextView textView = t6Var.f67799c;
            textView.setText(fVar.g());
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(!kotlin.text.j.isBlank(fVar.g()) ? 0 : 8);
            t6Var.f67798b.setText(fVar.f());
            ConstraintLayout root = t6Var.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            km.a(root, fVar.c());
            t6Var.getRoot().setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.tn
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    eg.a(fVar, aVar, view);
                }
            });
            final String strE = fVar.e();
            if (strE != null) {
                t6Var.getRoot().post(new Runnable() { // from class: io.didomi.sdk.un
                    @Override // java.lang.Runnable
                    public final void run() {
                        eg.a(t6Var, strE);
                    }
                });
                fVar.a(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(eg this$0, cg.f consent, vf.a callback, ViewStub viewStub, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(consent, "$consent");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        this$0.f65639b = t6.a(view);
        this$0.b(consent, callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(cg.f statusSwitch, vf.a callback, View view) {
        Intrinsics.checkNotNullParameter(statusSwitch, "$statusSwitch");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        boolean z10 = !statusSwitch.i();
        if (statusSwitch.d()) {
            callback.a(z10);
        } else {
            callback.b(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(t6 this_apply, String state) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(state, "$state");
        ConstraintLayout root = this_apply.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        km.a(root, null, state);
    }
}
