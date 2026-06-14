package com.instagram.common.viewpoint.core;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.applovin.shadow.okio.Utf8;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C2492cJ {
    public static byte[] A0N;
    public static String[] A0O = {"pFRbUbIPvfwTsTWtR68DyqtfsQzo0Y9e", "Jmt0yS7cxIqywVTLVazlNOZqViG4fijG", "7JVXgwFSulrh0z9RNSntkrow2", "W96LwBzZpPkBapcy7gGTKWs8B4GUDBcq", "br88nFbBZbLJ3vTh4p9wwCNTIA57FmIY", "mzQptMR0Z3d1fPQPbwNf4EthVYWzR3DW", "IPE7BiI9pZn923UUuncSvZhUL3wMHGrT", "br6hrssh6VRKiVV1vNUkmhf3WWjX02F0"};
    public C2368aJ A08;
    public C2368aJ A09;
    public ViewOnClickListenerC1961Kr A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0E;
    public final int A0F;
    public final AbstractC2928jd A0G;
    public final NN A0H;
    public final NY A0I;
    public final C2024Nd A0J;
    public final C2763gi A0K;
    public final VI A0L;
    public final InterfaceC2304Yh A0M;
    public int A03 = 16;
    public int A02 = 12;
    public int A01 = 10;
    public int A04 = 20;
    public int A05 = 40;
    public int A06 = 52;
    public int A00 = 10;
    public int A07 = 8;
    public boolean A0D = true;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0N, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            int i14 = bArrCopyOfRange[i13] ^ i12;
            if (A0O[2].length() != 25) {
                throw new RuntimeException();
            }
            String[] strArr = A0O;
            strArr[3] = "XwNXbwlUcFi7qEktIehGuIyqazGrk614";
            strArr[1] = "hx9Csixc74t4pIrSAOrr1o5nquGlqFF4";
            bArrCopyOfRange[i13] = (byte) (i14 ^ 30);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A0N = new byte[]{109, 118, 126, 126, 126, 126, 126, 126, 126, 4, 97, 97, 23, 23, 23, 23, 23, 23, 37, 41, 43, 104, 32, 39, 37, 35, 36, 41, 41, 45, 104, 39, 34, 53, 104, 47, 40, 50, 35, 52, 53, 50, 47, 50, 47, 39, 42, 104, 32, 47, 40, 47, 53, 46, 25, 39, 37, 50, 47, 48, 47, 50, Utf8.REPLACEMENT_BYTE, 42, 50, 48, 41};
    }

    static {
        A04();
    }

    public C2492cJ(C2763gi c2763gi, AbstractC2928jd abstractC2928jd, VI vi, Handler handler, InterfaceC2304Yh interfaceC2304Yh) {
        this.A0K = c2763gi;
        this.A0M = interfaceC2304Yh;
        this.A0I = abstractC2928jd.A29().A0I();
        this.A0J = abstractC2928jd.A29().A0K();
        this.A0H = abstractC2928jd.A28();
        this.A0E = abstractC2928jd.A2T();
        this.A0C = abstractC2928jd.A2P();
        this.A0F = AbstractC2626eU.A00(c2763gi.getResources().getDisplayMetrics());
        this.A0L = vi;
        this.A0G = abstractC2928jd;
        A03();
    }

    private ImageView A00(final ViewOnClickListenerC1961Kr viewOnClickListenerC1961Kr) {
        Bitmap scaledBitmap = Bitmap.createScaledBitmap(YN.A01(YM.OTHER_SKIP), this.A04, this.A04, true);
        ImageView imageView = new ImageView(this.A0K);
        imageView.setImageBitmap(scaledBitmap);
        imageView.setColorFilter(-1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor(A02(0, 9, 80)));
        imageView.setBackground(gradientDrawable);
        imageView.setPadding(this.A01, this.A01, this.A01, this.A01);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.cG
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2492cJ.A0B(viewOnClickListenerC1961Kr, view);
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388661);
        layoutParams.setMargins(0, 0, 0, 0);
        imageView.setLayoutParams(layoutParams);
        imageView.setVisibility(0);
        return imageView;
    }

    private TextView A01() {
        if (TextUtils.isEmpty(this.A0G.A29().A0I().A08())) {
            return null;
        }
        TextView textView = new TextView(this.A0K);
        textView.setText(this.A0G.A29().A0I().A08());
        textView.setTextColor(-1);
        textView.setTextSize(13.0f);
        textView.setGravity(17);
        return textView;
    }

    private void A03() {
        this.A03 *= this.A0F;
        this.A02 *= this.A0F;
        this.A01 *= this.A0F;
        this.A04 *= this.A0F;
        this.A05 *= this.A0F;
        this.A06 *= this.A0F;
        this.A00 *= this.A0F;
        this.A07 *= this.A0F;
    }

    private void A05(FrameLayout frameLayout) {
        View view = new View(this.A0K);
        view.setBackgroundColor(Color.parseColor(A02(9, 9, 57)));
        view.setAlpha(0.8f);
        frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
    }

    private void A06(FrameLayout frameLayout) {
        FrameLayout frameLayout2 = new FrameLayout(this.A0K);
        this.A08 = AbstractC2373aO.A01(this.A0K, false, this.A0G, this.A0L, this.A0M, EnumC2371aM.A02, AbstractC2370aL.A00(this.A0G));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388693);
        layoutParams.setMargins(0, 0, this.A04, this.A03);
        frameLayout2.addView(this.A08, layoutParams);
        frameLayout.addView(frameLayout2);
    }

    private void A07(FrameLayout frameLayout) {
        FrameLayout frameLayout2 = new FrameLayout(this.A0K);
        this.A09 = AbstractC2373aO.A01(this.A0K, false, this.A0G, this.A0L, this.A0M, EnumC2371aM.A02, EnumC2374aP.A04);
        YB.A0K(this.A09);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388691);
        layoutParams.setMargins(this.A04, 0, 0, this.A03);
        frameLayout2.addView(this.A09, layoutParams);
        frameLayout.addView(frameLayout2);
    }

    private void A08(FrameLayout frameLayout) {
        FrameLayout frameLayout2 = new FrameLayout(this.A0K);
        C2372aN c2372aNA02 = AbstractC2373aO.A02(this.A0K, EnumC2371aM.A02, this.A0G);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388691);
        layoutParams.setMargins(this.A04, 0, 0, this.A03);
        frameLayout2.addView(c2372aNA02, layoutParams);
        frameLayout.addView(frameLayout2);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A09(android.widget.FrameLayout r14, com.instagram.common.viewpoint.core.ViewOnClickListenerC1961Kr r15) {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.instagram.common.viewpoint.core.C2492cJ.A09(android.widget.FrameLayout, com.facebook.ads.redexgen.X.Kr):void");
    }

    private void A0A(ViewOnClickListenerC1961Kr viewOnClickListenerC1961Kr) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        viewOnClickListenerC1961Kr.setPadding(this.A04, this.A03, this.A04, this.A03);
        viewOnClickListenerC1961Kr.setTextSize(14.0f);
        viewOnClickListenerC1961Kr.A0D();
        viewOnClickListenerC1961Kr.setIncludeFontPadding(true);
        viewOnClickListenerC1961Kr.setLayoutParams(layoutParams);
        viewOnClickListenerC1961Kr.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        YB.A0V(viewOnClickListenerC1961Kr, YB.A06(-1, this.A00));
        viewOnClickListenerC1961Kr.setId(View.generateViewId());
        if (viewOnClickListenerC1961Kr.getParent() != null) {
            ((ViewGroup) viewOnClickListenerC1961Kr.getParent()).removeView(viewOnClickListenerC1961Kr);
        }
    }

    public static /* synthetic */ void A0B(ViewOnClickListenerC1961Kr viewOnClickListenerC1961Kr, View view) {
        viewOnClickListenerC1961Kr.A0E(A02(63, 4, 71));
        viewOnClickListenerC1961Kr.setVisibility(4);
    }

    public final View A0C(ViewOnClickListenerC1961Kr viewOnClickListenerC1961Kr) {
        if (viewOnClickListenerC1961Kr != null) {
            viewOnClickListenerC1961Kr.setV2Design(true);
        }
        return A0D(viewOnClickListenerC1961Kr, null);
    }

    public final View A0D(ViewOnClickListenerC1961Kr viewOnClickListenerC1961Kr, ImageView imageView) {
        this.A0A = viewOnClickListenerC1961Kr;
        this.A0B = imageView != null;
        FrameLayout frameLayout = new FrameLayout(this.A0K);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        C2463bq c2463bq = new C2463bq(this.A0K, this.A0H.A01(), true, false, false);
        c2463bq.A04(this.A0I.A0G(), this.A0I.A0E().toLowerCase(Locale.getDefault()), null, false, false);
        c2463bq.setAlignment(17);
        c2463bq.setTitleTextSize(28);
        c2463bq.setDescriptionTextSize(13);
        c2463bq.A02();
        c2463bq.setPadding(this.A05, 0, this.A05, 0);
        LinearLayout linearLayout = new LinearLayout(this.A0K);
        linearLayout.setClickable(true);
        if (C2213Up.A1D(this.A0K)) {
            linearLayout.setOnClickListener(new ViewOnClickListenerC2490cH(this, viewOnClickListenerC1961Kr));
        }
        linearLayout.setPadding(0, -this.A04, 0, 0);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        if (imageView != null) {
            if (imageView.getParent() != null) {
                ((ViewGroup) imageView.getParent()).removeView(imageView);
            }
            linearLayout.addView(imageView);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, this.A03, 0, this.A07);
        linearLayout.addView(c2463bq, layoutParams);
        TextView textViewA01 = A01();
        if (textViewA01 != null) {
            new LinearLayout.LayoutParams(-2, -2).setMargins(0, this.A07, 0, this.A03);
            linearLayout.addView(textViewA01);
        }
        if (viewOnClickListenerC1961Kr != null) {
            A0A(viewOnClickListenerC1961Kr);
            linearLayout.addView(viewOnClickListenerC1961Kr, layoutParams);
            if (TextUtils.isEmpty(viewOnClickListenerC1961Kr.getText())) {
                YB.A0H(viewOnClickListenerC1961Kr);
            }
        }
        linearLayout.setAlpha(1.0f);
        A05(frameLayout);
        frameLayout.addView(linearLayout);
        A09(frameLayout, viewOnClickListenerC1961Kr);
        if (this.A0G.A2M()) {
            A06(frameLayout);
        }
        AbstractC2928jd abstractC2928jd = this.A0G;
        String[] strArr = A0O;
        if (strArr[0].charAt(31) == strArr[6].charAt(31)) {
            throw new RuntimeException();
        }
        A0O[2] = "4iwGVt394BTmmSYCgqRVgc6es";
        if (abstractC2928jd.A2W()) {
            A08(frameLayout);
        } else if (this.A0G.A2V()) {
            A07(frameLayout);
        }
        return frameLayout;
    }

    public final ViewOnClickListenerC1961Kr A0E() {
        return this.A0A;
    }

    public final void A0F() {
        if (this.A08 != null) {
            this.A08.A0O();
        }
        C2368aJ c2368aJ = this.A09;
        String[] strArr = A0O;
        if (strArr[4].charAt(0) != strArr[7].charAt(0)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0O;
        strArr2[3] = "2Z0HXqlllvltE4fpmlk2k5YgzqGJ81zY";
        strArr2[1] = "EMsyCAj6WMyQurvXYMEHBK7qX1GDVftC";
        if (c2368aJ != null) {
            this.A09.A0O();
        }
    }

    public final /* synthetic */ void A0G(View view) {
        this.A0K.A0F().AB0();
        this.A0M.A4j(A02(18, 45, 88));
    }

    public final void A0H(boolean z10) {
        if (!z10 && this.A08 != null) {
            this.A08.A0P();
        }
        if (this.A09 != null) {
            this.A09.A0P();
        }
    }

    public final void A0I(boolean z10) {
        this.A0D = z10;
    }
}
