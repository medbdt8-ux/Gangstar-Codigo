package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.view.Choreographer;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class ja {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static ja f2658;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private ji f2659;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Choreographer.FrameCallback f2662;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private boolean f2663;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private HashMap<il, it> f2661 = new HashMap<>();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private Handler f2660 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ja$2, reason: invalid class name */
    final class AnonymousClass2 extends it {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        final /* synthetic */ il f2673;

        AnonymousClass2(il ilVar) {
            this.f2673 = ilVar;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.it
        /* JADX INFO: renamed from: ｋ */
        public final void mo4866() {
            ja.this.f2661.put(this.f2673, new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ja.2.5
                @Override // com.ironsource.adqualitysdk.sdk.i.it
                /* JADX INFO: renamed from: ｋ */
                public final void mo4866() {
                    AnonymousClass2.this.f2673.mo6427();
                }
            });
            ja.m7175(ja.this);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ja$4, reason: invalid class name */
    final class AnonymousClass4 extends it {

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private /* synthetic */ il f2676;

        AnonymousClass4(il ilVar) {
            this.f2676 = ilVar;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.it
        /* JADX INFO: renamed from: ｋ */
        public final void mo4866() {
            ja.this.f2661.remove(this.f2676);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ja$5, reason: invalid class name */
    final class AnonymousClass5 extends it {
        AnonymousClass5() {
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.it
        /* JADX INFO: renamed from: ｋ */
        public final void mo4866() {
            if (ja.this.f2659 == null) {
                ja.this.f2659 = new ji() { // from class: com.ironsource.adqualitysdk.sdk.i.ja.5.4
                    @Override // com.ironsource.adqualitysdk.sdk.i.ji, com.ironsource.adqualitysdk.sdk.i.jh
                    /* JADX INFO: renamed from: ﻐ */
                    public final void mo4967(Activity activity) {
                        t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ja.5.4.5
                            @Override // com.ironsource.adqualitysdk.sdk.i.it
                            /* JADX INFO: renamed from: ｋ */
                            public final void mo4866() {
                                final ja jaVar = ja.this;
                                t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ja.3
                                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                                    /* JADX INFO: renamed from: ｋ */
                                    public final void mo4866() {
                                        ja.m7166(ja.this);
                                    }
                                });
                            }
                        });
                    }

                    @Override // com.ironsource.adqualitysdk.sdk.i.ji, com.ironsource.adqualitysdk.sdk.i.jh
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4968(Activity activity) {
                        t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ja.5.4.4
                            @Override // com.ironsource.adqualitysdk.sdk.i.it
                            /* JADX INFO: renamed from: ｋ */
                            public final void mo4866() {
                                ja.m7175(ja.this);
                            }
                        });
                    }
                };
                ja.this.f2660.post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ja.5.3
                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        jg.m7241().m7247(ja.this.f2659);
                        t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ja.5.3.5
                            @Override // com.ironsource.adqualitysdk.sdk.i.it
                            /* JADX INFO: renamed from: ｋ */
                            public final void mo4866() {
                                ja.m7175(ja.this);
                            }
                        });
                    }
                });
            }
        }
    }

    private ja() {
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    static /* synthetic */ boolean m7166(ja jaVar) {
        jaVar.f2663 = false;
        return false;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    static /* synthetic */ HashMap m7168(ja jaVar) {
        return new HashMap(jaVar.f2661);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized void m7178() {
        t.m7577(new AnonymousClass5());
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m7179(il ilVar) {
        t.m7577(new AnonymousClass2(ilVar));
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static synchronized ja m7172() {
        try {
            if (f2658 == null) {
                f2658 = new ja();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2658;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ void m7175(ja jaVar) {
        if (jaVar.f2663 || new HashMap(jaVar.f2661).isEmpty()) {
            return;
        }
        jaVar.f2663 = true;
        t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.ja.1
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                if (!ja.this.f2663) {
                    ja.this.f2662 = null;
                    return;
                }
                HashMap mapM7168 = ja.m7168(ja.this);
                Iterator it = mapM7168.keySet().iterator();
                while (it.hasNext()) {
                    ja.this.f2660.post((Runnable) mapM7168.get((il) it.next()));
                }
                if (ja.this.f2662 == null) {
                    ja.this.f2662 = new Choreographer.FrameCallback() { // from class: com.ironsource.adqualitysdk.sdk.i.ja.1.5

                        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                        private static int f2665 = 0;

                        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
                        private static int f2666 = 1;

                        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                        private static char f2667 = 12880;

                        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                        private static char f2668 = 10221;

                        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                        private static char f2669 = 39752;

                        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                        private static char f2670 = 17744;

                        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                        private static String m7180(String str, int i10) {
                            String str2;
                            Object charArray = str;
                            if (str != null) {
                                charArray = str.toCharArray();
                            }
                            char[] cArr = (char[]) charArray;
                            synchronized (n.f2972) {
                                try {
                                    char[] cArr2 = new char[cArr.length];
                                    n.f2971 = 0;
                                    char[] cArr3 = new char[2];
                                    while (true) {
                                        int i11 = n.f2971;
                                        if (i11 < cArr.length) {
                                            cArr3[0] = cArr[i11];
                                            cArr3[1] = cArr[i11 + 1];
                                            int i12 = 58224;
                                            for (int i13 = 0; i13 < 16; i13++) {
                                                char c10 = cArr3[1];
                                                char c11 = cArr3[0];
                                                char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f2669)) ^ ((c11 >>> 5) + f2667)));
                                                cArr3[1] = c12;
                                                cArr3[0] = (char) (c11 - (((c12 >>> 5) + f2670) ^ ((c12 + i12) ^ ((c12 << 4) + f2668))));
                                                i12 -= 40503;
                                            }
                                            int i14 = n.f2971;
                                            cArr2[i14] = cArr3[0];
                                            cArr2[i14 + 1] = cArr3[1];
                                            n.f2971 = i14 + 2;
                                        } else {
                                            str2 = new String(cArr2, 0, i10);
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return str2;
                        }

                        @Override // android.view.Choreographer.FrameCallback
                        public final void doFrame(long j10) {
                            f2665 = (f2666 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
                            try {
                                t.m7586(this);
                                int i10 = f2666 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
                                f2665 = i10 % 128;
                                if (i10 % 2 != 0) {
                                    throw null;
                                }
                            } catch (Throwable th) {
                                k.m7400(m7180("췻ꔖꭺ⦖Ы耔뽛൦ׅ᷄\uf110빇", (Process.myPid() >> 22) + 12).intern(), m7180("퇌℞㩭៲讕ቩ쯧塢䑹㡈\ud855늎ﰶ飾", ExpandableListView.getPackedPositionType(0L) + 14).intern(), th, false);
                            }
                        }
                    };
                }
                Choreographer.getInstance().postFrameCallback(ja.this.f2662);
            }
        });
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m7177(il ilVar) {
        t.m7577(new AnonymousClass4(ilVar));
    }
}
