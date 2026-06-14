package io.didomi.sdk;

import android.view.View;
import io.didomi.sdk.ij;
import io.didomi.sdk.wi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class bj extends mj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final o5 f65380a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj(@NotNull o5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f65380a = binding;
    }

    public final void a(@NotNull final ij.e deviceStorageDisclosure, @NotNull final wi.a callback) {
        Intrinsics.checkNotNullParameter(deviceStorageDisclosure, "deviceStorageDisclosure");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f65380a.f67017b.setText(deviceStorageDisclosure.e());
        View view = this.itemView;
        Intrinsics.checkNotNull(view);
        km.a(view, deviceStorageDisclosure.c());
        view.setOnClickListener(new View.OnClickListener() { // from class: io.didomi.sdk.cn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                bj.a(callback, deviceStorageDisclosure, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(wi.a callback, ij.e deviceStorageDisclosure, View view) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(deviceStorageDisclosure, "$deviceStorageDisclosure");
        callback.b(deviceStorageDisclosure.d());
    }
}
