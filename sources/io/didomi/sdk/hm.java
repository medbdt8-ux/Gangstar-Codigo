package io.didomi.sdk;

import androidx.annotation.CallSuper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class hm extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final ok f66007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f66008b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm(@NotNull ok themeProvider, @NotNull ViewBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f66007a = themeProvider;
    }

    public final boolean a() {
        return this.f66008b;
    }

    @NotNull
    protected final ok b() {
        return this.f66007a;
    }

    public final boolean c() {
        return ((double) this.itemView.getY()) < ((double) this.itemView.getHeight()) * 0.7d;
    }

    @CallSuper
    public final void a(@NotNull vl data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f66008b = data.b();
    }
}
