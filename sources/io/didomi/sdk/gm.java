package io.didomi.sdk;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import io.didomi.sdk.view.mobile.DidomiToggle;
import io.didomi.sdk.vl;
import io.didomi.sdk.zl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class gm extends hm {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final e6 f65931c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm(@NotNull ok themeProvider, @NotNull e6 binding) {
        super(themeProvider, binding);
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f65931c = binding;
    }

    public final void a(@NotNull vl.e vendor, @NotNull DidomiToggle.a toggleCallback, @NotNull oc.a detailedInfoCallback) {
        b bVar;
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(toggleCallback, "toggleCallback");
        Intrinsics.checkNotNullParameter(detailedInfoCallback, "detailedInfoCallback");
        super.a(vendor);
        vl.e.b bVarI = vendor.i();
        if (bVarI == null) {
            bVarI = (vl.e.b) detailedInfoCallback.invoke();
            vendor.a(bVarI);
        }
        if (vendor.h()) {
            this.f65931c.f65618b.setColorFilter(b().j());
        } else {
            AppCompatImageView imageVendorItem = this.f65931c.f65618b;
            Intrinsics.checkNotNullExpressionValue(imageVendorItem, "imageVendorItem");
            imageVendorItem.setVisibility(8);
        }
        TextView textView = this.f65931c.f65619c;
        Intrinsics.checkNotNull(textView);
        nk.a(textView, b().i().c());
        textView.setText(bVarI.d());
        final DidomiToggle didomiToggle = this.f65931c.f65620d;
        didomiToggle.setAnimate(false);
        didomiToggle.setCallback(null);
        if (bVarI.c() == null) {
            Intrinsics.checkNotNull(didomiToggle);
            didomiToggle.setVisibility(8);
            bVar = null;
        } else {
            didomiToggle.setHasMiddleState(bVarI.b());
            DidomiToggle.State stateC = bVarI.c();
            Intrinsics.checkNotNull(stateC, "null cannot be cast to non-null type io.didomi.sdk.view.mobile.DidomiToggle.State");
            didomiToggle.setState(stateC);
            Intrinsics.checkNotNull(didomiToggle);
            bVar = null;
            km.a(didomiToggle, bVarI.a(), vendor.f().get(didomiToggle.getState().ordinal()), vendor.g().get(didomiToggle.getState().ordinal()), false, null, 0, Integer.valueOf(vendor.d()), null, 184, null);
            didomiToggle.setImportantForAccessibility(1);
            didomiToggle.setVisibility(0);
            didomiToggle.setCallback(toggleCallback);
            didomiToggle.post(new Runnable() { // from class: io.didomi.sdk.jo
                @Override // java.lang.Runnable
                public final void run() {
                    gm.a(didomiToggle);
                }
            });
        }
        View view = this.itemView;
        String strA = bVarI.a();
        String strE = vendor.e();
        int iD = vendor.d();
        b bVar2 = vendor.h() ? b.f65290b : bVar;
        Intrinsics.checkNotNull(view);
        km.a(view, strA, strE, null, false, null, 0, Integer.valueOf(iD), bVar2, 52, null);
    }

    public final void b(@NotNull final vl.e data, @NotNull final zl.a callback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.lo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                gm.a(this.f66518a, callback, data, view);
            }
        });
    }

    public final void d() {
        this.f65931c.f65620d.setClickable(!c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(DidomiToggle this_apply) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this_apply.setAnimate(true);
    }

    public final void a(@NotNull vl.e vendor, @NotNull DidomiToggle.State state) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(state, "state");
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        vl.e.b bVarI = vendor.i();
        km.a(itemView, bVarI != null ? bVarI.a() : null, vendor.g().get(state.ordinal()));
    }

    public final void a(@NotNull final vl.e data, @NotNull final zl.a callback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (data.h()) {
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.ko
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    gm.a(callback, data, view);
                }
            });
            this.itemView.setClickable(true);
        } else {
            this.itemView.setOnClickListener(null);
            this.itemView.setClickable(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(zl.a callback, vl.e data, View view) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(data, "$data");
        callback.b(data.j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(gm this$0, zl.a callback, vl.e data, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(data, "$data");
        if (this$0.c()) {
            zl.a.C0931a.a(callback, null, 1, null);
        } else if (data.h()) {
            callback.b(data.j());
        }
    }
}
