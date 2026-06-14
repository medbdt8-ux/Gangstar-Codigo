package io.bidmachine.iab.utils;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes9.dex */
public class IabElementStyle implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f56741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f56742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f56743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f56744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f56745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f56746f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f56747g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Float f56748h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Float f56749i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Integer f56750j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Integer f56751k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Integer f56752l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Integer f56753m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Integer f56754n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Integer f56755o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Integer f56756p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Integer f56757q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f56758r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Float f56759s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Float f56760t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Float f56761u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Integer f56762v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Float f56763w;

    public IabElementStyle() {
    }

    public void applyAlignment(@NonNull FrameLayout.LayoutParams layoutParams) {
        layoutParams.gravity = positionAsGravity();
    }

    public void applyMargin(@NonNull Context context, @NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
        marginLayoutParams.leftMargin = getMarginLeft(context).intValue();
        marginLayoutParams.topMargin = getMarginTop(context).intValue();
        marginLayoutParams.rightMargin = getMarginRight(context).intValue();
        marginLayoutParams.bottomMargin = getMarginBottom(context).intValue();
    }

    public void applyPadding(@NonNull Context context, @NonNull View view) {
        view.setPadding(getPaddingLeft(context).intValue(), getPaddingTop(context).intValue(), getPaddingRight(context).intValue(), getPaddingBottom(context).intValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void applyRelativeAlignment(@androidx.annotation.NonNull android.widget.RelativeLayout.LayoutParams r4) {
        /*
            r3 = this;
            java.lang.Integer r0 = r3.getHorizontalPosition()
            int r0 = r0.intValue()
            r1 = 1
            r2 = 17
            if (r0 == r1) goto L22
            r1 = 3
            if (r0 == r1) goto L1c
            r1 = 5
            if (r0 == r1) goto L16
            if (r0 == r2) goto L22
            goto L27
        L16:
            r0 = 11
            r4.addRule(r0)
            goto L27
        L1c:
            r0 = 9
            r4.addRule(r0)
            goto L27
        L22:
            r0 = 14
            r4.addRule(r0)
        L27:
            java.lang.Integer r0 = r3.getVerticalPosition()
            int r0 = r0.intValue()
            r1 = 16
            if (r0 == r1) goto L4a
            if (r0 == r2) goto L4a
            r1 = 48
            if (r0 == r1) goto L44
            r1 = 80
            if (r0 == r1) goto L3e
            goto L4f
        L3e:
            r0 = 12
            r4.addRule(r0)
            goto L4f
        L44:
            r0 = 10
            r4.addRule(r0)
            goto L4f
        L4a:
            r0 = 15
            r4.addRule(r0)
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.iab.utils.IabElementStyle.applyRelativeAlignment(android.widget.RelativeLayout$LayoutParams):void");
    }

    @NonNull
    public IabElementStyle copyWith(@Nullable IabElementStyle iabElementStyle) {
        IabElementStyle iabElementStyle2 = new IabElementStyle();
        iabElementStyle2.merge(this);
        iabElementStyle2.merge(iabElementStyle);
        return iabElementStyle2;
    }

    @Nullable
    public String getContent() {
        return this.f56758r;
    }

    @NonNull
    public Integer getFillColor() {
        Integer num = this.f56742b;
        return num != null ? num : Integer.valueOf(Assets.f56725c);
    }

    @NonNull
    public Float getFontSize(@NonNull Context context) {
        return this.f56763w != null ? Float.valueOf(Utils.dpToPx(context, r0.floatValue())) : Float.valueOf(Utils.dpToPx(context, 16.0f));
    }

    @NonNull
    public Integer getFontStyle() {
        Integer num = this.f56762v;
        if (num != null) {
            return num;
        }
        return 0;
    }

    @NonNull
    public Integer getHeight(@NonNull Context context) {
        Float f10 = this.f56761u;
        if (f10 != null) {
            return f10.floatValue() == -1.0f ? Integer.valueOf(this.f56761u.intValue()) : this.f56761u.floatValue() == -2.0f ? Integer.valueOf(this.f56761u.intValue()) : Integer.valueOf(Utils.dpToPx(context, this.f56761u.floatValue()));
        }
        return -2;
    }

    @Nullable
    public Float getHideAfter() {
        return this.f56749i;
    }

    @NonNull
    public Integer getHorizontalPosition() {
        Integer num = this.f56745e;
        if (num != null) {
            return num;
        }
        return 3;
    }

    @NonNull
    public Integer getMarginBottom(@NonNull Context context) {
        if (this.f56757q != null) {
            return Integer.valueOf(Utils.dpToPx(context, r0.intValue()));
        }
        return 0;
    }

    @NonNull
    public Integer getMarginLeft(@NonNull Context context) {
        if (this.f56754n != null) {
            return Integer.valueOf(Utils.dpToPx(context, r0.intValue()));
        }
        return 0;
    }

    @NonNull
    public Integer getMarginRight(@NonNull Context context) {
        if (this.f56756p != null) {
            return Integer.valueOf(Utils.dpToPx(context, r0.intValue()));
        }
        return 0;
    }

    @NonNull
    public Integer getMarginTop(@NonNull Context context) {
        if (this.f56755o != null) {
            return Integer.valueOf(Utils.dpToPx(context, r0.intValue()));
        }
        return 0;
    }

    @NonNull
    public Float getOpacity() {
        Float f10 = this.f56748h;
        return f10 != null ? f10 : Float.valueOf(1.0f);
    }

    @NonNull
    public Integer getPaddingBottom(@NonNull Context context) {
        if (this.f56753m != null) {
            return Integer.valueOf(Utils.dpToPx(context, r0.intValue()));
        }
        return 0;
    }

    @NonNull
    public Integer getPaddingLeft(@NonNull Context context) {
        if (this.f56750j != null) {
            return Integer.valueOf(Utils.dpToPx(context, r0.intValue()));
        }
        return 0;
    }

    @NonNull
    public Integer getPaddingRight(@NonNull Context context) {
        if (this.f56751k != null) {
            return Integer.valueOf(Utils.dpToPx(context, r0.intValue()));
        }
        return 0;
    }

    @NonNull
    public Integer getPaddingTop(@NonNull Context context) {
        if (this.f56752l != null) {
            return Integer.valueOf(Utils.dpToPx(context, r0.intValue()));
        }
        return 0;
    }

    @NonNull
    public Integer getStrokeColor() {
        Integer num = this.f56741a;
        return num != null ? num : Integer.valueOf(Assets.f56723a);
    }

    @NonNull
    public Float getStrokeWidth(@NonNull Context context) {
        return this.f56759s != null ? Float.valueOf(Utils.dpToPx(context, r0.floatValue())) : Float.valueOf(0.0f);
    }

    @Nullable
    public String getStyle() {
        return this.f56747g;
    }

    @NonNull
    public Integer getVerticalPosition() {
        Integer num = this.f56746f;
        if (num != null) {
            return num;
        }
        return 48;
    }

    @NonNull
    public Integer getWidth(@NonNull Context context) {
        Float f10 = this.f56760t;
        if (f10 != null) {
            return f10.floatValue() == -1.0f ? Integer.valueOf(this.f56760t.intValue()) : this.f56760t.floatValue() == -2.0f ? Integer.valueOf(this.f56760t.intValue()) : Integer.valueOf(Utils.dpToPx(context, this.f56760t.floatValue()));
        }
        return -2;
    }

    public boolean hasFillColor() {
        return this.f56742b != null;
    }

    public boolean hasStrokeColor() {
        return this.f56741a != null;
    }

    @NonNull
    public Boolean isOutlined() {
        Boolean bool = this.f56743c;
        return bool != null ? bool : Boolean.FALSE;
    }

    @NonNull
    public Boolean isVisible() {
        Boolean bool = this.f56744d;
        return bool != null ? bool : Boolean.TRUE;
    }

    public void merge(@Nullable IabElementStyle iabElementStyle) {
        if (iabElementStyle == null) {
            return;
        }
        Integer num = iabElementStyle.f56741a;
        if (num != null) {
            this.f56741a = num;
        }
        Integer num2 = iabElementStyle.f56742b;
        if (num2 != null) {
            this.f56742b = num2;
        }
        Boolean bool = iabElementStyle.f56743c;
        if (bool != null) {
            this.f56743c = bool;
        }
        Boolean bool2 = iabElementStyle.f56744d;
        if (bool2 != null) {
            this.f56744d = bool2;
        }
        Integer num3 = iabElementStyle.f56745e;
        if (num3 != null) {
            this.f56745e = num3;
        }
        Integer num4 = iabElementStyle.f56746f;
        if (num4 != null) {
            this.f56746f = num4;
        }
        String str = iabElementStyle.f56747g;
        if (str != null) {
            this.f56747g = str;
        }
        Float f10 = iabElementStyle.f56748h;
        if (f10 != null) {
            this.f56748h = f10;
        }
        Float f11 = iabElementStyle.f56749i;
        if (f11 != null) {
            this.f56749i = f11;
        }
        Integer num5 = iabElementStyle.f56750j;
        if (num5 != null) {
            this.f56750j = num5;
        }
        Integer num6 = iabElementStyle.f56751k;
        if (num6 != null) {
            this.f56751k = num6;
        }
        Integer num7 = iabElementStyle.f56752l;
        if (num7 != null) {
            this.f56752l = num7;
        }
        Integer num8 = iabElementStyle.f56753m;
        if (num8 != null) {
            this.f56753m = num8;
        }
        Integer num9 = iabElementStyle.f56754n;
        if (num9 != null) {
            this.f56754n = num9;
        }
        Integer num10 = iabElementStyle.f56756p;
        if (num10 != null) {
            this.f56756p = num10;
        }
        Integer num11 = iabElementStyle.f56755o;
        if (num11 != null) {
            this.f56755o = num11;
        }
        Integer num12 = iabElementStyle.f56757q;
        if (num12 != null) {
            this.f56757q = num12;
        }
        String str2 = iabElementStyle.f56758r;
        if (str2 != null) {
            this.f56758r = str2;
        }
        Float f12 = iabElementStyle.f56759s;
        if (f12 != null) {
            this.f56759s = f12;
        }
        Float f13 = iabElementStyle.f56760t;
        if (f13 != null) {
            this.f56760t = f13;
        }
        Float f14 = iabElementStyle.f56761u;
        if (f14 != null) {
            this.f56761u = f14;
        }
        Integer num13 = iabElementStyle.f56762v;
        if (num13 != null) {
            this.f56762v = num13;
        }
        Float f15 = iabElementStyle.f56763w;
        if (f15 != null) {
            this.f56763w = f15;
        }
    }

    public int positionAsGravity() {
        return getVerticalPosition().intValue() | getHorizontalPosition().intValue();
    }

    public void setContent(@Nullable String str) {
        this.f56758r = str;
    }

    public void setFillColor(@Nullable Integer num) {
        this.f56742b = num;
    }

    public void setFontSize(@Nullable Float f10) {
        this.f56763w = f10;
    }

    public void setFontStyle(@Nullable Integer num) {
        this.f56762v = num;
    }

    public void setHeight(@Nullable Number number) {
        this.f56761u = number != null ? Float.valueOf(number.floatValue()) : null;
    }

    public void setHideAfter(@Nullable Float f10) {
        this.f56749i = f10;
    }

    public void setHorizontalPosition(@Nullable Integer num) {
        this.f56745e = num;
    }

    public void setMargin(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4) {
        this.f56754n = num;
        this.f56755o = num2;
        this.f56756p = num3;
        this.f56757q = num4;
    }

    public void setMarginBottom(@Nullable Integer num) {
        this.f56757q = num;
    }

    public void setMarginLeft(@Nullable Integer num) {
        this.f56754n = num;
    }

    public void setMarginRight(@Nullable Integer num) {
        this.f56756p = num;
    }

    public void setMarginTop(@Nullable Integer num) {
        this.f56755o = num;
    }

    public void setOpacity(@Nullable Float f10) {
        this.f56748h = f10;
    }

    public void setOutlined(@Nullable Boolean bool) {
        this.f56743c = bool;
    }

    public void setPadding(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4) {
        this.f56750j = num;
        this.f56752l = num2;
        this.f56751k = num3;
        this.f56753m = num4;
    }

    public void setPaddingBottom(@Nullable Integer num) {
        this.f56753m = num;
    }

    public void setPaddingLeft(@Nullable Integer num) {
        this.f56750j = num;
    }

    public void setPaddingRight(@Nullable Integer num) {
        this.f56751k = num;
    }

    public void setPaddingTop(@Nullable Integer num) {
        this.f56752l = num;
    }

    public void setStrokeColor(@Nullable Integer num) {
        this.f56741a = num;
    }

    public void setStrokeWidth(@Nullable Float f10) {
        this.f56759s = f10;
    }

    public void setStyle(@Nullable String str) {
        this.f56747g = str;
    }

    public void setVerticalPosition(@Nullable Integer num) {
        this.f56746f = num;
    }

    public void setVisible(@Nullable Boolean bool) {
        this.f56744d = bool;
    }

    public void setWidth(@Nullable Number number) {
        this.f56760t = number != null ? Float.valueOf(number.floatValue()) : null;
    }

    public IabElementStyle(@Nullable IabElementStyle iabElementStyle) {
        merge(iabElementStyle);
    }

    public void setMargin(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            setMargin(null, null, null, null);
            return;
        }
        String[] strArrSplit = str.split(" ");
        if (strArrSplit.length == 1) {
            int iIntValue = Utils.convertCssSizeToPx(strArrSplit[0]).intValue();
            setMargin(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue));
            return;
        }
        if (strArrSplit.length == 2) {
            int iIntValue2 = Utils.convertCssSizeToPx(strArrSplit[0]).intValue();
            int iIntValue3 = Utils.convertCssSizeToPx(strArrSplit[1]).intValue();
            setMargin(Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue2));
        } else {
            if (strArrSplit.length == 3) {
                int iIntValue4 = Utils.convertCssSizeToPx(strArrSplit[0]).intValue();
                int iIntValue5 = Utils.convertCssSizeToPx(strArrSplit[1]).intValue();
                setMargin(Integer.valueOf(iIntValue5), Integer.valueOf(iIntValue4), Integer.valueOf(iIntValue5), Integer.valueOf(Utils.convertCssSizeToPx(strArrSplit[2]).intValue()));
                return;
            }
            if (strArrSplit.length == 4) {
                setMargin(Integer.valueOf(Utils.convertCssSizeToPx(strArrSplit[3]).intValue()), Integer.valueOf(Utils.convertCssSizeToPx(strArrSplit[0]).intValue()), Integer.valueOf(Utils.convertCssSizeToPx(strArrSplit[1]).intValue()), Integer.valueOf(Utils.convertCssSizeToPx(strArrSplit[2]).intValue()));
            }
        }
    }

    public void setPadding(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            setPadding(null, null, null, null);
            return;
        }
        String[] strArrSplit = str.split(" ");
        if (strArrSplit.length == 1) {
            int iIntValue = Utils.convertCssSizeToPx(strArrSplit[0]).intValue();
            setPadding(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue));
            return;
        }
        if (strArrSplit.length == 2) {
            int iIntValue2 = Utils.convertCssSizeToPx(strArrSplit[0]).intValue();
            int iIntValue3 = Utils.convertCssSizeToPx(strArrSplit[1]).intValue();
            setPadding(Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue2));
        } else {
            if (strArrSplit.length == 3) {
                int iIntValue4 = Utils.convertCssSizeToPx(strArrSplit[0]).intValue();
                int iIntValue5 = Utils.convertCssSizeToPx(strArrSplit[1]).intValue();
                setPadding(Integer.valueOf(iIntValue5), Integer.valueOf(iIntValue4), Integer.valueOf(iIntValue5), Integer.valueOf(Utils.convertCssSizeToPx(strArrSplit[2]).intValue()));
                return;
            }
            if (strArrSplit.length == 4) {
                setPadding(Integer.valueOf(Utils.convertCssSizeToPx(strArrSplit[3]).intValue()), Integer.valueOf(Utils.convertCssSizeToPx(strArrSplit[0]).intValue()), Integer.valueOf(Utils.convertCssSizeToPx(strArrSplit[1]).intValue()), Integer.valueOf(Utils.convertCssSizeToPx(strArrSplit[2]).intValue()));
            }
        }
    }
}
