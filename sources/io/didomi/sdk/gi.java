package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.mi;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class gi extends RecyclerView.Adapter<oi> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final List<mi> f65909a;

    /* JADX WARN: Multi-variable type inference failed */
    public gi(@NotNull List<? extends mi> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f65909a = list;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f65909a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        return this.f65909a.get(i10).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        return this.f65909a.get(i10).b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull oi holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ni) {
            mi miVar = this.f65909a.get(i10);
            Intrinsics.checkNotNull(miVar, "null cannot be cast to non-null type io.didomi.sdk.vendors.ctv.model.TVVendorAdditionalInfoItem.Title");
            ((ni) holder).a((mi.d) miVar);
        } else if (holder instanceof hi) {
            mi miVar2 = this.f65909a.get(i10);
            Intrinsics.checkNotNull(miVar2, "null cannot be cast to non-null type io.didomi.sdk.vendors.ctv.model.TVVendorAdditionalInfoItem.Description");
            ((hi) holder).a((mi.a) miVar2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public oi onCreateViewHolder(@NotNull ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == 1) {
            k5 k5VarA = k5.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(k5VarA, "inflate(...)");
            return new li(k5VarA);
        }
        if (i10 == 2) {
            l5 l5VarA = l5.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(l5VarA, "inflate(...)");
            return new ni(l5VarA);
        }
        if (i10 == 3) {
            i5 i5VarA = i5.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(i5VarA, "inflate(...)");
            return new hi(i5VarA);
        }
        if (i10 == 4) {
            j5 j5VarA = j5.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(j5VarA, "inflate(...)");
            return new ii(j5VarA);
        }
        throw new ClassCastException("Unknown viewType " + i10);
    }
}
