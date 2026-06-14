package com.gameloft.didomiwrapper;

import io.didomi.sdk.Regulation;

/* JADX INFO: loaded from: classes5.dex */
public class UserRegulation {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20325a;

        static {
            int[] iArr = new int[Regulation.values().length];
            f20325a = iArr;
            try {
                iArr[Regulation.GDPR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20325a[Regulation.CCPA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20325a[Regulation.CPA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20325a[Regulation.CPRA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20325a[Regulation.CTDPA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20325a[Regulation.DPDPA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20325a[Regulation.FDBR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20325a[Regulation.ICDPA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20325a[Regulation.MCDPA.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f20325a[Regulation.NHPA.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f20325a[Regulation.NJDPA.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f20325a[Regulation.OCPA.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f20325a[Regulation.TDPSA.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f20325a[Regulation.UCPA.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f20325a[Regulation.VCDPA.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    public static int ToInt(Regulation regulation) {
        switch (a.f20325a[regulation.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return 6;
            case 8:
                return 7;
            case 9:
                return 8;
            case 10:
                return 9;
            case 11:
                return 10;
            case 12:
                return 11;
            case 13:
                return 12;
            case 14:
                return 13;
            case 15:
                return 14;
            default:
                return 15;
        }
    }
}
