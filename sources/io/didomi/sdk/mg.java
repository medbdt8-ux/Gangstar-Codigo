package io.didomi.sdk;

import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.kg;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class mg extends RecyclerView.Adapter<ng> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final a f66625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final List<kg> f66626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final View.OnKeyListener f66627c;

    public interface a {
        void a();

        void a(int i10);

        void a(int i10, @NotNull w1 w1Var);

        void a(@NotNull kg kgVar);

        void a(boolean z10);

        void b();
    }

    /* synthetic */ class b extends FunctionReferenceImpl implements oc.l {
        b(Object obj) {
            super(1, obj, a.class, "onBulkToggled", "onBulkToggled(Z)V", 0);
        }

        public final void a(boolean z10) {
            ((a) this.receiver).a(z10);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Boolean) obj).booleanValue());
            return kotlin.m.f77947a;
        }
    }

    static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kg.d f66629b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(kg.d dVar) {
            super(0);
            this.f66629b = dVar;
        }

        public final void a() {
            mg.this.f66625a.a(this.f66629b);
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    static final class d extends Lambda implements oc.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kg.i f66631b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(kg.i iVar) {
            super(0);
            this.f66631b = iVar;
        }

        public final void a() {
            mg.this.f66625a.a(this.f66631b);
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    public mg(@NotNull a callback, @NotNull List<kg> list) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(list, "list");
        this.f66625a = callback;
        this.f66626b = list;
        this.f66627c = new View.OnKeyListener() { // from class: io.didomi.sdk.lp
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
                return mg.a(this.f66521a, view, i10, keyEvent);
            }
        };
        setHasStableIds(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(mg this$0, int i10, View view, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z10) {
            this$0.f66625a.a(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f66626b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        return this.f66626b.get(i10).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        return this.f66626b.get(i10).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(mg this$0, View view, int i10, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i10 != 21) {
            return false;
        }
        this$0.f66625a.a();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(mg this$0, int i10, View view, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z10) {
            this$0.f66625a.a(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(mg this$0, int i10, View view, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z10) {
            this$0.f66625a.a(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(mg this$0, int i10, View view, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z10) {
            this$0.f66625a.a(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10, List list) {
        onBindViewHolder((ng) viewHolder, i10, (List<Object>) list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ng onCreateViewHolder(@NotNull ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (i10) {
            case 0:
                w4 w4VarA = w4.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(w4VarA, "inflate(...)");
                return new hg(w4VarA);
            case 1:
                x4 x4VarA = x4.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(x4VarA, "inflate(...)");
                return new jg(x4VarA);
            case 2:
                b5 b5VarA = b5.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(b5VarA, "inflate(...)");
                return new qg(b5VarA);
            case 3:
                p4 p4VarA = p4.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(p4VarA, "inflate(...)");
                return new uf(p4VarA);
            case 4:
            default:
                throw new ClassCastException("Unknown viewType " + i10);
            case 5:
                a5 a5VarA = a5.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(a5VarA, "inflate(...)");
                return new pg(a5VarA);
            case 6:
                m4 m4VarA = m4.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(m4VarA, "inflate(...)");
                return new rf(m4VarA);
            case 7:
                y4 y4VarA = y4.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(y4VarA, "inflate(...)");
                return new ze(y4VarA);
            case 8:
                y4 y4VarA2 = y4.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(y4VarA2, "inflate(...)");
                return new lg(y4VarA2);
            case 9:
                n4 n4VarA = n4.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(n4VarA, "inflate(...)");
                return new mf(n4VarA);
            case 10:
                o4 o4VarA = o4.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(o4VarA, "inflate(...)");
                return new nf(o4VarA);
            case 11:
                z4 z4VarA = z4.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(z4VarA, "inflate(...)");
                return new og(z4VarA);
            case 12:
                g4 g4VarA = g4.a(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(g4VarA, "inflate(...)");
                return new ig(g4VarA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(View this_apply) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this_apply.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(mg this$0, View this_apply, View view, int i10, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        if (i10 == 21) {
            this$0.f66625a.a();
            return true;
        }
        if (i10 != 22 || keyEvent.getAction() != 1) {
            return false;
        }
        this_apply.callOnClick();
        return true;
    }

    public void onBindViewHolder(@NotNull ng holder, int i10, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i10);
        } else {
            final View view = holder.itemView;
            view.post(new Runnable() { // from class: io.didomi.sdk.up
                @Override // java.lang.Runnable
                public final void run() {
                    mg.a(view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(mg this$0, kg.b item, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        this$0.f66625a.a(item.e(), item.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(mg this$0, int i10, View view, boolean z10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z10) {
            this$0.f66625a.a(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(mg this$0, View this_apply, View view, int i10, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        if (i10 == 21) {
            this$0.f66625a.a();
            return true;
        }
        if (i10 != 22 || keyEvent.getAction() != 1) {
            return false;
        }
        this_apply.callOnClick();
        return true;
    }

    public final void b(@NotNull List<kg.i> purposeItemList) {
        Intrinsics.checkNotNullParameter(purposeItemList, "purposeItemList");
        Iterator<kg> it = this.f66626b.iterator();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            } else if (it.next() instanceof kg.i) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            for (Object obj : purposeItemList) {
                int i12 = i10 + 1;
                if (i10 < 0) {
                    kotlin.collections.b0.throwIndexOverflow();
                }
                this.f66626b.set(i10 + i11, (kg.i) obj);
                i10 = i12;
            }
            notifyItemRangeChanged(i11, purposeItemList.size());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ng holder, final int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof qg) {
            holder.itemView.setOnKeyListener(this.f66627c);
            kg kgVar = this.f66626b.get(i10);
            Intrinsics.checkNotNull(kgVar, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeItem.Title");
            ((qg) holder).a((kg.l) kgVar);
            return;
        }
        if (holder instanceof uf) {
            kg kgVar2 = this.f66626b.get(i10);
            Intrinsics.checkNotNull(kgVar2, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeItem.Description");
            ((uf) holder).a((kg.e) kgVar2);
            return;
        }
        if (holder instanceof pg) {
            kg kgVar3 = this.f66626b.get(i10);
            Intrinsics.checkNotNull(kgVar3, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeItem.Section");
            ((pg) holder).a((kg.k) kgVar3);
            return;
        }
        if (holder instanceof rf) {
            View view = holder.itemView;
            view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.kp
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z10) {
                    mg.c(this.f66430a, i10, view2, z10);
                }
            });
            view.setOnKeyListener(this.f66627c);
            kg kgVar4 = this.f66626b.get(i10);
            Intrinsics.checkNotNull(kgVar4, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeItem.Bulk");
            ((rf) holder).a((kg.c) kgVar4, new b(this.f66625a));
            return;
        }
        if (holder instanceof ze) {
            kg kgVar5 = this.f66626b.get(i10);
            Intrinsics.checkNotNull(kgVar5, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeItem.Category");
            kg.d dVar = (kg.d) kgVar5;
            View view2 = holder.itemView;
            view2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.mp
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view3, boolean z10) {
                    mg.d(this.f66672a, i10, view3, z10);
                }
            });
            view2.setOnKeyListener(this.f66627c);
            ((ze) holder).a(dVar, new c(dVar));
            return;
        }
        if (holder instanceof lg) {
            kg kgVar6 = this.f66626b.get(i10);
            Intrinsics.checkNotNull(kgVar6, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeItem.Purpose");
            kg.i iVar = (kg.i) kgVar6;
            View view3 = holder.itemView;
            view3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.np
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view4, boolean z10) {
                    mg.e(this.f67004a, i10, view4, z10);
                }
            });
            view3.setOnKeyListener(this.f66627c);
            ((lg) holder).a(iVar, new d(iVar));
            return;
        }
        if (holder instanceof mf) {
            kg kgVar7 = this.f66626b.get(i10);
            Intrinsics.checkNotNull(kgVar7, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeItem.AdditionalDataProcessingHeader");
            ((mf) holder).a((kg.a) kgVar7);
            return;
        }
        if (holder instanceof nf) {
            kg kgVar8 = this.f66626b.get(i10);
            Intrinsics.checkNotNull(kgVar8, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeItem.AdditionalDataProcessingItem");
            final kg.b bVar = (kg.b) kgVar8;
            final View view4 = holder.itemView;
            view4.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.op
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    mg.a(this.f67171a, bVar, view5);
                }
            });
            view4.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.pp
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view5, boolean z10) {
                    mg.a(this.f67274a, i10, view5, z10);
                }
            });
            view4.setOnKeyListener(new View.OnKeyListener() { // from class: io.didomi.sdk.qp
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view5, int i11, KeyEvent keyEvent) {
                    return mg.a(this.f67431a, view4, view5, i11, keyEvent);
                }
            });
            ((nf) holder).a(bVar);
            return;
        }
        if (holder instanceof og) {
            kg kgVar9 = this.f66626b.get(i10);
            Intrinsics.checkNotNull(kgVar9, "null cannot be cast to non-null type io.didomi.sdk.purpose.ctv.model.TVPurposeItem.SdkStorageDisclosureItem");
            final View view5 = holder.itemView;
            view5.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.rp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view6) {
                    mg.a(this.f67572a, view6);
                }
            });
            view5.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: io.didomi.sdk.sp
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view6, boolean z10) {
                    mg.b(this.f67706a, i10, view6, z10);
                }
            });
            view5.setOnKeyListener(new View.OnKeyListener() { // from class: io.didomi.sdk.tp
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view6, int i11, KeyEvent keyEvent) {
                    return mg.b(this.f67915a, view5, view6, i11, keyEvent);
                }
            });
            ((og) holder).a((kg.j) kgVar9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(mg this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f66625a.b();
    }

    public final void a(int i10) {
        notifyItemChanged(i10, Boolean.TRUE);
    }

    public final void a(@NotNull kg.c bulk) {
        Intrinsics.checkNotNullParameter(bulk, "bulk");
        Iterator<kg> it = this.f66626b.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            } else if (it.next() instanceof kg.c) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 >= 0) {
            this.f66626b.set(i10, bulk);
            notifyItemChanged(i10);
        }
    }

    public final void a(@NotNull List<kg.d> categoryItemList) {
        Intrinsics.checkNotNullParameter(categoryItemList, "categoryItemList");
        Iterator<kg> it = this.f66626b.iterator();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            } else if (it.next() instanceof kg.d) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            for (Object obj : categoryItemList) {
                int i12 = i10 + 1;
                if (i10 < 0) {
                    kotlin.collections.b0.throwIndexOverflow();
                }
                this.f66626b.set(i10 + i11, (kg.d) obj);
                i10 = i12;
            }
            notifyItemRangeChanged(i11, categoryItemList.size());
        }
    }

    public final void a(@NotNull kg.d categoryItem) {
        Intrinsics.checkNotNullParameter(categoryItem, "categoryItem");
        Iterator<kg> it = this.f66626b.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            kg next = it.next();
            kg.d dVar = next instanceof kg.d ? (kg.d) next : null;
            if (Intrinsics.areEqual(dVar != null ? dVar.d() : null, categoryItem.d())) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 >= 0) {
            this.f66626b.set(i10, categoryItem);
            notifyItemChanged(i10);
        }
    }

    public final void a(@NotNull kg.i purposeItem) {
        Intrinsics.checkNotNullParameter(purposeItem, "purposeItem");
        Iterator<kg> it = this.f66626b.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            kg next = it.next();
            kg.i iVar = next instanceof kg.i ? (kg.i) next : null;
            if (Intrinsics.areEqual(iVar != null ? iVar.d() : null, purposeItem.d())) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 >= 0) {
            this.f66626b.set(i10, purposeItem);
            notifyItemChanged(i10);
        }
    }
}
