package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.cg;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class vf extends RecyclerView.Adapter<gg> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final a f68231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final List<cg> f68232b;

    public interface a {
        void a();

        void a(int i10);

        void a(boolean z10);

        void b(boolean z10);
    }

    public vf(@NotNull a callback, @NotNull List<cg> list) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(list, "list");
        this.f68231a = callback;
        this.f68232b = list;
        setHasStableIds(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(vf this$0, int i10, View view, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z10) {
            this$0.f68231a.a(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(vf this$0, int i10, View view, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z10) {
            this$0.f68231a.a(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f68232b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        return this.f68232b.get(i10).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        return this.f68232b.get(i10).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(View this_apply) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this_apply.requestFocus();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10, List list) {
        onBindViewHolder((gg) viewHolder, i10, (List<Object>) list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public gg onCreateViewHolder(@NotNull ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (i10) {
            case 1:
                t4 t4VarA = t4.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(t4VarA, "inflate(...)");
                return new bg(t4VarA);
            case 2:
                v4 v4VarA = v4.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(v4VarA, "inflate(...)");
                return new fg(v4VarA);
            case 3:
                s4 s4VarA = s4.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(s4VarA, "inflate(...)");
                return new xf(s4VarA);
            case 4:
                q4 q4VarA = q4.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(q4VarA, "inflate(...)");
                return new wf(q4VarA);
            case 5:
                u4 u4VarA = u4.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(u4VarA, "inflate(...)");
                return new dg(u4VarA);
            case 6:
                r4 r4VarA = r4.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(r4VarA, "inflate(...)");
                return new eg(r4VarA);
            case 7:
            default:
                throw new ClassCastException("Unknown viewType " + i10);
            case 8:
                g4 g4VarA = g4.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(g4VarA, "inflate(...)");
                return new yf(g4VarA);
        }
    }

    public final void a(@NotNull cg.f status) {
        Intrinsics.checkNotNullParameter(status, "status");
        Iterator<cg> it = this.f68232b.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            cg next = it.next();
            if ((next instanceof cg.f) && ((cg.f) next).d() == status.d()) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 != -1) {
            this.f68232b.set(i10, status);
            notifyItemChanged(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull gg holder, final int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof fg) {
            cg cgVar = this.f68232b.get(i10);
            Intrinsics.checkNotNull(cgVar, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeDetailItem.Title");
            ((fg) holder).a((cg.g) cgVar);
            return;
        }
        if (holder instanceof xf) {
            cg cgVar2 = this.f68232b.get(i10);
            Intrinsics.checkNotNull(cgVar2, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeDetailItem.Disclaimer");
            ((xf) holder).a((cg.b) cgVar2);
            return;
        }
        if (holder instanceof wf) {
            a aVar = this.f68231a;
            cg cgVar3 = this.f68232b.get(i10);
            Intrinsics.checkNotNull(cgVar3, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeDetailItem.ArrowLink");
            ((wf) holder).a(aVar, (cg.a) cgVar3);
            holder.itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.gr
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z10) {
                    vf.a(this.f65936a, i10, view, z10);
                }
            });
            return;
        }
        if (holder instanceof dg) {
            cg cgVar4 = this.f68232b.get(i10);
            Intrinsics.checkNotNull(cgVar4, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeDetailItem.SectionTitle");
            ((dg) holder).a((cg.e) cgVar4);
        } else if (holder instanceof eg) {
            cg cgVar5 = this.f68232b.get(i10);
            Intrinsics.checkNotNull(cgVar5, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeDetailItem.StatusSwitch");
            ((eg) holder).a((cg.f) cgVar5, this.f68231a);
            holder.itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.hr
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z10) {
                    vf.b(this.f66013a, i10, view, z10);
                }
            });
        }
    }

    public final void a(int i10) {
        notifyItemChanged(i10, Boolean.TRUE);
    }

    public void onBindViewHolder(@NotNull gg holder, int i10, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i10);
        } else {
            final View view = holder.itemView;
            view.post(new Runnable() { // from class: io.didomi.sdk.fr
                @Override // java.lang.Runnable
                public final void run() {
                    vf.a(view);
                }
            });
        }
    }
}
