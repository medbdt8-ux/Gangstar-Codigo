package io.didomi.sdk;

import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import io.didomi.sdk.eb;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class cc extends mc {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f65434e = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final e4 f65435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final eb.a f65436d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(@NotNull e4 binding, @NotNull eb.a callback, @NotNull ok themeProvider) {
        super(binding, themeProvider);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        this.f65435c = binding;
        this.f65436d = callback;
    }

    public final void a(@NotNull wb data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.a((ob) data);
        AppCompatButton root = this.f65435c.getRoot();
        Intrinsics.checkNotNull(root);
        km.a(root, data.b(), data.d(), null, false, null, 0, null, null, 252, null);
        w.a(root, b().i().i());
        root.setText(data.b());
        root.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.gn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                cc.a(this.f65932a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(cc this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f65436d.b();
    }
}
