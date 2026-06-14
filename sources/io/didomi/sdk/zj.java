package io.didomi.sdk;

import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.uj;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class zj extends RecyclerView.Adapter<ak> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final a f68608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final List<uj> f68609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final View.OnKeyListener f68610c;

    public interface a {
        void a();

        void a(int i10);

        void a(@NotNull InternalVendor internalVendor);

        void a(boolean z10);

        void b();
    }

    static final class b extends Lambda implements oc.l {
        b() {
            super(1);
        }

        public final void a(boolean z10) {
            zj.this.f68608a.a(z10);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Boolean) obj).booleanValue());
            return kotlin.m.f77947a;
        }
    }

    static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj.h f68613b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(uj.h hVar) {
            super(0);
            this.f68613b = hVar;
        }

        public final void a() {
            zj.this.f68608a.a(this.f68613b.g());
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    static final class d extends Lambda implements oc.a {
        d() {
            super(0);
        }

        public final void a() {
            zj.this.f68608a.b();
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    public zj(@NotNull a callback, @NotNull List<uj> list) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(list, "list");
        this.f68608a = callback;
        this.f68609b = list;
        this.f68610c = new View.OnKeyListener() { // from class: io.didomi.sdk.rs
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
                return zj.a(this.f67576a, view, i10, keyEvent);
            }
        };
        setHasStableIds(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(zj this$0, int i10, View view, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z10) {
            this$0.f68608a.a(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(zj this$0, int i10, View view, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z10) {
            this$0.f68608a.a(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f68609b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        return this.f68609b.get(i10).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        return this.f68609b.get(i10).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(zj this$0, View view, int i10, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i10 != 21) {
            return false;
        }
        this$0.f68608a.a();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10, List list) {
        onBindViewHolder((ak) viewHolder, i10, (List<Object>) list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ak onCreateViewHolder(@NotNull ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (i10) {
            case 1:
                w5 w5VarA = w5.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(w5VarA, "inflate(...)");
                return new rj(w5VarA);
            case 2:
                z5 z5VarA = z5.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(z5VarA, "inflate(...)");
                return new ek(z5VarA);
            case 3:
                n5 n5VarA = n5.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(n5VarA, "inflate(...)");
                return new vi(n5VarA);
            case 4:
                y5 y5VarA = y5.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(y5VarA, "inflate(...)");
                return new dk(y5VarA);
            case 5:
                a6 a6VarA = a6.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(a6VarA, "inflate(...)");
                return new fk(a6VarA);
            case 6:
                m5 m5VarA = m5.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(m5VarA, "inflate(...)");
                return new pi(m5VarA);
            case 7:
                x5 x5VarA = x5.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(x5VarA, "inflate(...)");
                return new vj(x5VarA);
            case 8:
                g4 g4VarA = g4.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(g4VarA, "inflate(...)");
                return new qj(g4VarA);
            default:
                throw new ClassCastException("Unknown viewType " + i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(View this_apply) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this_apply.requestFocus();
    }

    public void onBindViewHolder(@NotNull ak holder, int i10, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i10);
        } else {
            final View view = holder.itemView;
            view.post(new Runnable() { // from class: io.didomi.sdk.ss
                @Override // java.lang.Runnable
                public final void run() {
                    zj.a(view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(zj this$0, int i10, View view, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z10) {
            this$0.f68608a.a(i10);
        }
    }

    public final void a(int i10) {
        notifyItemChanged(i10, Boolean.TRUE);
    }

    public final void a(@NotNull uj.a bulk) {
        Intrinsics.checkNotNullParameter(bulk, "bulk");
        Iterator<uj> it = this.f68609b.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            } else if (it.next() instanceof uj.a) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 >= 0) {
            this.f68609b.set(i10, bulk);
            notifyItemChanged(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ak holder, final int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ek) {
            holder.itemView.setOnKeyListener(this.f68610c);
            uj ujVar = this.f68609b.get(i10);
            Intrinsics.checkNotNull(ujVar, "null cannot be cast to non-null type io.didomi.sdk.vendors.ctv.model.TVVendorItem.Title");
            ((ek) holder).a((uj.f) ujVar);
            return;
        }
        if (holder instanceof vi) {
            uj ujVar2 = this.f68609b.get(i10);
            Intrinsics.checkNotNull(ujVar2, "null cannot be cast to non-null type io.didomi.sdk.vendors.ctv.model.TVVendorItem.Description");
            ((vi) holder).a((uj.b) ujVar2);
            return;
        }
        if (holder instanceof dk) {
            uj ujVar3 = this.f68609b.get(i10);
            Intrinsics.checkNotNull(ujVar3, "null cannot be cast to non-null type io.didomi.sdk.vendors.ctv.model.TVVendorItem.Section");
            ((dk) holder).a((uj.e) ujVar3);
            return;
        }
        if (holder instanceof pi) {
            View view = holder.itemView;
            view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.os
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z10) {
                    zj.a(this.f67175a, i10, view2, z10);
                }
            });
            view.setOnKeyListener(this.f68610c);
            uj ujVar4 = this.f68609b.get(i10);
            Intrinsics.checkNotNull(ujVar4, "null cannot be cast to non-null type io.didomi.sdk.vendors.ctv.model.TVVendorItem.Bulk");
            ((pi) holder).a((uj.a) ujVar4, new b());
            return;
        }
        if (holder instanceof vj) {
            uj ujVar5 = this.f68609b.get(i10);
            Intrinsics.checkNotNull(ujVar5, "null cannot be cast to non-null type io.didomi.sdk.vendors.ctv.model.TVVendorItem.Vendor");
            uj.h hVar = (uj.h) ujVar5;
            View view2 = holder.itemView;
            view2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.ps
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view3, boolean z10) {
                    zj.b(this.f67306a, i10, view3, z10);
                }
            });
            view2.setOnKeyListener(this.f68610c);
            ((vj) holder).a(hVar, new c(hVar));
            return;
        }
        if (holder instanceof fk) {
            uj ujVar6 = this.f68609b.get(i10);
            Intrinsics.checkNotNull(ujVar6, "null cannot be cast to non-null type io.didomi.sdk.vendors.ctv.model.TVVendorItem.UserInformation");
            View view3 = holder.itemView;
            view3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.qs
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view4, boolean z10) {
                    zj.c(this.f67436a, i10, view4, z10);
                }
            });
            view3.setOnKeyListener(this.f68610c);
            ((fk) holder).a((uj.g) ujVar6, new d());
        }
    }

    public final void a(@NotNull uj.h vendorItem) {
        Intrinsics.checkNotNullParameter(vendorItem, "vendorItem");
        Iterator<uj> it = this.f68609b.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            uj next = it.next();
            uj.h hVar = next instanceof uj.h ? (uj.h) next : null;
            if (Intrinsics.areEqual(hVar != null ? hVar.g() : null, vendorItem.g())) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 >= 0) {
            this.f68609b.set(i10, vendorItem);
            notifyItemChanged(i10);
        }
    }

    public final void a(@NotNull List<uj.h> vendorItemList) {
        Intrinsics.checkNotNullParameter(vendorItemList, "vendorItemList");
        Iterator<uj> it = this.f68609b.iterator();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            } else if (it.next() instanceof uj.h) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            for (Object obj : vendorItemList) {
                int i12 = i10 + 1;
                if (i10 < 0) {
                    kotlin.collections.b0.throwIndexOverflow();
                }
                this.f68609b.set(i10 + i11, (uj.h) obj);
                i10 = i12;
            }
            notifyItemRangeChanged(i11, vendorItemList.size());
        }
    }
}
