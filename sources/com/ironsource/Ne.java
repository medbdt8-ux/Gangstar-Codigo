package com.ironsource;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public enum Ne {
    Off(0),
    CurrentlyLoadedAds(1),
    CurrentlyLoadedAdsAndFullHistory(2);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f35480b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f35485a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final Ne a(int i10) {
            Ne ne;
            Ne[] neArrValues = Ne.values();
            int length = neArrValues.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    ne = null;
                    break;
                }
                ne = neArrValues[i11];
                if (ne.f35485a == i10) {
                    break;
                }
                i11++;
            }
            return ne == null ? Ne.CurrentlyLoadedAds : ne;
        }

        private a() {
        }
    }

    Ne(int i10) {
        this.f35485a = i10;
    }

    public final int b() {
        return this.f35485a;
    }
}
