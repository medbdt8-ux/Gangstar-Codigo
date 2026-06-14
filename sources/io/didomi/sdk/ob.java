package io.didomi.sdk;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface ob {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f67029a = new a("AdditionalDataProcessing", 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f67030b = new a("BulkAction", 1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f67031c = new a("Category", 2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f67032d = new a("CategoryHeader", 3);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f67033e = new a("Header", 4);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f67034f = new a("Purpose", 5);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f67035g = new a("VendorButton", 6);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f67036h = new a("SdkStorageDisclosure", 7);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final /* synthetic */ a[] f67037i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final /* synthetic */ kc.a f67038j;

        static {
            a[] aVarArrA = a();
            f67037i = aVarArrA;
            f67038j = EnumEntriesKt.enumEntries(aVarArrA);
        }

        private a(String str, int i10) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{f67029a, f67030b, f67031c, f67032d, f67033e, f67034f, f67035g, f67036h};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f67037i.clone();
        }
    }

    @NotNull
    a a();

    boolean c();

    long getId();
}
