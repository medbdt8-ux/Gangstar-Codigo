package io.didomi.sdk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.ob;
import io.didomi.sdk.view.mobile.DidomiToggle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class eb extends RecyclerView.Adapter<mc> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final List<ob> f65627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final ok f65628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final a f65629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65630d;

    public interface a {
        void a();

        void a(@NotNull ob.a aVar, @NotNull String str);

        void a(@NotNull ob.a aVar, @NotNull String str, @NotNull DidomiToggle.State state);

        void a(@NotNull DidomiToggle.State state);

        void a(@NotNull w1 w1Var);

        void b();
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f65631a;

        static {
            int[] iArr = new int[ob.a.values().length];
            try {
                iArr[ob.a.f67029a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ob.a.f67030b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ob.a.f67031c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ob.a.f67032d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ob.a.f67033e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ob.a.f67034f.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ob.a.f67035g.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ob.a.f67036h.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f65631a = iArr;
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            Iterator it = eb.this.f65627a.iterator();
            int i10 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i10 = -1;
                    break;
                }
                if (((ob) it.next()) instanceof vb) {
                    break;
                }
                i10++;
            }
            return Integer.valueOf(i10);
        }
    }

    public eb(@NotNull List<ob> list, @NotNull ok themeProvider, @NotNull a callback) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(themeProvider, "themeProvider");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f65627a = list;
        this.f65628b = themeProvider;
        this.f65629c = callback;
        this.f65630d = kotlin.g.lazy(new c());
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f65627a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        return this.f65627a.get(i10).getId();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        switch (b.f65631a[this.f65627a.get(i10).a().ordinal()]) {
            case 1:
                return 4;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 1;
            case 5:
                return 0;
            case 6:
                return 3;
            case 7:
                return 6;
            case 8:
                return 5;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final int a() {
        return ((Number) this.f65630d.getValue()).intValue();
    }

    public static /* synthetic */ void b(eb ebVar, String str, DidomiToggle.State state, DidomiToggle.State state2, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        ebVar.b(str, state, state2, z10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10, List list) {
        onBindViewHolder((mc) viewHolder, i10, (List<Object>) list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public mc onCreateViewHolder(@NotNull ViewGroup parent, int i10) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        switch (i10) {
            case 0:
                c4 c4VarA = c4.a(layoutInflaterFrom, parent, false);
                Intrinsics.checkNotNullExpressionValue(c4VarA, "inflate(...)");
                return new zb(c4VarA, this.f65628b);
            case 1:
                a4 a4VarA = a4.a(layoutInflaterFrom, parent, false);
                Intrinsics.checkNotNullExpressionValue(a4VarA, "inflate(...)");
                return new kb(a4VarA, this.f65628b);
            case 2:
                z3 z3VarA = z3.a(layoutInflaterFrom, parent, false);
                Intrinsics.checkNotNullExpressionValue(z3VarA, "inflate(...)");
                return new gb(z3VarA, this.f65629c, this.f65628b);
            case 3:
                d4 d4VarA = d4.a(layoutInflaterFrom, parent, false);
                Intrinsics.checkNotNullExpressionValue(d4VarA, "inflate(...)");
                return new bc(d4VarA, this.f65629c, this.f65628b);
            case 4:
                y3 y3VarA = y3.a(layoutInflaterFrom, parent, false);
                Intrinsics.checkNotNullExpressionValue(y3VarA, "inflate(...)");
                return new fb(y3VarA, this.f65629c, this.f65628b);
            case 5:
                e4 e4VarA = e4.a(layoutInflaterFrom, parent, false);
                Intrinsics.checkNotNullExpressionValue(e4VarA, "inflate(...)");
                return new cc(e4VarA, this.f65629c, this.f65628b);
            case 6:
                b4 b4VarA = b4.a(layoutInflaterFrom, parent, false);
                Intrinsics.checkNotNullExpressionValue(b4VarA, "inflate(...)");
                return new yb(b4VarA, this.f65628b);
            default:
                throw new Throwable("Unknown viewType (" + i10 + ")");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(mc holder, sb displayFooter, eb this$0, View view) {
        Intrinsics.checkNotNullParameter(holder, "$holder");
        Intrinsics.checkNotNullParameter(displayFooter, "$displayFooter");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        holder.itemView.setImportantForAccessibility(1);
        if (displayFooter instanceof tb) {
            this$0.f65629c.a();
        }
    }

    public final void b(@NotNull String purposeId, @NotNull DidomiToggle.State state, @NotNull DidomiToggle.State bulkActionState, boolean z10) {
        Object obj;
        Intrinsics.checkNotNullParameter(purposeId, "purposeId");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(bulkActionState, "bulkActionState");
        List<ob> list = this.f65627a;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof vb) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i10);
            i10++;
            vb vbVar = (vb) obj;
            if (vbVar.a() == ob.a.f67034f && Intrinsics.areEqual(vbVar.i(), purposeId)) {
                break;
            }
        }
        vb vbVar2 = (vb) obj;
        if (vbVar2 != null) {
            int iIndexOf = this.f65627a.indexOf(vbVar2);
            vbVar2.a(state);
            vbVar2.a(z10);
            notifyItemChanged(iIndexOf, vbVar2);
        }
        a(bulkActionState);
    }

    public void onBindViewHolder(@NotNull mc holder, int i10, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, i10, payloads);
        } else {
            if (holder instanceof bc) {
                Object objFirst = kotlin.collections.b0.first((List<? extends Object>) payloads);
                Intrinsics.checkNotNull(objFirst, "null cannot be cast to non-null type io.didomi.sdk.purpose.mobile.model.PurposeDisplayItem");
                ((bc) holder).a((vb) objFirst);
                return;
            }
            super.onBindViewHolder(holder, i10, payloads);
        }
    }

    public final void a(@NotNull List<? extends ob> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<ob> list2 = this.f65627a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (obj instanceof xb) {
                arrayList.add(obj);
            }
        }
        list2.removeAll(kotlin.collections.b0.toSet(arrayList));
        list2.addAll(1, list);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (obj2 instanceof xb) {
                arrayList2.add(obj2);
            }
        }
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj3 = arrayList2.get(i10);
            i10++;
            xb xbVar = (xb) obj3;
            notifyItemChanged(list2.indexOf(xbVar), xbVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull final mc holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof zb) {
            ob obVar = this.f65627a.get(i10);
            Intrinsics.checkNotNull(obVar, "null cannot be cast to non-null type io.didomi.sdk.purpose.mobile.model.PurposeDisplayHeader");
            ((zb) holder).a((ub) obVar);
            return;
        }
        if (holder instanceof kb) {
            ob obVar2 = this.f65627a.get(i10);
            Intrinsics.checkNotNull(obVar2, "null cannot be cast to non-null type io.didomi.sdk.purpose.mobile.model.PurposeDisplayCategoryHeader");
            ((kb) holder).a((rb) obVar2);
            return;
        }
        if (holder instanceof gb) {
            ob obVar3 = this.f65627a.get(i10);
            Intrinsics.checkNotNull(obVar3, "null cannot be cast to non-null type io.didomi.sdk.purpose.mobile.model.PurposeDisplayBulkAction");
            ((gb) holder).a((qb) obVar3);
            return;
        }
        if (holder instanceof bc) {
            ob obVar4 = this.f65627a.get(i10);
            Intrinsics.checkNotNull(obVar4, "null cannot be cast to non-null type io.didomi.sdk.purpose.mobile.model.PurposeDisplayItem");
            ((bc) holder).a((vb) obVar4, i10 - a());
            return;
        }
        if (holder instanceof fb) {
            ob obVar5 = this.f65627a.get(i10);
            Intrinsics.checkNotNull(obVar5, "null cannot be cast to non-null type io.didomi.sdk.purpose.mobile.model.PurposeDisplayAdditionalDataProcessing");
            ((fb) holder).a((pb) obVar5);
        } else if (holder instanceof cc) {
            ob obVar6 = this.f65627a.get(i10);
            Intrinsics.checkNotNull(obVar6, "null cannot be cast to non-null type io.didomi.sdk.purpose.mobile.model.PurposeDisplaySdkStorageDisclosure");
            ((cc) holder).a((wb) obVar6);
        } else if (holder instanceof yb) {
            ob obVar7 = this.f65627a.get(i10);
            Intrinsics.checkNotNull(obVar7, "null cannot be cast to non-null type io.didomi.sdk.purpose.mobile.model.PurposeDisplayFooter");
            final sb sbVar = (sb) obVar7;
            ((yb) holder).a(sbVar);
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.rn
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    eb.a(holder, sbVar, this, view);
                }
            });
        }
    }

    public static /* synthetic */ void a(eb ebVar, String str, DidomiToggle.State state, DidomiToggle.State state2, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        ebVar.a(str, state, state2, z10);
    }

    public final void a(@NotNull String purposeId, @NotNull DidomiToggle.State state, @NotNull DidomiToggle.State bulkActionState, boolean z10) {
        Object obj;
        Intrinsics.checkNotNullParameter(purposeId, "purposeId");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(bulkActionState, "bulkActionState");
        List<ob> list = this.f65627a;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof vb) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i10);
            i10++;
            vb vbVar = (vb) obj;
            if (vbVar.a() == ob.a.f67031c && Intrinsics.areEqual(vbVar.i(), purposeId)) {
                break;
            }
        }
        vb vbVar2 = (vb) obj;
        if (vbVar2 != null) {
            int iIndexOf = this.f65627a.indexOf(vbVar2);
            vbVar2.a(state);
            vbVar2.a(z10);
            notifyItemChanged(iIndexOf, vbVar2);
        }
        a(bulkActionState);
    }

    private final void a(DidomiToggle.State state) {
        List<ob> list = this.f65627a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof qb) {
                arrayList.add(obj);
            }
        }
        qb qbVar = (qb) kotlin.collections.b0.firstOrNull((List) arrayList);
        if (qbVar != null) {
            int iIndexOf = this.f65627a.indexOf(qbVar);
            qbVar.a(state);
            notifyItemChanged(iIndexOf, qbVar);
        }
    }
}
