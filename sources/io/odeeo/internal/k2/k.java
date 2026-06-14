package io.odeeo.internal.k2;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import io.odeeo.internal.k2.k;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final ConcurrentHashMap<View, CopyOnWriteArrayList<oc.p>> f72884a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Handler f72885b = new Handler(Looper.getMainLooper());

    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f72886a;

        public a(View view) {
            this.f72886a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View v10) {
            Intrinsics.checkNotNullParameter(v10, "v");
            v10.removeOnAttachStateChangeListener(this);
            ViewCompat.requestApplyInsets(this.f72886a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View v10) {
            Intrinsics.checkNotNullParameter(v10, "v");
        }
    }

    public static final void a(View this_doOnApplyWindowInsets) {
        Intrinsics.checkNotNullParameter(this_doOnApplyWindowInsets, "$this_doOnApplyWindowInsets");
        c(this_doOnApplyWindowInsets);
    }

    @NotNull
    public static final WindowInsetsCompat applyInsets(@NotNull View v10, @NotNull WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v10, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        synchronized (f72884a) {
            try {
                CopyOnWriteArrayList<oc.p> copyOnWriteArrayList = getViewListenersMap().get(v10);
                List list = copyOnWriteArrayList == null ? null : kotlin.collections.b0.toList(copyOnWriteArrayList);
                if (list == null) {
                    list = kotlin.collections.b0.emptyList();
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((oc.p) it.next()).invoke(v10, insets);
                }
                getViewListenersMap().remove(v10);
            } catch (Throwable th) {
                throw th;
            }
        }
        WindowInsetsCompat windowInsetsCompatOnApplyWindowInsets = ViewCompat.onApplyWindowInsets(v10, insets);
        Intrinsics.checkNotNullExpressionValue(windowInsetsCompatOnApplyWindowInsets, "onApplyWindowInsets(v, insets)");
        return windowInsetsCompatOnApplyWindowInsets;
    }

    public static final void b(View this_requestApplyInsetsWhenAttached) {
        Intrinsics.checkNotNullParameter(this_requestApplyInsetsWhenAttached, "$this_requestApplyInsetsWhenAttached");
        requestApplyInsetsWhenAttached(this_requestApplyInsetsWhenAttached);
    }

    public static final void c(View view) {
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: lb.a
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return k.a(view2, windowInsetsCompat);
            }
        });
        requestApplyInsetsWhenAttached(view);
    }

    public static final void doOnApplyWindowInsets(@NotNull final View view, @NotNull oc.p f10) {
        boolean z10;
        CopyOnWriteArrayList<oc.p> copyOnWriteArrayListPutIfAbsent;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(f10, "f");
        synchronized (f72884a) {
            try {
                ConcurrentHashMap<View, CopyOnWriteArrayList<oc.p>> viewListenersMap = getViewListenersMap();
                CopyOnWriteArrayList<oc.p> copyOnWriteArrayList = viewListenersMap.get(view);
                if (copyOnWriteArrayList == null && (copyOnWriteArrayListPutIfAbsent = viewListenersMap.putIfAbsent(view, (copyOnWriteArrayList = new CopyOnWriteArrayList<>()))) != null) {
                    copyOnWriteArrayList = copyOnWriteArrayListPutIfAbsent;
                }
                CopyOnWriteArrayList<oc.p> copyOnWriteArrayList2 = copyOnWriteArrayList;
                copyOnWriteArrayList2.add(f10);
                z10 = copyOnWriteArrayList2.size() == 1;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                c(view);
            } else {
                f72885b.post(new Runnable() { // from class: lb.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        k.a(view);
                    }
                });
            }
        }
    }

    @NotNull
    public static final ConcurrentHashMap<View, CopyOnWriteArrayList<oc.p>> getViewListenersMap() {
        return f72884a;
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getViewListenersMap$annotations() {
    }

    public static final void requestApplyInsetsWhenAttached(@NotNull final View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            f72885b.post(new Runnable() { // from class: lb.b
                @Override // java.lang.Runnable
                public final void run() {
                    k.b(view);
                }
            });
        } else if (view.isAttachedToWindow()) {
            ViewCompat.requestApplyInsets(view);
        } else {
            view.addOnAttachStateChangeListener(new a(view));
        }
    }

    public static final WindowInsetsCompat a(View v10, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullExpressionValue(v10, "v");
        Intrinsics.checkNotNullExpressionValue(insets, "insets");
        return applyInsets(v10, insets);
    }
}
