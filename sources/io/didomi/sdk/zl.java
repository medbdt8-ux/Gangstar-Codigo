package io.didomi.sdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.view.mobile.DidomiToggle;
import io.didomi.sdk.vl;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class zl extends RecyclerView.Adapter<hm> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final b f68615d = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final List<vl> f68616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final ok f68617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final a f68618c;

    public interface a {

        /* JADX INFO: renamed from: io.didomi.sdk.zl$a$a, reason: collision with other inner class name */
        public static final class C0931a {
            public static /* synthetic */ void a(a aVar, DidomiToggle.State state, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onVendorBulkToggleChanged");
                }
                if ((i10 & 1) != 0) {
                    state = null;
                }
                aVar.a(state);
            }
        }

        @NotNull
        vl.e.b a(@NotNull InternalVendor internalVendor);

        void a();

        void a(@NotNull InternalVendor internalVendor, @NotNull DidomiToggle.State state);

        void a(@Nullable DidomiToggle.State state);

        void b(@NotNull InternalVendor internalVendor);
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.l lVar) {
            this();
        }

        private b() {
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        public final void a() {
            zl.this.f68618c.a();
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    public static final class d implements DidomiToggle.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ am f68620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ vl.a f68621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ zl f68622c;

        d(am amVar, vl.a aVar, zl zlVar) {
            this.f68620a = amVar;
            this.f68621b = aVar;
            this.f68622c = zlVar;
        }

        @Override // io.didomi.sdk.view.mobile.DidomiToggle.a
        public void a(@NotNull DidomiToggle toggle, @NotNull DidomiToggle.State state) {
            Intrinsics.checkNotNullParameter(toggle, "toggle");
            Intrinsics.checkNotNullParameter(state, "state");
            this.f68620a.a(this.f68621b, state);
            this.f68622c.f68618c.a(state);
        }
    }

    public static final class e implements DidomiToggle.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ gm f68623a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ vl.e f68624b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ zl f68625c;

        e(gm gmVar, vl.e eVar, zl zlVar) {
            this.f68623a = gmVar;
            this.f68624b = eVar;
            this.f68625c = zlVar;
        }

        @Override // io.didomi.sdk.view.mobile.DidomiToggle.a
        public void a(@NotNull DidomiToggle toggle, @NotNull DidomiToggle.State state) {
            Intrinsics.checkNotNullParameter(toggle, "toggle");
            Intrinsics.checkNotNullParameter(state, "state");
            this.f68623a.a(this.f68624b, state);
            this.f68625c.f68618c.a(this.f68624b.j(), state);
        }
    }

    static final class f extends Lambda implements oc.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ vl.e f68627b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(vl.e eVar) {
            super(0);
            this.f68627b = eVar;
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final vl.e.b invoke() {
            return zl.this.f68618c.a(this.f68627b.j());
        }
    }

    public zl(@NotNull List<vl> list, @NotNull ok themeProvider, @NotNull a callback) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f68616a = list;
        this.f68617b = themeProvider;
        this.f68618c = callback;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f68616a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        return this.f68616a.get(i10).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        return this.f68616a.get(i10).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(am this_apply, vl.a data, zl this$0, View view) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(data, "$data");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this_apply.a(data, this_apply.d());
        a.C0931a.a(this$0.f68618c, null, 1, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull hm holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        vl vlVar = this.f68616a.get(i10);
        if (holder instanceof dm) {
            Intrinsics.checkNotNull(vlVar, "null cannot be cast to non-null type io.didomi.sdk.vendors.mobile.model.VendorItem.Header");
            ((dm) holder).a((vl.b) vlVar, new c());
            return;
        }
        if (holder instanceof am) {
            final am amVar = (am) holder;
            Intrinsics.checkNotNull(vlVar, "null cannot be cast to non-null type io.didomi.sdk.vendors.mobile.model.VendorItem.Bulk");
            final vl.a aVar = (vl.a) vlVar;
            amVar.a(aVar, new d(amVar, aVar, this));
            amVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.ts
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    zl.a(amVar, aVar, this, view);
                }
            });
            return;
        }
        if (holder instanceof ul) {
            ul ulVar = (ul) holder;
            Intrinsics.checkNotNull(vlVar, "null cannot be cast to non-null type io.didomi.sdk.vendors.mobile.model.VendorItem.Index");
            ulVar.a((vl.c) vlVar);
            Context context = ulVar.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (h1.c(context)) {
                return;
            }
            ulVar.a(this.f68618c);
            return;
        }
        if (holder instanceof gm) {
            Intrinsics.checkNotNull(vlVar, "null cannot be cast to non-null type io.didomi.sdk.vendors.mobile.model.VendorItem.Vendor");
            vl.e eVar = (vl.e) vlVar;
            gm gmVar = (gm) holder;
            gmVar.a(eVar, new e(gmVar, eVar, this), new f(eVar));
            Context context2 = gmVar.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            if (h1.c(context2)) {
                gmVar.a(eVar, this.f68618c);
            } else {
                gmVar.b(eVar, this.f68618c);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public hm onCreateViewHolder(@NotNull ViewGroup parent, int i10) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == 0) {
            ok okVar = this.f68617b;
            d6 d6VarA = d6.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(d6VarA, "inflate(...)");
            return new dm(okVar, d6VarA);
        }
        if (i10 == 1) {
            ok okVar2 = this.f68617b;
            c6 c6VarA = c6.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(c6VarA, "inflate(...)");
            return new am(okVar2, c6VarA);
        }
        if (i10 == 2) {
            ok okVar3 = this.f68617b;
            e6 e6VarA = e6.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(e6VarA, "inflate(...)");
            return new gm(okVar3, e6VarA);
        }
        if (i10 == 3) {
            ok okVar4 = this.f68617b;
            b6 b6VarA = b6.a(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(b6VarA, "inflate(...)");
            return new ul(okVar4, b6VarA);
        }
        throw new Throwable("viewType '" + i10 + "' is unknown");
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void a(@NotNull List<? extends vl> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<vl> list2 = this.f68616a;
        list2.clear();
        list2.addAll(list);
        notifyDataSetChanged();
    }

    public final void a(@NotNull vl.e vendor, @Nullable vl.a aVar) {
        Object next;
        int iD;
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Iterator<T> it = this.f68616a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            vl vlVar = (vl) next;
            if ((vlVar instanceof vl.e) && Intrinsics.areEqual(((vl.e) vlVar).j().getId(), vendor.j().getId())) {
                break;
            }
        }
        vl vlVar2 = (vl) next;
        if (vlVar2 != null) {
            vendor.a(((vl.e) vlVar2).d());
            if (aVar == null) {
                iD = vendor.d() + 1;
            } else {
                this.f68616a.set(1, aVar);
                notifyItemChanged(1);
                iD = vendor.d() + 2;
            }
            this.f68616a.set(iD, vendor);
            notifyItemChanged(iD);
        }
    }
}
