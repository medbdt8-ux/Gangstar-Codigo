package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.ai;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class uh extends RecyclerView.Adapter<ci> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final List<ai> f68075a;

    /* JADX WARN: Multi-variable type inference failed */
    public uh(@NotNull List<? extends ai> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f68075a = list;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f68075a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        return this.f68075a.get(i10).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        return this.f68075a.get(i10).b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ci holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof zh) {
            ai aiVar = this.f68075a.get(i10);
            Intrinsics.checkNotNull(aiVar, "null cannot be cast to non-null type io.didomi.sdk.userinfo.ctv.TVUserInformationList.Item");
            ((zh) holder).a((ai.c) aiVar);
        } else if (holder instanceof bi) {
            ai aiVar2 = this.f68075a.get(i10);
            Intrinsics.checkNotNull(aiVar2, "null cannot be cast to non-null type io.didomi.sdk.userinfo.ctv.TVUserInformationList.Title");
            ((bi) holder).a((ai.d) aiVar2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ci onCreateViewHolder(@NotNull ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == 0) {
            f5 f5VarA = f5.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(f5VarA, "inflate(...)");
            return new yh(f5VarA);
        }
        if (i10 == 1) {
            h5 h5VarA = h5.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(h5VarA, "inflate(...)");
            return new bi(h5VarA);
        }
        if (i10 == 2) {
            g5 g5VarA = g5.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(g5VarA, "inflate(...)");
            return new zh(g5VarA);
        }
        if (i10 == 100) {
            g4 g4VarA = g4.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(g4VarA, "inflate(...)");
            return new vh(g4VarA);
        }
        throw new ClassCastException("Unknown viewType " + i10);
    }
}
