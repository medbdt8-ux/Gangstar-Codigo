package com.tapjoy;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class TJSplitWebView extends RelativeLayout {
    public final int A;
    public boolean B;
    public int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TJWebView f53101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h0 f53102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h0 f53103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f53104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f53105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f53106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Uri f53107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HashSet f53108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final JSONObject f53109i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TJAdUnitJSBridge f53110j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f53111k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Boolean f53112l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f53113m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public RelativeLayout f53114n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public FrameLayout f53115o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ProgressBar f53116p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public TextView f53117q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TJImageButton f53118r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TJImageButton f53119s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f53120t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f53121u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f53122v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f53123w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f53124x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f53125y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f53126z;

    public TJSplitWebView(Context context, JSONObject jSONObject, int i10, TJAdUnitJSBridge tJAdUnitJSBridge) {
        String str;
        boolean z10;
        int iOptInt;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i11;
        String str7;
        int i12;
        String str8;
        boolean z11;
        String str9;
        boolean z12;
        RelativeLayout.LayoutParams layoutParams;
        TJSplitWebView tJSplitWebView;
        String str10;
        boolean zOptBoolean;
        boolean zOptBoolean2;
        String str11;
        int i13;
        String str12;
        String str13;
        String str14;
        String strOptString;
        int i14;
        super(context);
        this.f53125y = 2;
        this.f53126z = 40;
        this.B = false;
        this.C = -1;
        this.f53110j = tJAdUnitJSBridge;
        this.f53111k = context;
        this.A = i10;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(TJAdUnitConstants.String.SPLIT_VIEW_LAYOUT);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(TJAdUnitConstants.String.SPLIT_VIEW_EXIT_HOSTS);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(TJAdUnitConstants.String.SPLIT_VIEW_ERROR_DIALOG_STRINGS);
        this.f53120t = jSONObject.optString(TJAdUnitConstants.String.SPLIT_VIEW_URL_FOR_EXTERNAL_OPEN);
        this.f53109i = jSONObject.optJSONObject(TJAdUnitConstants.String.SPLIT_VIEW_ANIMATION);
        setLayoutOption(jSONObjectOptJSONObject);
        setExitHosts(jSONArrayOptJSONArray);
        setErrorDialog(jSONObjectOptJSONObject2);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        TJWebView tJWebView = new TJWebView(context);
        this.f53101a = tJWebView;
        tJWebView.setId(TapjoyUtil.generateViewId());
        this.f53101a.setBackgroundColor(-1);
        this.f53101a.getSettings().setUseWideViewPort(true);
        this.f53101a.setWebViewClient(new i0(this));
        this.f53112l = Boolean.valueOf(jSONObject.optBoolean(TJAdUnitConstants.String.SPLIT_VIEW_SHOW_TOOLBAR));
        this.f53113m = jSONObject.optBoolean(TJAdUnitConstants.String.SPLIT_VIEW_SHOW_URL, true);
        ArrayList arrayList = new ArrayList();
        for (int i15 = 0; i15 < 4; i15++) {
            arrayList.add(5);
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(TJAdUnitConstants.String.APPEARANCE);
        String strOptString2 = "#bbbbbb";
        String strOptString3 = "#ffffff";
        String strOptString4 = "#dddddd";
        String strOptString5 = "#5d95ff";
        String strOptString6 = "";
        if (jSONObjectOptJSONObject3 != null) {
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject(TJAdUnitConstants.String.TOOLBAR);
            if (jSONObjectOptJSONObject4 != null) {
                this.f53112l = Boolean.valueOf(jSONObjectOptJSONObject4.optBoolean("show", false));
                strOptString3 = jSONObjectOptJSONObject4.optString(TJAdUnitConstants.String.BACKGROUND, "#ffffff");
                strOptString4 = jSONObjectOptJSONObject4.optString(TJAdUnitConstants.String.BOUNDARY, "#dddddd");
                this.f53126z = jSONObjectOptJSONObject4.optInt("height", 40);
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject3.optJSONObject("title");
            if (jSONObjectOptJSONObject5 != null) {
                String strOptString7 = jSONObjectOptJSONObject5.optString("foreground", "#5d95ff");
                strOptString6 = jSONObjectOptJSONObject5.optString("text");
                str10 = strOptString3;
                int iOptInt2 = jSONObjectOptJSONObject5.optInt(TJAdUnitConstants.String.SIZE, 14);
                String strOptString8 = jSONObjectOptJSONObject5.optString(TJAdUnitConstants.String.WEIGHT, "semibold");
                zOptBoolean2 = jSONObjectOptJSONObject5.optBoolean(TJAdUnitConstants.String.ALLOW_TAP, false);
                zOptBoolean = jSONObjectOptJSONObject5.optBoolean(TJAdUnitConstants.String.SHOW_LINK, false);
                str12 = strOptString7;
                str11 = strOptString8;
                i13 = iOptInt2;
            } else {
                str10 = strOptString3;
                zOptBoolean = false;
                zOptBoolean2 = false;
                str11 = "semibold";
                i13 = 14;
                str12 = "#5d95ff";
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject3.optJSONObject(TJAdUnitConstants.String.CLOSE_BUTTON);
            boolean z13 = zOptBoolean;
            if (jSONObjectOptJSONObject6 != null) {
                strOptString = jSONObjectOptJSONObject6.optString("foreground", "#000000");
                str13 = str12;
                int iOptInt3 = jSONObjectOptJSONObject6.optInt(TJAdUnitConstants.String.EDGE_OFFSET, 10);
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject6.optJSONArray(TJAdUnitConstants.String.INSETS);
                if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                    str14 = strOptString4;
                } else {
                    arrayList.clear();
                    str14 = strOptString4;
                    for (int i16 = 0; i16 < jSONArrayOptJSONArray2.length(); i16++) {
                        int iOptInt4 = jSONArrayOptJSONArray2.optInt(i16, -1);
                        if (iOptInt4 >= 0) {
                            arrayList.add(Integer.valueOf(iOptInt4));
                        }
                    }
                }
                i14 = iOptInt3;
            } else {
                str13 = str12;
                str14 = strOptString4;
                strOptString = "#000000";
                i14 = 10;
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject3.optJSONObject(TJAdUnitConstants.String.PROGRESS_BAR);
            if (jSONObjectOptJSONObject7 != null) {
                strOptString5 = jSONObjectOptJSONObject7.optString("foreground", "#5d95ff");
                this.f53125y = jSONObjectOptJSONObject7.optInt("height", 2);
            }
            JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject3.optJSONObject(TJAdUnitConstants.String.NAVIGATION_BUTTONS);
            if (jSONObjectOptJSONObject8 != null) {
                boolean zOptBoolean3 = jSONObjectOptJSONObject8.optBoolean("show", true);
                String strOptString9 = jSONObjectOptJSONObject8.optString(TJAdUnitConstants.String.FOREGROUND_ACTIVE, "#000000");
                strOptString2 = jSONObjectOptJSONObject8.optString(TJAdUnitConstants.String.FOREGROUND_INACTIVE, "#bbbbbb");
                z12 = z13;
                z10 = zOptBoolean3;
                str2 = strOptString9;
                str4 = strOptString5;
                str5 = strOptString6;
                i12 = i13;
                str8 = str11;
                str7 = strOptString;
                str3 = str13;
                str9 = str14;
                i11 = i14;
                z11 = zOptBoolean2;
                iOptInt = jSONObjectOptJSONObject8.optInt(TJAdUnitConstants.String.EDGE_OFFSET, 10);
            } else {
                z12 = z13;
                z10 = true;
                str2 = "#000000";
                str4 = strOptString5;
                str5 = strOptString6;
                str8 = str11;
                str7 = strOptString;
                str3 = str13;
                i11 = i14;
                z11 = zOptBoolean2;
                iOptInt = 10;
                i12 = i13;
                str9 = str14;
            }
            String str15 = str10;
            str = strOptString2;
            str6 = str15;
        } else {
            str = "#bbbbbb";
            z10 = true;
            iOptInt = 10;
            str2 = "#000000";
            str3 = "#5d95ff";
            str4 = str3;
            str5 = "";
            str6 = "#ffffff";
            i11 = 10;
            str7 = str2;
            i12 = 14;
            str8 = "semibold";
            z11 = false;
            str9 = "#dddddd";
            z12 = false;
        }
        if (this.f53112l.booleanValue()) {
            tJSplitWebView = this;
            layoutParams = layoutParams2;
            tJSplitWebView.addToolbar(str6, this.f53126z, str3, str5, i12, str8, z11, z12, str7, i11, arrayList, z10, str2, str, iOptInt);
            tJSplitWebView.addLineBreak(str9);
            tJSplitWebView.addProgressBar(str4);
            tJSplitWebView.f53101a.setWebChromeClient(new f0(tJSplitWebView));
        } else {
            layoutParams = layoutParams2;
            tJSplitWebView = this;
        }
        tJSplitWebView.addView(tJSplitWebView.f53101a, layoutParams);
        b();
    }

    public final /* synthetic */ void a() {
        Rect rect = new Rect();
        getWindowVisibleDisplayFrame(rect);
        int height = getRootView().getHeight();
        int iHeight = rect.height();
        boolean z10 = ((double) (height - iHeight)) > ((double) height) * 0.15d;
        if (z10 != this.B || Math.abs(this.C - iHeight) > 50) {
            this.B = z10;
            this.C = iHeight;
            TapjoyLog.d("Keyboard visibility changed: " + this.B + ", visible height: " + iHeight);
            int width = getWidth();
            if (z10) {
                height = iHeight;
            }
            a(width, height);
        }
    }

    public void addLineBreak(String str) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f53115o = frameLayout;
        frameLayout.setBackgroundColor(Color.parseColor(str));
        addView(this.f53115o);
    }

    public void addProgressBar(String str) {
        ProgressBar progressBar = new ProgressBar(this.f53111k, null, R.attr.progressBarStyleHorizontal);
        this.f53116p = progressBar;
        progressBar.setMax(100);
        this.f53116p.setProgressTintList(ColorStateList.valueOf(Color.parseColor(str)));
        this.f53116p.setProgressBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#dddddd")));
        addView(this.f53116p);
    }

    public void addToolbar(String str, int i10, String str2, String str3, int i11, String str4, boolean z10, boolean z11, String str5, int i12, List<Integer> list, boolean z12, String str6, String str7, int i13) {
        int i14;
        RelativeLayout relativeLayout = new RelativeLayout(this.f53111k);
        this.f53114n = relativeLayout;
        relativeLayout.setId(TapjoyUtil.generateViewId());
        this.f53114n.setFocusable(true);
        this.f53114n.setClickable(true);
        TJDeviceUtils tJDeviceUtils = TJDeviceUtils.INSTANCE;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, (int) (tJDeviceUtils.getDensity(this.f53111k) * i10));
        layoutParams.addRule(6);
        this.f53114n.setBackgroundColor(Color.parseColor(str));
        this.f53114n.setVisibility(0);
        float density = tJDeviceUtils.getDensity(getContext());
        RelativeLayout relativeLayout2 = new RelativeLayout(getContext());
        TJImageButton tJImageButton = new TJImageButton(this.f53111k);
        this.f53118r = tJImageButton;
        tJImageButton.setId(TapjoyUtil.generateViewId());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(15);
        layoutParams2.addRule(9);
        int i15 = (int) (i13 * density);
        layoutParams2.setMargins(i15, i15, i15, i15);
        int i16 = (int) (5.0f * density);
        int i17 = (int) (10.0f * density);
        this.f53118r.setPadding(i16, i17, i17, i17);
        this.f53118r.setImageBitmap(TapjoyIcons.getBackImage(density));
        this.f53118r.setBackgroundColor(0);
        this.f53118r.setOnClickListener(new View.OnClickListener() { // from class: q5.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f81905a.a(view);
            }
        });
        this.f53118r.setDisabledColor(Color.parseColor(str7));
        this.f53118r.setEnabledColor(Color.parseColor(str6));
        this.f53118r.setVisibility(z12 ? 0 : 4);
        relativeLayout2.addView(this.f53118r, layoutParams2);
        this.f53119s = new TJImageButton(this.f53111k);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(15);
        layoutParams3.addRule(1, this.f53118r.getId());
        layoutParams3.setMargins(i17, i17, i17, i17);
        this.f53119s.setPadding(i17, i17, i16, i17);
        this.f53119s.setImageBitmap(TapjoyIcons.getForwardImage(density));
        this.f53119s.setBackgroundColor(0);
        this.f53119s.setOnClickListener(new View.OnClickListener() { // from class: q5.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f81907a.b(view);
            }
        });
        this.f53119s.setDisabledColor(Color.parseColor(str7));
        this.f53119s.setEnabledColor(Color.parseColor(str6));
        this.f53119s.setVisibility(z12 ? 0 : 4);
        relativeLayout2.addView(this.f53119s, layoutParams3);
        ImageButton imageButton = new ImageButton(this.f53111k);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(15);
        layoutParams4.addRule(11);
        int i18 = (int) (i12 * density);
        layoutParams4.setMargins(i18, i18, i18, i18);
        imageButton.setPadding((int) (list.get(1).intValue() * density), (int) (list.get(0).intValue() * density), (int) (list.get(3).intValue() * density), (int) (list.get(2).intValue() * density));
        imageButton.setImageBitmap(TapjoyIcons.getCloseImage(density));
        imageButton.setBackgroundColor(0);
        imageButton.setColorFilter(Color.parseColor(str5), PorterDuff.Mode.SRC_IN);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: q5.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f81910a.c(view);
            }
        });
        relativeLayout2.addView(imageButton, layoutParams4);
        TextView textView = new TextView(this.f53111k);
        this.f53117q = textView;
        textView.setId(TapjoyUtil.generateViewId());
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(13);
        this.f53117q.setMaxLines(1);
        this.f53117q.setMaxEms(200);
        this.f53117q.setTextAlignment(4);
        this.f53117q.setTextColor(Color.parseColor(str2));
        this.f53117q.setBackgroundColor(0);
        this.f53117q.setTextSize(2, i11);
        this.f53117q.setEnabled(false);
        if (z10) {
            this.f53117q.setOnClickListener(new View.OnClickListener() { // from class: q5.w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f81913a.d(view);
                }
            });
        }
        str4.getClass();
        if (str4.equals("bold")) {
            this.f53117q.setTypeface(Typeface.create("sans-serif", 1));
        } else if (str4.equals("semibold")) {
            this.f53117q.setTypeface(Typeface.create("sans-serif-medium", 0));
        } else {
            this.f53117q.setTypeface(Typeface.create("sans-serif", 0));
        }
        if (!str3.isEmpty()) {
            this.f53117q.setText(str3);
        }
        relativeLayout2.addView(this.f53117q, layoutParams5);
        ImageButton imageButton2 = new ImageButton(this.f53111k);
        imageButton2.setId(TapjoyUtil.generateViewId());
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(1, this.f53117q.getId());
        layoutParams6.addRule(15);
        imageButton2.setPadding(i16, i16, i16, i16);
        imageButton2.setImageBitmap(TapjoyIcons.getOpenBrowserImage(density));
        imageButton2.setColorFilter(Color.parseColor(str2));
        imageButton2.setBackgroundColor(0);
        if (z10) {
            imageButton2.setOnClickListener(new View.OnClickListener() { // from class: q5.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f81914a.e(view);
                }
            });
        }
        relativeLayout2.addView(imageButton2, layoutParams6);
        if (this.f53113m) {
            i14 = 4;
        } else {
            i14 = 4;
            this.f53117q.setVisibility(4);
            imageButton2.setVisibility(4);
        }
        if (!z11) {
            imageButton2.setVisibility(i14);
        }
        this.f53114n.addView(relativeLayout2, new RelativeLayout.LayoutParams(-1, -2));
        addView(this.f53114n, layoutParams);
    }

    public void animateOpen(ViewGroup viewGroup) {
        JSONObject jSONObject = this.f53109i;
        if (jSONObject != null && jSONObject.has(TJAdUnitConstants.String.ANIMATION_EVENT_ON_OPEN) && this.f53109i.optString(TJAdUnitConstants.String.ANIMATION_EVENT_ON_OPEN).equalsIgnoreCase(TJAdUnitConstants.String.ANIMATION_TYPE_SLIDE_UP)) {
            setY(viewGroup.getHeight());
            animate().translationY(0.0f);
        }
    }

    public void applyLayoutOption(JSONObject jSONObject) {
        setLayoutOption(jSONObject);
        a(getWidth(), getHeight());
    }

    public final void b() {
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: q5.s
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f81902a.a();
            }
        });
    }

    public final void c(View view) {
        this.f53110j.dismissSplitView(null, null);
    }

    public final /* synthetic */ void d(View view) {
        openInExternalBrowser();
    }

    public final /* synthetic */ void e(View view) {
        openInExternalBrowser();
    }

    public String getLastUrl() {
        return this.f53105e;
    }

    public boolean goBack() {
        if (!this.f53101a.canGoBack()) {
            return false;
        }
        this.f53101a.goBack();
        return true;
    }

    public void isFirstOrLastPage() {
        this.f53118r.setEnabled(this.f53101a.canGoBack());
        this.f53119s.setEnabled(this.f53101a.canGoForward());
    }

    public void loadUrl(String str) {
        TJWebView tJWebView = this.f53101a;
        if (tJWebView != null) {
            this.f53104d = str;
            this.f53105e = str;
            tJWebView.loadUrl(str);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (this.B && (i12 = this.C) > 0) {
            size2 = i12;
        }
        if (this.f53101a != null) {
            a(size, size2);
        }
        super.onMeasure(i10, i11);
    }

    public void openInExternalBrowser() {
        Uri uri;
        if (TextUtils.isEmpty(this.f53120t)) {
            uri = Uri.parse(this.f53101a.getUrl());
            if (uri == null) {
                uri = Uri.parse(getLastUrl());
            }
        } else {
            uri = Uri.parse(this.f53120t);
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(uri);
        intent.addFlags(268435456);
        if (this.f53101a.getContext() != null) {
            try {
                this.f53101a.getContext().startActivity(intent);
            } catch (Exception e10) {
                TapjoyLog.d(e10.getMessage());
            }
        }
    }

    public void setErrorDialog(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f53121u = true;
            this.f53122v = jSONObject.optString("description");
            this.f53123w = jSONObject.optString("close");
            this.f53124x = jSONObject.optString("reload");
        }
    }

    public void setExitHosts(JSONArray jSONArray) {
        if (jSONArray == null) {
            this.f53108h = null;
            return;
        }
        this.f53108h = new HashSet();
        for (int i10 = 0; i10 <= jSONArray.length(); i10++) {
            String strOptString = jSONArray.optString(i10);
            if (strOptString != null) {
                this.f53108h.add(strOptString);
            }
        }
    }

    public void setLayoutOption(JSONObject jSONObject) {
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("landscape");
            this.f53103c = jSONObjectOptJSONObject != null ? new h0(jSONObjectOptJSONObject) : null;
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("portrait");
            this.f53102b = jSONObjectOptJSONObject2 != null ? new h0(jSONObjectOptJSONObject2) : null;
        }
    }

    public void setTrigger(@Nullable String str, @Nullable String str2) {
        if (str == null || str.length() == 0) {
            str = null;
        }
        this.f53106f = str;
        this.f53107g = str2 != null ? Uri.parse(str2) : null;
    }

    public void setUserAgent(String str) {
        this.f53101a.getSettings().setUserAgentString(str);
    }

    public void showErrorDialog() {
        new AlertDialog.Builder(this.f53111k, R.style.Theme.Material.Light.Dialog.Alert).setMessage(this.f53122v).setPositiveButton(this.f53123w, new DialogInterface.OnClickListener() { // from class: q5.q
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.cancel();
            }
        }).setNegativeButton(this.f53124x, new DialogInterface.OnClickListener() { // from class: q5.r
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.f81899a.b(dialogInterface, i10);
            }
        }).create().show();
    }

    public final /* synthetic */ void b(View view) {
        this.f53101a.goForward();
    }

    public final /* synthetic */ void b(DialogInterface dialogInterface, int i10) {
        if (TextUtils.isEmpty(getLastUrl())) {
            loadUrl(this.f53104d);
        } else {
            loadUrl(getLastUrl());
        }
        dialogInterface.cancel();
    }

    public final /* synthetic */ void a(View view) {
        if (this.f53101a.canGoBack()) {
            this.f53101a.goBack();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(int r18, int r19) {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TJSplitWebView.a(int, int):void");
    }
}
