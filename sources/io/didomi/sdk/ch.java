package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.of;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ch extends RecyclerView.Adapter<jh> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final a f65467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final List<of> f65468b;

    public interface a {
        void a(int i10);

        void a(@NotNull em emVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ch(@NotNull a callback, @NotNull List<? extends of> list) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(list, "list");
        this.f65467a = callback;
        this.f65468b = list;
        setHasStableIds(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(View this_apply) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this_apply.requestFocus();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f65468b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        return this.f65468b.get(i10).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        return this.f65468b.get(i10).b();
    }

    public final void a(@Nullable em emVar) {
        Iterator<of> it = this.f65468b.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            of next = it.next();
            if ((next instanceof of.f) && (emVar == null || ((of.f) next).f() == emVar)) {
                break;
            } else {
                i10++;
            }
        }
        notifyItemChanged(i10, Boolean.TRUE);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10, List list) {
        onBindViewHolder((jh) viewHolder, i10, (List<Object>) list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public jh onCreateViewHolder(@NotNull ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == 100) {
            g4 g4VarA = g4.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(g4VarA, "inflate(...)");
            return new eh(g4VarA);
        }
        if (i10 == 0) {
            i4 i4VarA = i4.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(i4VarA, "inflate(...)");
            return new fh(i4VarA);
        }
        if (i10 == 1) {
            k4 k4VarA = k4.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(k4VarA, "inflate(...)");
            return new hh(k4VarA);
        }
        if (i10 == 2) {
            j4 j4VarA = j4.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(j4VarA, "inflate(...)");
            return new gh(j4VarA);
        }
        if (i10 == 3) {
            h4 h4VarA = h4.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(h4VarA, "inflate(...)");
            return new dh(h4VarA);
        }
        if (i10 == 4) {
            l4 l4VarA = l4.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(l4VarA, "inflate(...)");
            return new ih(l4VarA);
        }
        throw new ClassCastException("Unknown viewType " + i10);
    }

    public void onBindViewHolder(@NotNull jh holder, int i10, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i10);
        } else {
            final View view = holder.itemView;
            view.post(new Runnable() { // from class: io.didomi.sdk.hn
                @Override // java.lang.Runnable
                public final void run() {
                    ch.a(view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull jh holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof dh) {
            of ofVar = this.f65468b.get(i10);
            Intrinsics.checkNotNull(ofVar, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeAdditionalInfo.AdditionalDescription");
            ((dh) holder).a((of.a) ofVar);
            return;
        }
        if (holder instanceof hh) {
            of ofVar2 = this.f65468b.get(i10);
            Intrinsics.checkNotNull(ofVar2, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeAdditionalInfo.Title");
            ((hh) holder).a((of.e) ofVar2);
        } else if (holder instanceof gh) {
            of ofVar3 = this.f65468b.get(i10);
            Intrinsics.checkNotNull(ofVar3, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeAdditionalInfo.Subtitle");
            ((gh) holder).a((of.d) ofVar3);
        } else if (holder instanceof ih) {
            a aVar = this.f65467a;
            of ofVar4 = this.f65468b.get(i10);
            Intrinsics.checkNotNull(ofVar4, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeAdditionalInfo.VendorsCount");
            ((ih) holder).a(aVar, i10, (of.f) ofVar4);
        }
    }
}
