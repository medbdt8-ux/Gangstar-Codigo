package io.didomi.sdk;

import android.view.View;
import io.didomi.sdk.ij;
import io.didomi.sdk.wi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class xi extends mj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final o5 f68472a;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f68473a;

        static {
            int[] iArr = new int[ij.a.EnumC0901a.values().length];
            try {
                iArr[ij.a.EnumC0901a.f66115b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ij.a.EnumC0901a.f66114a.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ij.a.EnumC0901a.f66116c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ij.a.EnumC0901a.f66117d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ij.a.EnumC0901a.f66118e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f68473a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi(@NotNull o5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f68472a = binding;
    }

    public final void a(@NotNull final wi.a callback, @NotNull final ij.a link) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(link, "link");
        this.f68472a.f67017b.setText(link.e());
        View view = this.itemView;
        Intrinsics.checkNotNull(view);
        km.a(view, link.c());
        view.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.es
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                xi.a(link, callback, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(ij.a link, wi.a callback, View view) {
        Intrinsics.checkNotNullParameter(link, "$link");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        int i10 = a.f68473a[link.d().ordinal()];
        if (i10 == 1) {
            callback.f();
            return;
        }
        if (i10 == 2) {
            callback.g();
            return;
        }
        if (i10 == 3) {
            callback.b();
        } else if (i10 == 4) {
            callback.e();
        } else {
            if (i10 != 5) {
                return;
            }
            callback.c();
        }
    }
}
