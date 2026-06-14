package io.didomi.sdk;

import android.view.View;
import android.widget.TextView;
import io.didomi.sdk.view.mobile.DidomiToggle;
import io.didomi.sdk.vl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class am extends hm {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final c6 f65240c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am(@NotNull ok themeProvider, @NotNull c6 binding) {
        super(themeProvider, binding);
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f65240c = binding;
        this.itemView.setBackgroundColor(themeProvider.a());
    }

    public final void a(@NotNull vl.a data, @NotNull DidomiToggle.a toggleCallback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(toggleCallback, "toggleCallback");
        super.a(data);
        TextView textView = this.f65240c.f65425b;
        Intrinsics.checkNotNull(textView);
        nk.a(textView, b().i().n());
        textView.setText(data.j());
        final DidomiToggle didomiToggle = this.f65240c.f65426c;
        didomiToggle.setCallback(null);
        didomiToggle.setAnimate(false);
        didomiToggle.setState(data.i());
        didomiToggle.setHasMiddleState(data.h());
        didomiToggle.setCallback(toggleCallback);
        didomiToggle.post(new Runnable() { // from class: io.didomi.sdk.xm
            @Override // java.lang.Runnable
            public final void run() {
                am.a(didomiToggle);
            }
        });
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        km.a(itemView, data.f(), data.d().get(data.i().ordinal()), data.g().get(data.i().ordinal()), false, null, 0, null, b.f65291c, 112, null);
    }

    @NotNull
    public final DidomiToggle.State d() {
        return this.f65240c.f65426c.getState().nextState(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(DidomiToggle this_apply) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this_apply.setAnimate(true);
    }

    public final void a(@NotNull vl.a data, @NotNull DidomiToggle.State state) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(state, "state");
        String strE = data.e();
        if (strE == null && (strE = data.f()) == null) {
            return;
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        km.a(itemView, strE, data.g().get(state.ordinal()));
    }
}
