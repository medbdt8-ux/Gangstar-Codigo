package io.didomi.sdk;

import android.view.View;
import io.didomi.sdk.cg;
import io.didomi.sdk.vf;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class wf extends gg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final q4 f68352a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf(@NotNull q4 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f68352a = binding;
    }

    public final void a(@NotNull final vf.a callback, @NotNull cg.a link) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(link, "link");
        this.f68352a.f67339b.setText(link.d());
        View view = this.itemView;
        Intrinsics.checkNotNull(view);
        km.a(view, link.c());
        view.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.jr
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                wf.a(callback, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(vf.a callback, View view) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        callback.a();
    }
}
