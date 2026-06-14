package com.bytedance.sdk.openadsdk.core.rq.ud.qdl;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ud.mml;
import com.bytedance.adsdk.ud.to;
import com.bytedance.adsdk.ugeno.mzz;
import com.bytedance.adsdk.ugeno.qdl;
import com.bytedance.adsdk.ugeno.ud.lnr;
import com.bytedance.adsdk.ugeno.wd.jpc;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class qdl extends lnr<ud> {

    /* JADX INFO: renamed from: ca, reason: collision with root package name */
    private boolean f13067ca;
    protected HashMap<String, Bitmap> dps;
    private boolean gsp;
    private float hr;
    protected ImageView.ScaleType iw;
    private String kr;
    protected ImageView.ScaleType lme;
    protected String qdl;
    private boolean syy;
    private int tdy;
    private boolean xx;
    private float ygv;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.rq.ud.qdl.qdl$1, reason: invalid class name */
    class AnonymousClass1 implements mml {
        AnonymousClass1() {
        }

        @Override // com.bytedance.adsdk.ud.mml
        public Bitmap qdl(final to toVar) {
            final String strQdl;
            if (toVar == null) {
                return null;
            }
            String str = toVar.to();
            String strTvp = toVar.tvp();
            if (!TextUtils.isEmpty(str) && TextUtils.isEmpty(strTvp)) {
                strQdl = com.bytedance.adsdk.ugeno.lnr.ud.qdl(str, ((lnr) qdl.this).mml);
            } else if (!TextUtils.isEmpty(strTvp) && TextUtils.isEmpty(str)) {
                strQdl = com.bytedance.adsdk.ugeno.lnr.ud.qdl(strTvp, ((lnr) qdl.this).mml);
            } else if (TextUtils.isEmpty(strTvp) || TextUtils.isEmpty(str)) {
                strQdl = null;
            } else {
                strQdl = com.bytedance.adsdk.ugeno.lnr.ud.qdl(str, ((lnr) qdl.this).mml) + com.bytedance.adsdk.ugeno.lnr.ud.qdl(strTvp, ((lnr) qdl.this).mml);
            }
            if (TextUtils.isEmpty(strQdl)) {
                return null;
            }
            Bitmap bitmap = qdl.this.dps.get(strQdl);
            if (bitmap != null) {
                return bitmap;
            }
            mzz.qdl().ud().qdl(((lnr) qdl.this).tvp, strQdl, new qdl.InterfaceC0177qdl() { // from class: com.bytedance.sdk.openadsdk.core.rq.ud.qdl.qdl.1.1
                @Override // com.bytedance.adsdk.ugeno.qdl.InterfaceC0177qdl
                public void qdl(Bitmap bitmap2) {
                    if (bitmap2 != null) {
                        final Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap2, toVar.qdl(), toVar.ud(), false);
                        qdl.this.dps.put(strQdl, bitmapCreateScaledBitmap);
                        jpc.qdl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rq.ud.qdl.qdl.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((ud) ((lnr) qdl.this).mzz).qdl(toVar.jpc(), bitmapCreateScaledBitmap);
                            }
                        });
                    }
                }
            });
            return qdl.this.dps.get(strQdl);
        }
    }

    public qdl(Context context) {
        super(context);
        this.kr = "images";
        this.gsp = true;
        this.hr = 1.0f;
        this.iw = ImageView.ScaleType.FIT_CENTER;
        this.lme = ImageView.ScaleType.FIT_XY;
        this.dps = new HashMap<>();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private ImageView.ScaleType bjy(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    b10 = 0;
                }
                break;
            case -1274298614:
                if (str.equals("fitEnd")) {
                    b10 = 1;
                }
                break;
            case -522179887:
                if (str.equals("fitStart")) {
                    b10 = 2;
                }
                break;
            case -340708175:
                if (str.equals("centerInside")) {
                    b10 = 3;
                }
                break;
            case 97441490:
                if (str.equals("fitXY")) {
                    b10 = 4;
                }
                break;
            case 520762310:
                if (str.equals("fitCenter")) {
                    b10 = 5;
                }
                break;
            case 1161480325:
                if (str.equals("centerCrop")) {
                    b10 = 6;
                }
                break;
        }
        switch (b10) {
            case 0:
                return ImageView.ScaleType.CENTER;
            case 1:
                return ImageView.ScaleType.FIT_END;
            case 2:
                return ImageView.ScaleType.FIT_START;
            case 3:
                return ImageView.ScaleType.CENTER_INSIDE;
            case 4:
            default:
                return scaleType;
            case 5:
                return ImageView.ScaleType.FIT_CENTER;
            case 6:
                return ImageView.ScaleType.CENTER_CROP;
        }
    }

    private ImageView.ScaleType jtx(String str) {
        ImageView.ScaleType scaleType;
        scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        switch (str) {
            case "center":
            case "none":
                return ImageView.ScaleType.CENTER;
            case "fit":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
                return ImageView.ScaleType.CENTER_CROP;
            case "fill":
            default:
                return scaleType;
        }
    }

    private String rdp(String str) {
        return (!TextUtils.isEmpty(str) && str.contains("local")) ? str.contains("shake_phone") ? "lottie_json/shake_phone.json" : str.contains("swipe_right") ? "lottie_json/swipe_right.json" : "" : "";
    }

    @Override // com.bytedance.adsdk.ugeno.ud.lnr
    /* JADX INFO: renamed from: lnr, reason: merged with bridge method [inline-methods] */
    public ud qdl() {
        ud udVar = new ud(this.f11910ud);
        udVar.qdl(this);
        return udVar;
    }

    public void mml() {
        T t10 = this.mzz;
        if (t10 != 0) {
            ((ud) t10).qdl();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ud.lnr
    public void ud() {
        super.ud();
        ((ud) this.mzz).setProgress(this.ygv);
        if (this.hr <= 0.0f) {
            this.hr = 1.0f;
        }
        ((ud) this.mzz).setSpeed(this.hr);
        if (this.qdl.startsWith("local")) {
            ((ud) this.mzz).setAnimation(rdp(this.qdl));
            ((ud) this.mzz).setImageAssetsFolder(this.kr);
        } else {
            ((ud) this.mzz).setAnimationFromUrl(this.qdl);
        }
        ((ud) this.mzz).setImageAssetDelegate(new AnonymousClass1());
        if (kdv()) {
            ((ud) this.mzz).setScaleType(this.lme);
        } else {
            ((ud) this.mzz).setScaleType(this.iw);
        }
        if (kdv()) {
            ((ud) this.mzz).setRepeatCount(this.tdy);
        } else {
            ((ud) this.mzz).qdl(this.syy);
        }
        if (!kdv()) {
            T t10 = this.mzz;
            if (t10 != 0) {
                ((ud) t10).qdl();
                return;
            }
            return;
        }
        T t11 = this.mzz;
        if (t11 == 0 || !this.gsp) {
            return;
        }
        ((ud) t11).qdl();
    }

    @Override // com.bytedance.adsdk.ugeno.ud.lnr
    public void qdl(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.qdl(str, str2);
        str.hashCode();
        switch (str) {
            case "scaleMode":
                this.lme = jtx(str2);
                break;
            case "scaleType":
                this.iw = bjy(str2);
                break;
            case "progress":
                this.ygv = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 0.0f);
                break;
            case "imagePath":
                this.kr = str2;
                break;
            case "autoReverse":
                this.xx = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, false);
                break;
            case "src":
                this.qdl = com.bytedance.sdk.openadsdk.core.rq.lnr.qdl(str2);
                break;
            case "loop":
                if (kdv()) {
                    this.tdy = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 0);
                    break;
                } else {
                    this.syy = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, false);
                    break;
                }
                break;
            case "speed":
                this.hr = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, 1.0f);
                break;
            case "autoPlay":
                this.f13067ca = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, false);
                break;
            case "autoplay":
                this.gsp = com.bytedance.adsdk.ugeno.wd.lnr.qdl(str2, true);
                break;
        }
    }

    public void qdl(AnimatorListenerAdapter animatorListenerAdapter) {
        ((ud) this.mzz).qdl(animatorListenerAdapter);
    }
}
