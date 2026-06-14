package com.ironsource.sdk.controller;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public interface f {

    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final C0459a f39135c = new C0459a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f39136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final JSONObject f39137b;

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.f$a$a, reason: collision with other inner class name */
        public static final class C0459a {
            public /* synthetic */ C0459a(kotlin.jvm.internal.l lVar) {
                this();
            }

            @NotNull
            public final a a(@NotNull String jsonStr) throws JSONException {
                Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
                JSONObject jSONObject = new JSONObject(jsonStr);
                String id2 = jSONObject.getString(b.f39139b);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                Intrinsics.checkNotNullExpressionValue(id2, "id");
                return new a(id2, jSONObjectOptJSONObject);
            }

            private C0459a() {
            }
        }

        public a(@NotNull String msgId, @Nullable JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(msgId, "msgId");
            this.f39136a = msgId;
            this.f39137b = jSONObject;
        }

        @NotNull
        public final String a() {
            return this.f39136a;
        }

        @Nullable
        public final JSONObject b() {
            return this.f39137b;
        }

        @NotNull
        public final String c() {
            return this.f39136a;
        }

        @Nullable
        public final JSONObject d() {
            return this.f39137b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f39136a, aVar.f39136a) && Intrinsics.areEqual(this.f39137b, aVar.f39137b);
        }

        public int hashCode() {
            int iHashCode = this.f39136a.hashCode() * 31;
            JSONObject jSONObject = this.f39137b;
            return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
        }

        @NotNull
        public String toString() {
            return "CallbackToNative(msgId=" + this.f39136a + ", params=" + this.f39137b + ")";
        }

        @NotNull
        public final a a(@NotNull String msgId, @Nullable JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(msgId, "msgId");
            return new a(msgId, jSONObject);
        }

        public static /* synthetic */ a a(a aVar, String str, JSONObject jSONObject, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = aVar.f39136a;
            }
            if ((i10 & 2) != 0) {
                jSONObject = aVar.f39137b;
            }
            return aVar.a(str, jSONObject);
        }

        @NotNull
        public static final a a(@NotNull String str) throws JSONException {
            return f39135c.a(str);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f39138a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final String f39139b = "msgId";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final String f39140c = "adId";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public static final String f39141d = "params";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public static final String f39142e = "success";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public static final String f39143f = "reason";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public static final String f39144g = "command";

        private b() {
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f39145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f39146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final JSONObject f39147c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private String f39148d;

        public c(@NotNull String adId, @NotNull String command, @NotNull JSONObject params) {
            Intrinsics.checkNotNullParameter(adId, "adId");
            Intrinsics.checkNotNullParameter(command, "command");
            Intrinsics.checkNotNullParameter(params, "params");
            this.f39145a = adId;
            this.f39146b = command;
            this.f39147c = params;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            this.f39148d = string;
        }

        @NotNull
        public final String a() {
            return this.f39145a;
        }

        @NotNull
        public final String b() {
            return this.f39146b;
        }

        @NotNull
        public final JSONObject c() {
            return this.f39147c;
        }

        @NotNull
        public final String d() {
            return this.f39145a;
        }

        @NotNull
        public final String e() {
            return this.f39146b;
        }

        public boolean equals(@Nullable Object obj) {
            c cVar = obj instanceof c ? (c) obj : null;
            if (cVar == null) {
                return false;
            }
            if (this == cVar) {
                return true;
            }
            return Intrinsics.areEqual(this.f39148d, cVar.f39148d) && Intrinsics.areEqual(this.f39145a, cVar.f39145a) && Intrinsics.areEqual(this.f39146b, cVar.f39146b) && Intrinsics.areEqual(this.f39147c.toString(), cVar.f39147c.toString());
        }

        @NotNull
        public final String f() {
            return this.f39148d;
        }

        @NotNull
        public final JSONObject g() {
            return this.f39147c;
        }

        @NotNull
        public final String h() {
            String string = new JSONObject().put(b.f39139b, this.f39148d).put(b.f39140c, this.f39145a).put("params", this.f39147c).toString();
            Intrinsics.checkNotNullExpressionValue(string, "JSONObject()\n          .…ms)\n          .toString()");
            return string;
        }

        public int hashCode() {
            return super.hashCode();
        }

        @NotNull
        public String toString() {
            return "MessageToController(adId=" + this.f39145a + ", command=" + this.f39146b + ", params=" + this.f39147c + ")";
        }

        @NotNull
        public final c a(@NotNull String adId, @NotNull String command, @NotNull JSONObject params) {
            Intrinsics.checkNotNullParameter(adId, "adId");
            Intrinsics.checkNotNullParameter(command, "command");
            Intrinsics.checkNotNullParameter(params, "params");
            return new c(adId, command, params);
        }

        public static /* synthetic */ c a(c cVar, String str, String str2, JSONObject jSONObject, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = cVar.f39145a;
            }
            if ((i10 & 2) != 0) {
                str2 = cVar.f39146b;
            }
            if ((i10 & 4) != 0) {
                jSONObject = cVar.f39147c;
            }
            return cVar.a(str, str2, jSONObject);
        }

        public final void a(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.f39148d = str;
        }
    }
}
