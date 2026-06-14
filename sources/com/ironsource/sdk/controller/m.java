package com.ironsource.sdk.controller;

import com.ironsource.C3671q8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface m {

    public static final class a implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f39187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final String f39188b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private final String f39189c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        private final String f39190d;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String funToCall) {
            this(funToCall, null, null, null, 14, null);
            Intrinsics.checkNotNullParameter(funToCall, "funToCall");
        }

        @Override // com.ironsource.sdk.controller.m
        @NotNull
        public String a() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SSA_CORE.SDKController.runFunction('" + this.f39187a);
            String str = this.f39188b;
            if (str != null && str.length() != 0) {
                sb2.append("?parameters=" + this.f39188b);
            }
            String str2 = this.f39189c;
            if (str2 != null && str2.length() != 0) {
                sb2.append("','" + this.f39189c);
            }
            String str3 = this.f39190d;
            if (str3 != null && str3.length() != 0) {
                sb2.append("','" + this.f39190d);
            }
            sb2.append("');");
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String funToCall, @Nullable String str) {
            this(funToCall, str, null, null, 12, null);
            Intrinsics.checkNotNullParameter(funToCall, "funToCall");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String funToCall, @Nullable String str, @Nullable String str2) {
            this(funToCall, str, str2, null, 8, null);
            Intrinsics.checkNotNullParameter(funToCall, "funToCall");
        }

        public a(@NotNull String funToCall, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(funToCall, "funToCall");
            this.f39187a = funToCall;
            this.f39188b = str;
            this.f39189c = str2;
            this.f39190d = str3;
        }

        public /* synthetic */ a(String str, String str2, String str3, String str4, int i10, kotlin.jvm.internal.l lVar) {
            this(str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4);
        }
    }

    public static final class b implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f39191a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private String f39192b;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public b(@NotNull m jsMethod, int i10) {
            this(jsMethod.a(), i10);
            Intrinsics.checkNotNullParameter(jsMethod, "jsMethod");
        }

        @Override // com.ironsource.sdk.controller.m
        @NotNull
        public String a() {
            String str = "console.log(\"JS exception: \" + JSON.stringify(e));";
            if (this.f39191a != C3671q8.d.MODE_0.b() && (this.f39191a < C3671q8.d.MODE_1.b() || this.f39191a > C3671q8.d.MODE_3.b())) {
                str = "empty";
            }
            String str2 = "try{" + this.f39192b + "}catch(e){" + str + "}";
            Intrinsics.checkNotNullExpressionValue(str2, "StringBuilder()\n        …}\")\n          .toString()");
            return str2;
        }

        public b(@NotNull String script, int i10) {
            Intrinsics.checkNotNullParameter(script, "script");
            this.f39192b = script;
            this.f39191a = i10;
        }
    }

    @NotNull
    String a();
}
