package io.didomi.sdk;

import com.facebook.internal.AnalyticsEvents;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class te {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final a f67862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final b f67863b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f67864b = new a(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_FAILED, 0, "DCS signature request failed");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f67865c = new a("InvalidResult", 1, "DCS signature result is invalid");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f67866d = new a("NotRequested", 2, "DCS signature not requested");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f67867e = new a("NotRequired", 3, "DCS signature not required");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f67868f = new a("Success", 4, "DCS signature success");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ a[] f67869g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final /* synthetic */ kc.a f67870h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f67871a;

        static {
            a[] aVarArrA = a();
            f67869g = aVarArrA;
            f67870h = EnumEntriesKt.enumEntries(aVarArrA);
        }

        private a(String str, int i10, String str2) {
            this.f67871a = str2;
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{f67864b, f67865c, f67866d, f67867e, f67868f};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f67869g.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f67872b = new b("Disabled", 0, "Sync is disabled from the configuration");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f67873c = new b(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_FAILED, 1, "Sync failed");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f67874d = new b("NewUser", 2, "New User - no consent");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f67875e = new b("NotRequired", 3, "Sync not required");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f67876f = new b("SuccessAlreadySynced", 4, "Consent is already synced - no change needed");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f67877g = new b("SuccessSameStatus", 5, "Consent was successfully synced but consent status is the same");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final b f67878h = new b("SuccessStatusApplied", 6, "Consent was successfully synced and updated");

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final b f67879i = new b("SuccessStatusTooOld", 7, "Consent was successfully synced but too old - reset consent");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final /* synthetic */ b[] f67880j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final /* synthetic */ kc.a f67881k;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f67882a;

        static {
            b[] bVarArrA = a();
            f67880j = bVarArrA;
            f67881k = EnumEntriesKt.enumEntries(bVarArrA);
        }

        private b(String str, int i10, String str2) {
            this.f67882a = str2;
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{f67872b, f67873c, f67874d, f67875e, f67876f, f67877g, f67878h, f67879i};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f67880j.clone();
        }
    }

    public te(@NotNull a signature, @NotNull b sync) {
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(sync, "sync");
        this.f67862a = signature;
        this.f67863b = sync;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof te)) {
            return false;
        }
        te teVar = (te) obj;
        return this.f67862a == teVar.f67862a && this.f67863b == teVar.f67863b;
    }

    public int hashCode() {
        return (this.f67862a.hashCode() * 31) + this.f67863b.hashCode();
    }

    @NotNull
    public String toString() {
        return "SyncStatus(signature=" + this.f67862a + ", sync=" + this.f67863b + ")";
    }
}
