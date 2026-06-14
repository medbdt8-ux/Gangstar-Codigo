package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class j2 extends RecyclerView.Adapter<k2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final a f66220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final List<h2> f66221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final ok f66222c;

    public interface a {
        void a(int i10);
    }

    public j2(@NotNull a callback, @NotNull List<h2> list, @NotNull ok themeProvider) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        this.f66220a = callback;
        this.f66221b = list;
        this.f66222c = themeProvider;
        setHasStableIds(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(j2 this$0, int i10, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f66220a.a(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f66221b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        return this.f66221b.get(i10).b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull k2 holder, final int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.a(this.f66221b.get(i10));
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.uo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j2.a(this.f68114a, i10, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public k2 onCreateViewHolder(@NotNull ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        x3 x3VarA = x3.a(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(x3VarA, "inflate(...)");
        return new k2(x3VarA, this.f66222c);
    }
}
