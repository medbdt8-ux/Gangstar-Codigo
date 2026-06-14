package io.didomi.sdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageButton;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import io.didomi.sdk.km;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class km {

    public static final class a extends AccessibilityDelegateCompat {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f66419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f66420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ io.didomi.sdk.b f66421c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f66422d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f66423e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Integer f66424f;

        a(String str, View view, io.didomi.sdk.b bVar, String str2, int i10, Integer num) {
            this.f66419a = str;
            this.f66420b = view;
            this.f66421c = bVar;
            this.f66422d = str2;
            this.f66423e = i10;
            this.f66424f = num;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(@NotNull View host, @NotNull AccessibilityEvent event) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(event, "event");
            super.onInitializeAccessibilityEvent(host, event);
            String str = this.f66419a;
            if (str == null || kotlin.text.j.isBlank(str) || (this.f66420b instanceof ImageButton)) {
                return;
            }
            List<CharSequence> text = event.getText();
            String str2 = this.f66419a;
            text.clear();
            text.add(str2);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(@NotNull View host, @NotNull AccessibilityNodeInfoCompat info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            io.didomi.sdk.b bVar = this.f66421c;
            String str = this.f66422d;
            int i10 = this.f66423e;
            Integer num = this.f66424f;
            if (bVar != null) {
                info.setClassName(bVar.b());
            }
            if (str != null && !kotlin.text.j.isBlank(str)) {
                info.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i10, str));
            }
            if (num != null) {
                info.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(num.intValue(), 1, 0, 1, false));
            } else {
                info.setCollectionItemInfo(null);
            }
        }
    }

    public static final class b extends AccessibilityDelegateCompat {
        b() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(@NotNull View host, @NotNull AccessibilityNodeInfoCompat info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.setCollectionItemInfo(null);
        }
    }

    public static final class c extends AccessibilityDelegateCompat {
        c() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(@NotNull View host, int i10, @Nullable Bundle bundle) {
            Intrinsics.checkNotNullParameter(host, "host");
            if (i10 == 64) {
                host.sendAccessibilityEvent(32768);
            }
            return super.performAccessibilityAction(host, i10, bundle);
        }
    }

    public static final class d extends AccessibilityDelegateCompat {
        d() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(@NotNull View host, @NotNull AccessibilityNodeInfoCompat info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
            info.setClickable(false);
            info.setLongClickable(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class e extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f66425a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(View view) {
            super(1);
            this.f66425a = view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(oc.a tmp0) {
            Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
            tmp0.invoke();
        }

        public final void a(@NotNull final oc.a block) {
            Intrinsics.checkNotNullParameter(block, "block");
            this.f66425a.post(new Runnable() { // from class: io.didomi.sdk.ep
                @Override // java.lang.Runnable
                public final void run() {
                    km.e.b(block);
                }
            });
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((oc.a) obj);
            return kotlin.m.f77947a;
        }
    }

    static final class f extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f66426a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(View view) {
            super(0);
            this.f66426a = view;
        }

        public final void a() {
            this.f66426a.requestFocus();
            this.f66426a.performAccessibilityAction(64, null);
            this.f66426a.sendAccessibilityEvent(8);
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return kotlin.m.f77947a;
        }
    }

    public static final void a(@NotNull View view, @NotNull io.didomi.sdk.a accessibility) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        a(view, accessibility.g(), accessibility.a(), accessibility.h(), accessibility.c(), accessibility.d(), accessibility.b(), accessibility.e(), accessibility.f());
    }

    public static final void b(@NotNull final View view, @NotNull final io.didomi.sdk.a accessibility) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        if (Build.VERSION.SDK_INT < 30) {
            a(view, accessibility.a((247 & 1) != 0 ? accessibility.f65137a : null, (247 & 2) != 0 ? accessibility.f65138b : null, (247 & 4) != 0 ? accessibility.f65139c : null, (247 & 8) != 0 ? accessibility.f65140d : true, (247 & 16) != 0 ? accessibility.f65141e : null, (247 & 32) != 0 ? accessibility.f65142f : 0, (247 & 64) != 0 ? accessibility.f65143g : null, (247 & 128) != 0 ? accessibility.f65144h : null));
        } else {
            a(view, accessibility.a((247 & 1) != 0 ? accessibility.f65137a : null, (247 & 2) != 0 ? accessibility.f65138b : null, (247 & 4) != 0 ? accessibility.f65139c : null, (247 & 8) != 0 ? accessibility.f65140d : false, (247 & 16) != 0 ? accessibility.f65141e : null, (247 & 32) != 0 ? accessibility.f65142f : 0, (247 & 64) != 0 ? accessibility.f65143g : null, (247 & 128) != 0 ? accessibility.f65144h : null));
            view.post(new Runnable() { // from class: io.didomi.sdk.cp
                @Override // java.lang.Runnable
                public final void run() {
                    km.c(view, accessibility);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(View this_updateState, io.didomi.sdk.a accessibility) {
        Intrinsics.checkNotNullParameter(this_updateState, "$this_updateState");
        Intrinsics.checkNotNullParameter(accessibility, "$accessibility");
        a(this_updateState, null, accessibility.h());
    }

    public static final void c(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewCompat.setAccessibilityDelegate(view, new d());
    }

    public static final void b(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewCompat.setAccessibilityDelegate(view, new c());
    }

    public static /* synthetic */ void a(View view, String str, String str2, String str3, boolean z10, String str4, int i10, Integer num, io.didomi.sdk.b bVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            str3 = null;
        }
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        if ((i11 & 16) != 0) {
            str4 = null;
        }
        if ((i11 & 32) != 0) {
            i10 = 16;
        }
        if ((i11 & 64) != 0) {
            num = null;
        }
        if ((i11 & 128) != 0) {
            bVar = null;
        }
        a(view, str, str2, str3, z10, str4, i10, num, bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(@org.jetbrains.annotations.NotNull final android.view.View r12, @org.jetbrains.annotations.Nullable final java.lang.String r13, @org.jetbrains.annotations.Nullable java.lang.String r14, @org.jetbrains.annotations.Nullable final java.lang.String r15, boolean r16, @org.jetbrains.annotations.Nullable final java.lang.String r17, int r18, @org.jetbrains.annotations.Nullable java.lang.Integer r19, @org.jetbrains.annotations.Nullable io.didomi.sdk.b r20) {
        /*
            r7 = r12
            r8 = r13
            r9 = r15
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            if (r8 == 0) goto L10
            boolean r0 = kotlin.text.j.isBlank(r13)
            if (r0 == 0) goto L1a
        L10:
            if (r14 == 0) goto La1
            boolean r0 = kotlin.text.j.isBlank(r14)
            if (r0 == 0) goto L1a
            goto La1
        L1a:
            if (r9 == 0) goto L26
            boolean r0 = kotlin.text.j.isBlank(r15)
            if (r0 == 0) goto L23
            goto L26
        L23:
            r0 = 0
        L24:
            r10 = r0
            goto L28
        L26:
            r0 = 1
            goto L24
        L28:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L3c
            if (r9 == 0) goto L33
            io.didomi.sdk.zo.a(r12, r15)
        L33:
            if (r8 == 0) goto L38
            r12.setContentDescription(r13)
        L38:
            r3 = r20
            r1 = r8
            goto L82
        L3c:
            boolean r0 = r7 instanceof android.widget.ImageButton
            if (r0 != 0) goto L4d
            if (r10 == 0) goto L4d
            if (r14 == 0) goto L4a
            boolean r0 = kotlin.text.j.isBlank(r14)
            if (r0 == 0) goto L4d
        L4a:
            r3 = r20
            goto L80
        L4d:
            if (r8 == 0) goto L66
            if (r9 == 0) goto L66
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r13)
            java.lang.String r1 = ", "
            r0.append(r1)
            r0.append(r15)
            java.lang.String r0 = r0.toString()
            goto L6b
        L66:
            if (r8 != 0) goto L6a
            r0 = r9
            goto L6b
        L6a:
            r0 = r8
        L6b:
            if (r0 == 0) goto L4a
            boolean r1 = r7 instanceof io.didomi.sdk.view.mobile.DidomiToggle
            if (r1 != 0) goto L7c
            io.didomi.sdk.b r1 = io.didomi.sdk.b.f65291c
            r3 = r20
            if (r3 != r1) goto L78
            goto L7e
        L78:
            r12.setContentDescription(r0)
            goto L7e
        L7c:
            r3 = r20
        L7e:
            r1 = r0
            goto L82
        L80:
            r0 = 0
            goto L7e
        L82:
            io.didomi.sdk.km$a r11 = new io.didomi.sdk.km$a
            r0 = r11
            r2 = r12
            r3 = r20
            r4 = r14
            r5 = r18
            r6 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6)
            androidx.core.view.ViewCompat.setAccessibilityDelegate(r12, r11)
            if (r16 == 0) goto La1
            if (r10 != 0) goto La1
            io.didomi.sdk.bp r0 = new io.didomi.sdk.bp
            r1 = r17
            r0.<init>()
            r12.post(r0)
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.km.a(android.view.View, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, int, java.lang.Integer, io.didomi.sdk.b):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(View this_applyAccessibilityCustom, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(this_applyAccessibilityCustom, "$this_applyAccessibilityCustom");
        if (str == null) {
            str = str2;
        }
        a(this_applyAccessibilityCustom, str, str3);
    }

    public static final void a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewCompat.setAccessibilityDelegate(view, new b());
    }

    public static final void a(@NotNull final View view, @Nullable final String str, @Nullable final String str2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            str = null;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final AccessibilityManager accessibilityManagerA = h1.a(context);
        if (accessibilityManagerA.isTouchExplorationEnabled()) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.didomi.sdk.dp
                @Override // java.lang.Runnable
                public final void run() {
                    km.a(view, accessibilityManagerA, str, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(View this_forceAnnounceForAccessibility, AccessibilityManager manager, String str, String str2) {
        AccessibilityEvent accessibilityEventObtain;
        Intrinsics.checkNotNullParameter(this_forceAnnounceForAccessibility, "$this_forceAnnounceForAccessibility");
        Intrinsics.checkNotNullParameter(manager, "$manager");
        if (Build.VERSION.SDK_INT >= 30) {
            accessibilityEventObtain = ap.a();
        } else {
            accessibilityEventObtain = AccessibilityEvent.obtain();
        }
        accessibilityEventObtain.setEventType(16384);
        accessibilityEventObtain.setClassName(this_forceAnnounceForAccessibility.getClass().getName());
        accessibilityEventObtain.setPackageName(this_forceAnnounceForAccessibility.getContext().getPackageName());
        List<CharSequence> text = accessibilityEventObtain.getText();
        if (str != null) {
            text.add(str);
        }
        if (str2 != null) {
            text.add(str2);
        }
        manager.sendAccessibilityEvent(accessibilityEventObtain);
    }

    public static /* synthetic */ void a(View view, oc.l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = new e(view);
        }
        a(view, lVar);
    }

    @SuppressLint({"AccessibilityFocus"})
    public static final void a(@NotNull View view, @NotNull oc.l poster) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(poster, "poster");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (h1.c(context)) {
            poster.invoke(new f(view));
        }
    }
}
