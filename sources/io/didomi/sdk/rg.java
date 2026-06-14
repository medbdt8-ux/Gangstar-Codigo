package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.xg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class rg extends RecyclerView.Adapter<zg> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final List<xg> f67538a;

    /* JADX WARN: Multi-variable type inference failed */
    public rg(@NotNull List<? extends xg> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f67538a = list;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f67538a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        return this.f67538a.get(i10).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        return this.f67538a.get(i10).b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull zg holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof sg) {
            xg xgVar = this.f67538a.get(i10);
            Intrinsics.checkNotNull(xgVar, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeVendorsList.Content");
            ((sg) holder).a((xg.a) xgVar);
        } else if (holder instanceof yg) {
            xg xgVar2 = this.f67538a.get(i10);
            Intrinsics.checkNotNull(xgVar2, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeVendorsList.Title");
            ((yg) holder).a((xg.d) xgVar2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public zg onCreateViewHolder(@NotNull ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == 0) {
            d5 d5VarA = d5.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(d5VarA, "inflate(...)");
            return new wg(d5VarA);
        }
        if (i10 == 1) {
            e5 e5VarA = e5.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(e5VarA, "inflate(...)");
            return new yg(e5VarA);
        }
        if (i10 == 2) {
            c5 c5VarA = c5.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(c5VarA, "inflate(...)");
            return new sg(c5VarA);
        }
        if (i10 == 100) {
            g4 g4VarA = g4.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(g4VarA, "inflate(...)");
            return new tg(g4VarA);
        }
        throw new ClassCastException("Unknown viewType " + i10);
    }
}
