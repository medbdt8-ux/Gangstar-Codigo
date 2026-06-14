package io.didomi.sdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import io.didomi.sdk.bd;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class bd {

    public static final class a extends AccessibilityDelegateCompat {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView f65358a;

        a(RecyclerView recyclerView) {
            this.f65358a = recyclerView;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean onRequestSendAccessibilityEvent(@NotNull ViewGroup host, @NotNull View child, @NotNull AccessibilityEvent event) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(child, "child");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event.getEventType() == 32768) {
                RecyclerView.LayoutManager layoutManager = this.f65358a.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    linearLayoutManager.scrollToPosition(0);
                }
            }
            return super.onRequestSendAccessibilityEvent(host, child, event);
        }
    }

    public static final class b extends AccessibilityDelegateCompat {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f65359a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RecyclerView f65360b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f65361c;

        b(RecyclerView recyclerView, int i10) {
            this.f65360b = recyclerView;
            this.f65361c = i10;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(@NotNull View host, @NotNull AccessibilityNodeInfoCompat info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            if (this.f65359a) {
                info.setCollectionInfo(null);
            } else {
                info.setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(this.f65361c, 1, true));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
        @Override // androidx.core.view.AccessibilityDelegateCompat
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean onRequestSendAccessibilityEvent(@org.jetbrains.annotations.NotNull android.view.ViewGroup r5, @org.jetbrains.annotations.NotNull android.view.View r6, @org.jetbrains.annotations.NotNull android.view.accessibility.AccessibilityEvent r7) {
            /*
                r4 = this;
                java.lang.String r0 = "host"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                java.lang.String r0 = "child"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                java.lang.String r0 = "event"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                int r0 = r7.getEventType()
                r1 = 32768(0x8000, float:4.5918E-41)
                if (r0 != r1) goto L66
                boolean r0 = r4.f65359a
                androidx.recyclerview.widget.RecyclerView r2 = r4.f65360b
                androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = r2.findContainingViewHolder(r6)
                if (r2 == 0) goto L48
                boolean r3 = r2 instanceof io.didomi.sdk.mc
                if (r3 == 0) goto L31
                io.didomi.sdk.mc r2 = (io.didomi.sdk.mc) r2
                boolean r2 = r2.a()
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                goto L41
            L31:
                boolean r3 = r2 instanceof io.didomi.sdk.hm
                if (r3 == 0) goto L40
                io.didomi.sdk.hm r2 = (io.didomi.sdk.hm) r2
                boolean r2 = r2.a()
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                goto L41
            L40:
                r2 = 0
            L41:
                if (r2 == 0) goto L48
                boolean r2 = r2.booleanValue()
                goto L49
            L48:
                r2 = 0
            L49:
                r4.f65359a = r2
                if (r2 == r0) goto L50
                r5.sendAccessibilityEvent(r1)
            L50:
                androidx.recyclerview.widget.RecyclerView r0 = r4.f65360b
                androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
                java.lang.String r1 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
                androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
                androidx.recyclerview.widget.RecyclerView r1 = r4.f65360b
                int r1 = r1.getChildAdapterPosition(r6)
                r0.scrollToPosition(r1)
            L66:
                boolean r5 = super.onRequestSendAccessibilityEvent(r5, r6, r7)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.bd.b.onRequestSendAccessibilityEvent(android.view.ViewGroup, android.view.View, android.view.accessibility.AccessibilityEvent):boolean");
        }
    }

    static final class c extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView f65362a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(RecyclerView recyclerView) {
            super(1);
            this.f65362a = recyclerView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(oc.a tmp0) {
            Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
            tmp0.invoke();
        }

        public final void a(@NotNull final oc.a block) {
            Intrinsics.checkNotNullParameter(block, "block");
            this.f65362a.post(new Runnable() { // from class: io.didomi.sdk.bn
                @Override // java.lang.Runnable
                public final void run() {
                    bd.c.b(block);
                }
            });
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((oc.a) obj);
            return kotlin.m.f77947a;
        }
    }

    static final class d extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView f65363a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ oc.l f65364b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ oc.l f65365c;

        static final class a extends Lambda implements oc.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RecyclerView f65366a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f65367b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(RecyclerView recyclerView, int i10) {
                super(0);
                this.f65366a = recyclerView;
                this.f65367b = i10;
            }

            public final void a() {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.f65366a.findViewHolderForAdapterPosition(this.f65367b);
                if (viewHolderFindViewHolderForAdapterPosition == null) {
                    return;
                }
                View itemView = viewHolderFindViewHolderForAdapterPosition.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                itemView.requestFocus();
                itemView.performAccessibilityAction(64, null);
                itemView.sendAccessibilityEvent(8);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return kotlin.m.f77947a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(RecyclerView recyclerView, oc.l lVar, oc.l lVar2) {
            super(0);
            this.f65363a = recyclerView;
            this.f65364b = lVar;
            this.f65365c = lVar2;
        }

        public final void a() {
            Object next;
            RecyclerView.Adapter adapter = this.f65363a.getAdapter();
            int itemCount = adapter != null ? adapter.getItemCount() : 0;
            if (itemCount == 0) {
                return;
            }
            IntRange intRangeUntil = kotlin.ranges.m.until(0, itemCount);
            oc.l lVar = this.f65365c;
            Iterator it = intRangeUntil.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((Boolean) lVar.invoke(Integer.valueOf(((Number) next).intValue()))).booleanValue()) {
                        break;
                    }
                }
            }
            Integer num = (Integer) next;
            if (num != null) {
                int iIntValue = num.intValue();
                this.f65363a.scrollToPosition(iIntValue);
                this.f65364b.invoke(new a(this.f65363a, iIntValue));
            }
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    public static final void a(@NotNull RecyclerView recyclerView, int i10) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        ViewCompat.setAccessibilityDelegate(recyclerView, new b(recyclerView, i10));
    }

    public static final void a(@NotNull RecyclerView recyclerView, @NotNull View headerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(headerView, "headerView");
        ViewCompat.setAccessibilityDelegate(headerView, new a(recyclerView));
    }

    public static /* synthetic */ void a(RecyclerView recyclerView, oc.l lVar, oc.l lVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = new c(recyclerView);
        }
        a(recyclerView, lVar, lVar2);
    }

    @SuppressLint({"AccessibilityFocus"})
    public static final void a(@NotNull RecyclerView recyclerView, @NotNull oc.l poster, @NotNull oc.l isTitlePosition) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        Intrinsics.checkNotNullParameter(poster, "poster");
        Intrinsics.checkNotNullParameter(isTitlePosition, "isTitlePosition");
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (h1.c(context)) {
            poster.invoke(new d(recyclerView, poster, isTitlePosition));
        }
    }

    public static final void a(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        recyclerView.setAccessibilityDelegateCompat(new ea(recyclerView));
    }
}
