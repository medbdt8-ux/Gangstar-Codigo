package com.instagram.common.viewpoint.core;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import com.applovin.shadow.okio.Utf8;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3h, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C15303h {
    public static byte[] A0R;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public HashMap<C3286pg, C3284pe> A0G;
    public HashSet<Integer> A0H;
    public List<String> A0I;
    public List<String> A0J;
    public List<String> A0K;

    @MetaExoPlayerCustomization(type = {"FEATURE_LOGIC"}, value = "D56211926, support language flag in video track")
    public List<String> A0L;
    public List<String> A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;

    static {
        A0P();
    }

    public static String A0H(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0R, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 34);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0P() {
        A0R = new byte[]{Utf8.REPLACEMENT_BYTE, 61, 44, 40, 53, 51, 50, 53, 50, 59};
    }

    @Deprecated
    public C15303h() {
        this.A06 = Integer.MAX_VALUE;
        this.A05 = Integer.MAX_VALUE;
        this.A04 = Integer.MAX_VALUE;
        this.A03 = Integer.MAX_VALUE;
        this.A0F = Integer.MAX_VALUE;
        this.A0E = Integer.MAX_VALUE;
        this.A0Q = true;
        this.A0M = MetaExoPlayerCustomizedCollections.A01();
        this.A0D = 0;
        this.A0L = MetaExoPlayerCustomizedCollections.A01();
        this.A0I = MetaExoPlayerCustomizedCollections.A01();
        this.A0B = 0;
        this.A02 = Integer.MAX_VALUE;
        this.A01 = Integer.MAX_VALUE;
        this.A0J = MetaExoPlayerCustomizedCollections.A01();
        this.A0K = MetaExoPlayerCustomizedCollections.A01();
        this.A0C = 0;
        this.A00 = 0;
        this.A0P = false;
        this.A0O = false;
        this.A0N = false;
        this.A0G = new HashMap<>();
        this.A0H = new HashSet<>();
    }

    public C15303h(Context context) {
        this();
        A0n(context);
        A0o(context, true);
    }

    public C15303h(Bundle bundle) {
        List listA01;
        this.A06 = bundle.getInt(C3282pc.A0e, C3282pc.A0U.A06);
        this.A05 = bundle.getInt(C3282pc.A0d, C3282pc.A0U.A05);
        this.A04 = bundle.getInt(C3282pc.A0c, C3282pc.A0U.A04);
        this.A03 = bundle.getInt(C3282pc.A0b, C3282pc.A0U.A03);
        this.A0A = bundle.getInt(C3282pc.A0i, C3282pc.A0U.A0A);
        this.A09 = bundle.getInt(C3282pc.A0h, C3282pc.A0U.A09);
        this.A08 = bundle.getInt(C3282pc.A0n(), C3282pc.A0U.A08);
        this.A07 = bundle.getInt(C3282pc.A0f, C3282pc.A0U.A07);
        this.A0F = bundle.getInt(C3282pc.A0v, C3282pc.A0U.A0F);
        this.A0E = bundle.getInt(C3282pc.A0t, C3282pc.A0U.A0E);
        this.A0Q = bundle.getBoolean(C3282pc.A0u, C3282pc.A0U.A0Q);
        this.A0M = BP.A07((String[]) AbstractC2986ka.A00(bundle.getStringArray(C3282pc.A0p), new String[0]));
        this.A0D = bundle.getInt(C3282pc.A0q, C3282pc.A0U.A0D);
        String[] preferredVideoLanguages1 = (String[]) AbstractC2986ka.A00(bundle.getStringArray(C3282pc.A0o), new String[0]);
        this.A0L = A0G(preferredVideoLanguages1);
        String[] preferredVideoLanguages12 = new String[0];
        this.A0I = A0G((String[]) AbstractC2986ka.A00(bundle.getStringArray(C3282pc.A0j), preferredVideoLanguages12));
        this.A0B = bundle.getInt(C3282pc.A0l, C3282pc.A0U.A0B);
        this.A02 = bundle.getInt(C3282pc.A0a, C3282pc.A0U.A02);
        this.A01 = bundle.getInt(C3282pc.A0Z, C3282pc.A0U.A01);
        String[] preferredVideoLanguages13 = new String[0];
        this.A0J = BP.A07((String[]) AbstractC2986ka.A00(bundle.getStringArray(C3282pc.A0k), preferredVideoLanguages13));
        String[] preferredVideoLanguages14 = new String[0];
        this.A0K = A0G((String[]) AbstractC2986ka.A00(bundle.getStringArray(C3282pc.A0m), preferredVideoLanguages14));
        this.A0C = bundle.getInt(C3282pc.A0n, C3282pc.A0U.A0C);
        this.A00 = bundle.getInt(C3282pc.A0e(), C3282pc.A0U.A00);
        this.A0P = bundle.getBoolean(C3282pc.A0s, C3282pc.A0U.A0P);
        this.A0O = bundle.getBoolean(C3282pc.A0X, C3282pc.A0U.A0O);
        this.A0N = bundle.getBoolean(C3282pc.A0W, C3282pc.A0U.A0N);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(C3282pc.A0r);
        if (parcelableArrayList == null) {
            listA01 = MetaExoPlayerCustomizedCollections.A01();
        } else {
            listA01 = AnonymousClass44.A01(C3284pe.A02, parcelableArrayList);
        }
        this.A0G = new HashMap<>();
        for (int i10 = 0; i10 < listA01.size(); i10++) {
            C3284pe c3284pe = (C3284pe) listA01.get(i10);
            this.A0G.put(c3284pe.A00, c3284pe);
        }
        int[] iArr = (int[]) AbstractC2986ka.A00(bundle.getIntArray(C3282pc.A0V), new int[0]);
        this.A0H = new HashSet<>();
        for (int i11 : iArr) {
            this.A0H.add(Integer.valueOf(i11));
        }
    }

    public C15303h(C3282pc c3282pc) {
        A0R(c3282pc);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2K != com.google.common.collect.ImmutableList$Builder<java.lang.String> */
    public static BP<String> A0G(String[] strArr) {
        C2K c2kA01 = BP.A01();
        for (String str : (String[]) AbstractC15473y.A01(strArr)) {
            c2kA01.A04(C5C.A0k((String) AbstractC15473y.A01(str)));
        }
        return c2kA01.A05();
    }

    private void A0Q(Context context) {
        CaptioningManager captioningManager;
        if ((C5C.A02 < 23 && Looper.myLooper() == null) || (captioningManager = (CaptioningManager) context.getSystemService(A0H(0, 10, 126))) == null || !captioningManager.isEnabled()) {
            return;
        }
        this.A0C = 1088;
        Locale locale = captioningManager.getLocale();
        if (locale != null) {
            this.A0K = BP.A04(C5C.A0o(locale));
        }
    }

    @EnsuresNonNull({"preferredVideoMimeTypes", "preferredAudioLanguages", "preferredAudioMimeTypes", "preferredTextLanguages", "overrides", "disabledTrackTypes"})
    private void A0R(C3282pc c3282pc) {
        this.A06 = c3282pc.A06;
        this.A05 = c3282pc.A05;
        this.A04 = c3282pc.A04;
        this.A03 = c3282pc.A03;
        this.A0A = c3282pc.A0A;
        this.A09 = c3282pc.A09;
        this.A08 = c3282pc.A08;
        this.A07 = c3282pc.A07;
        this.A0F = c3282pc.A0F;
        this.A0E = c3282pc.A0E;
        this.A0Q = c3282pc.A0Q;
        this.A0M = c3282pc.A0M;
        this.A0D = c3282pc.A0D;
        this.A0L = c3282pc.A0L;
        this.A0I = c3282pc.A0I;
        this.A0B = c3282pc.A0B;
        this.A02 = c3282pc.A02;
        this.A01 = c3282pc.A01;
        this.A0J = c3282pc.A0J;
        this.A0K = c3282pc.A0K;
        this.A0C = c3282pc.A0C;
        this.A00 = c3282pc.A00;
        this.A0P = c3282pc.A0P;
        this.A0O = c3282pc.A0O;
        this.A0N = c3282pc.A0N;
        this.A0H = new HashSet<>(c3282pc.A0H);
        this.A0G = new HashMap<>(c3282pc.A0G);
    }

    public C15303h A0W(C3282pc c3282pc) {
        A0R(c3282pc);
        return this;
    }

    public C15303h A0m(int i10, int i11, boolean z10) {
        this.A0F = i10;
        this.A0E = i11;
        this.A0Q = z10;
        return this;
    }

    public C15303h A0n(Context context) {
        if (C5C.A02 >= 19) {
            A0Q(context);
        }
        return this;
    }

    public C15303h A0o(Context context, boolean z10) {
        Point viewportSize = C5C.A0W(context);
        return A0m(viewportSize.x, viewportSize.y, z10);
    }

    public C3282pc A0p() {
        return new C3282pc(this);
    }
}
