package io.didomi.sdk;

import androidx.appcompat.widget.AppCompatButton;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class yb extends mc {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f68535d = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final b4 f68536c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb(@NotNull b4 binding, @NotNull ok themeProvider) {
        super(binding, themeProvider);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        this.f68536c = binding;
    }

    public final void a(@NotNull sb data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.a((ob) data);
        AppCompatButton root = this.f68536c.getRoot();
        Intrinsics.checkNotNull(root);
        km.a(root, data.b(), data.b(), null, false, null, 0, null, null, 252, null);
        w.b(root, b().i().i());
        root.setText(data.b());
    }
}
