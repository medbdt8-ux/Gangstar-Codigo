package com.ironsource;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.webkit.WebView;
import com.ironsource.InterfaceC3689ra;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ga, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3502ga extends WebView implements InterfaceC3706sa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InterfaceC3689ra f37221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private Nc f37222b;

    public /* synthetic */ C3502ga(Context context, InterfaceC3689ra interfaceC3689ra, int i10, kotlin.jvm.internal.l lVar) {
        this(context, (i10 & 2) != 0 ? new InterfaceC3689ra.a(0, 1, null) : interfaceC3689ra);
    }

    @Override // com.ironsource.InterfaceC3706sa
    public void a(@NotNull String script) {
        Intrinsics.checkNotNullParameter(script, "script");
        InterfaceC3689ra interfaceC3689ra = this.f37221a;
        InterfaceC3689ra interfaceC3689ra2 = null;
        if (interfaceC3689ra == null) {
            Intrinsics.throwUninitializedPropertyAccessException("javascriptEngine");
            interfaceC3689ra = null;
        }
        if (!interfaceC3689ra.a()) {
            InterfaceC3689ra interfaceC3689ra3 = this.f37221a;
            if (interfaceC3689ra3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("javascriptEngine");
                interfaceC3689ra3 = null;
            }
            interfaceC3689ra3.a(this);
        }
        InterfaceC3689ra interfaceC3689ra4 = this.f37221a;
        if (interfaceC3689ra4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("javascriptEngine");
        } else {
            interfaceC3689ra2 = interfaceC3689ra4;
        }
        interfaceC3689ra2.a(script);
    }

    @Override // android.webkit.WebView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, @NotNull KeyEvent event) {
        Nc nc2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (i10 == 4 && (nc2 = this.f37222b) != null && nc2.onBackButtonPressed()) {
            return true;
        }
        return super.onKeyDown(i10, event);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3502ga(@NotNull Context context, @NotNull InterfaceC3689ra javascriptEngine) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(javascriptEngine, "javascriptEngine");
        this.f37221a = javascriptEngine;
    }

    public final void a(@Nullable Nc nc2) {
        this.f37222b = nc2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3502ga(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a() {
        this.f37222b = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3502ga(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3502ga(@NotNull Context context, @NotNull AttributeSet attrs, int i10) {
        super(context, attrs, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }
}
