package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class gc extends RecyclerView.Adapter<jc> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final List<fc> f65895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final ok f65896b;

    public gc(@NotNull List<fc> list, @NotNull ok themeProvider) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        this.f65895a = list;
        this.f65896b = themeProvider;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f65895a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        return this.f65895a.get(i10).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull jc holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.a(this.f65895a.get(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public jc onCreateViewHolder(@NotNull ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        f4 f4VarA = f4.a(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(f4VarA, "inflate(...)");
        return new jc(f4VarA, this.f65896b);
    }
}
