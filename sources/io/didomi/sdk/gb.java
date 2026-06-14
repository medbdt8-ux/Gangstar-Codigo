package io.didomi.sdk;

import android.view.View;
import android.widget.TextView;
import io.didomi.sdk.eb;
import io.didomi.sdk.view.mobile.DidomiToggle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class gb extends mc {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f65891e = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final z3 f65892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final eb.a f65893d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements DidomiToggle.a {
        b() {
        }

        @Override // io.didomi.sdk.view.mobile.DidomiToggle.a
        public void a(@NotNull DidomiToggle toggle, @NotNull DidomiToggle.State state) {
            Intrinsics.checkNotNullParameter(toggle, "toggle");
            Intrinsics.checkNotNullParameter(state, "state");
            gb.this.f65893d.a(state);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(@NotNull z3 binding, @NotNull eb.a callbacks, @NotNull ok themeProvider) {
        super(binding, themeProvider);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        this.f65892c = binding;
        this.f65893d = callbacks;
    }

    public final void b(@NotNull qb data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.i()) {
            return;
        }
        final DidomiToggle didomiToggle = this.f65892c.f68572b;
        didomiToggle.setCallback(null);
        if (didomiToggle.getState() != data.j()) {
            didomiToggle.setAnimate(false);
            didomiToggle.setState(data.j());
            didomiToggle.post(new Runnable() { // from class: io.didomi.sdk.go
                @Override // java.lang.Runnable
                public final void run() {
                    gb.a(didomiToggle);
                }
            });
        }
        didomiToggle.setVisibility(0);
        didomiToggle.setCallback(new b());
        int iOrdinal = data.j().ordinal();
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        km.a(itemView, data.f(), data.g().get(iOrdinal), data.h().get(iOrdinal), data.d(), data.e(), 0, null, io.didomi.sdk.b.f65291c, 96, null);
        if (data.d()) {
            data.a(false);
        }
    }

    public final void a(@NotNull qb data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.a((ob) data);
        final z3 z3Var = this.f65892c;
        TextView textView = z3Var.f68573c;
        Intrinsics.checkNotNull(textView);
        nk.a(textView, b().i().o());
        textView.setText(data.b());
        if (!data.i()) {
            z3Var.f68572b.setImportantForAccessibility(2);
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.fo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    gb.a(z3Var, view);
                }
            });
            b(data);
            return;
        }
        DidomiToggle switchHolderPurposeBulk = z3Var.f68572b;
        Intrinsics.checkNotNullExpressionValue(switchHolderPurposeBulk, "switchHolderPurposeBulk");
        switchHolderPurposeBulk.setVisibility(8);
        this.itemView.setOnClickListener(null);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        km.c(itemView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(z3 this_apply, View view) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this_apply.f68572b.toggleState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(DidomiToggle this_apply) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this_apply.setAnimate(true);
    }
}
