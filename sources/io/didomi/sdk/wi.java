package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.ij;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class wi extends RecyclerView.Adapter<mj> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final a f68357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final List<ij> f68358b;

    public interface a {
        void a();

        void a(int i10);

        void a(@NotNull String str);

        void b();

        void b(int i10);

        void c();

        void d();

        void e();

        void f();

        void g();
    }

    public wi(@NotNull a callback, @NotNull List<ij> list) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(list, "list");
        this.f68357a = callback;
        this.f68358b = list;
        setHasStableIds(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(wi this$0, int i10, View view, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z10) {
            this$0.f68357a.a(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(wi this$0, int i10, View view, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z10) {
            this$0.f68357a.a(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(wi this$0, int i10, View view, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z10) {
            this$0.f68357a.a(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(wi this$0, int i10, View view, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z10) {
            this$0.f68357a.a(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(wi this$0, int i10, View view, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z10) {
            this$0.f68357a.a(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f68358b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        return this.f68358b.get(i10).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        return this.f68358b.get(i10).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(View this_apply) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this_apply.requestFocus();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10, List list) {
        onBindViewHolder((mj) viewHolder, i10, (List<Object>) list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public mj onCreateViewHolder(@NotNull ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (i10) {
            case 1:
                s5 s5VarA = s5.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(s5VarA, "inflate(...)");
                return new hj(s5VarA);
            case 2:
                v5 v5VarA = v5.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(v5VarA, "inflate(...)");
                return new lj(v5VarA);
            case 3:
                r5 r5VarA = r5.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(r5VarA, "inflate(...)");
                return new dj(r5VarA);
            case 4:
                o5 o5VarA = o5.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(o5VarA, "inflate(...)");
                return new xi(o5VarA);
            case 5:
                u5 u5VarA = u5.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(u5VarA, "inflate(...)");
                return new kj(u5VarA);
            case 6:
                p5 p5VarA = p5.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(p5VarA, "inflate(...)");
                return new yi(p5VarA);
            case 7:
                t5 t5VarA = t5.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(t5VarA, "inflate(...)");
                return new jj(t5VarA);
            case 8:
                q5 q5VarA = q5.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(q5VarA, "inflate(...)");
                return new zi(q5VarA);
            case 9:
                u5 u5VarA2 = u5.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(u5VarA2, "inflate(...)");
                return new cj(u5VarA2);
            case 10:
                o5 o5VarA2 = o5.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(o5VarA2, "inflate(...)");
                return new bj(o5VarA2);
            case 11:
                o5 o5VarA3 = o5.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(o5VarA3, "inflate(...)");
                return new aj(o5VarA3);
            case 12:
                g4 g4VarA = g4.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(g4VarA, "inflate(...)");
                return new ej(g4VarA);
            default:
                throw new ClassCastException("Unknown viewType " + i10);
        }
    }

    public final void a(int i10) {
        notifyItemChanged(i10, Boolean.TRUE);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull mj holder, final int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof lj) {
            ij ijVar = this.f68358b.get(i10);
            Intrinsics.checkNotNull(ijVar, "null cannot be cast to non-null type io.didomi.sdk.vendors.ctv.model.TVVendorDetailItem.Title");
            ((lj) holder).a((ij.l) ijVar);
            return;
        }
        if (holder instanceof dj) {
            ij ijVar2 = this.f68358b.get(i10);
            Intrinsics.checkNotNull(ijVar2, "null cannot be cast to non-null type io.didomi.sdk.vendors.ctv.model.TVVendorDetailItem.Disclaimer");
            ((dj) holder).a((ij.g) ijVar2);
            return;
        }
        if (holder instanceof xi) {
            a aVar = this.f68357a;
            ij ijVar3 = this.f68358b.get(i10);
            Intrinsics.checkNotNull(ijVar3, "null cannot be cast to non-null type io.didomi.sdk.vendors.ctv.model.TVVendorDetailItem.ArrowLink");
            ((xi) holder).a(aVar, (ij.a) ijVar3);
            holder.itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.mr
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z10) {
                    wi.a(this.f66675a, i10, view, z10);
                }
            });
            return;
        }
        if (holder instanceof kj) {
            ij ijVar4 = this.f68358b.get(i10);
            Intrinsics.checkNotNull(ijVar4, "null cannot be cast to non-null type io.didomi.sdk.vendors.ctv.model.TVVendorDetailItem.SectionTitle");
            ((kj) holder).a((ij.k) ijVar4);
            return;
        }
        if (holder instanceof yi) {
            ij ijVar5 = this.f68358b.get(i10);
            Intrinsics.checkNotNull(ijVar5, "null cannot be cast to non-null type io.didomi.sdk.vendors.ctv.model.TVVendorDetailItem.Consent");
            ((yi) holder).a((ij.b) ijVar5, this.f68357a);
            holder.itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.nr
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z10) {
                    wi.b(this.f67008a, i10, view, z10);
                }
            });
            return;
        }
        if (holder instanceof jj) {
            ij ijVar6 = this.f68358b.get(i10);
            Intrinsics.checkNotNull(ijVar6, "null cannot be cast to non-null type io.didomi.sdk.vendors.ctv.model.TVVendorDetailItem.LegitimateInterest");
            ((jj) holder).a((ij.j) ijVar6, this.f68357a);
            holder.itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.or
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z10) {
                    wi.c(this.f67173a, i10, view, z10);
                }
            });
            return;
        }
        if (holder instanceof zi) {
            ij ijVar7 = this.f68358b.get(i10);
            Intrinsics.checkNotNull(ijVar7, "null cannot be cast to non-null type io.didomi.sdk.vendors.ctv.model.TVVendorDetailItem.Cookie");
            ((zi) holder).a((ij.c) ijVar7);
            return;
        }
        if (holder instanceof cj) {
            ij ijVar8 = this.f68358b.get(i10);
            Intrinsics.checkNotNull(ijVar8, "null cannot be cast to non-null type io.didomi.sdk.vendors.ctv.model.TVVendorDetailItem.DeviceStorageDisclosureTitle");
            ((cj) holder).a((ij.f) ijVar8);
        } else {
            if (holder instanceof bj) {
                ij ijVar9 = this.f68358b.get(i10);
                Intrinsics.checkNotNull(ijVar9, "null cannot be cast to non-null type io.didomi.sdk.vendors.ctv.model.TVVendorDetailItem.DeviceStorageDisclosure");
                ((bj) holder).a((ij.e) ijVar9, this.f68357a);
                holder.itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.pr
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z10) {
                        wi.d(this.f67278a, i10, view, z10);
                    }
                });
                return;
            }
            if (holder instanceof aj) {
                ij ijVar10 = this.f68358b.get(i10);
                Intrinsics.checkNotNull(ijVar10, "null cannot be cast to non-null type io.didomi.sdk.vendors.ctv.model.TVVendorDetailItem.DataCategory");
                ((aj) holder).a((ij.d) ijVar10, this.f68357a);
                holder.itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.qr
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z10) {
                        wi.e(this.f67434a, i10, view, z10);
                    }
                });
            }
        }
    }

    public final void a(@NotNull List<? extends ij> deviceStorageDisclosureList) {
        Intrinsics.checkNotNullParameter(deviceStorageDisclosureList, "deviceStorageDisclosureList");
        if (deviceStorageDisclosureList.isEmpty()) {
            return;
        }
        int size = this.f68358b.size() - 1;
        this.f68358b.addAll(size, deviceStorageDisclosureList);
        notifyItemRangeInserted(size, deviceStorageDisclosureList.size());
    }

    public void onBindViewHolder(@NotNull mj holder, int i10, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i10);
        } else {
            final View view = holder.itemView;
            view.post(new Runnable() { // from class: io.didomi.sdk.lr
                @Override // java.lang.Runnable
                public final void run() {
                    wi.a(view);
                }
            });
        }
    }
}
