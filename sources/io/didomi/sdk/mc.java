package io.didomi.sdk;

import androidx.annotation.CallSuper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class mc extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final ok f66579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f66580b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc(@NotNull ViewBinding binding, @NotNull ok themeProvider) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        this.f66579a = themeProvider;
    }

    public final boolean a() {
        return this.f66580b;
    }

    @NotNull
    protected final ok b() {
        return this.f66579a;
    }

    @CallSuper
    public final void a(@NotNull ob data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f66580b = data.c();
    }
}
