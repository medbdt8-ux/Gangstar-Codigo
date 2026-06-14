package com.helpshift.proactive;

import a4.e;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Html;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import androidx.annotation.RequiresApi;
import androidx.core.view.GravityCompat;
import com.helpshift.R$drawable;
import com.helpshift.log.HSLogger;
import com.helpshift.proactive.GifView;
import com.helpshift.util.ApplicationUtil;
import com.helpshift.util.Utils;
import com.helpshift.util.ViewUtil;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q4.b;
import q4.t;
import q4.u;
import q4.z;
import r4.c;
import t4.d;
import t4.f;
import t4.g;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static String f31202p = "InAppViewMngr";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewGroup f31204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewGroup f31205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ViewGroup f31206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ViewGroup f31207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LinearLayout f31208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private z f31209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map f31210h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final c f31212j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e f31213k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private f4.a f31214l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private q4.c f31215m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private OnBackInvokedCallback f31216n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Runnable f31217o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f31203a = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final float f31211i = 0.33333334f;

    /* JADX INFO: renamed from: com.helpshift.proactive.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0373a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31218a;

        static {
            int[] iArr = new int[InAppViewConstants$InAppViewType.values().length];
            f31218a = iArr;
            try {
                iArr[InAppViewConstants$InAppViewType.LAYOUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31218a[InAppViewConstants$InAppViewType.TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31218a[InAppViewConstants$InAppViewType.IMAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31218a[InAppViewConstants$InAppViewType.BUTTON.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public a(c cVar) {
        this.f31212j = cVar;
    }

    private View A(Context context, JSONObject jSONObject, Map map, boolean z10) {
        InAppViewConstants$InAppViewType inAppViewConstants$InAppViewTypeFromString = InAppViewConstants$InAppViewType.fromString(jSONObject.optString("type"));
        boolean zOptBoolean = jSONObject.optBoolean("animate");
        if (inAppViewConstants$InAppViewTypeFromString == null) {
            return null;
        }
        int i10 = C0373a.f31218a[inAppViewConstants$InAppViewTypeFromString.ordinal()];
        if (i10 == 1) {
            return y(context, jSONObject, map, z10);
        }
        if (i10 == 2) {
            return z(context, jSONObject, map);
        }
        if (i10 == 3) {
            return zOptBoolean ? w(context, jSONObject, map) : x(context, jSONObject, map);
        }
        if (i10 != 4) {
            return null;
        }
        return u(context, jSONObject, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void M(ProactiveInAppDismissType proactiveInAppDismissType) {
        try {
            try {
                if (proactiveInAppDismissType != ProactiveInAppDismissType.VIEW_CLICK) {
                    Map<String, Object> commonEventData = ProactiveAnalyticsUtil.getCommonEventData(this.f31209g);
                    ProactiveAnalyticsUtil.addDismissType(proactiveInAppDismissType, commonEventData);
                    z zVar = this.f31209g;
                    if (zVar != null) {
                        ProactiveAnalyticsUtil.addViewTime(zVar.f81829m, commonEventData);
                    }
                    ProactiveAnalyticsUtil.sendInAppEventToAnalytics(this.f31213k, "p_id", System.currentTimeMillis(), commonEventData);
                }
            } catch (Exception e10) {
                HSLogger.e(f31202p, "Error in dismissing in-app notification", e10);
            }
            closeInAppNotification(true);
            HSLogger.d(f31202p, "dismissInAppNotification: dismissType " + proactiveInAppDismissType);
        } catch (Throwable th) {
            closeInAppNotification(true);
            throw th;
        }
    }

    private void C(InAppViewConstants$InAppNotificationType inAppViewConstants$InAppNotificationType, String str, final ProactiveInAppDismissType proactiveInAppDismissType) {
        if (inAppViewConstants$InAppNotificationType == InAppViewConstants$InAppNotificationType.MODAL) {
            this.f31208f.setBackgroundColor(0);
            InAppViewUtil.k(this.f31206d, new Runnable() { // from class: q4.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81773a.M(proactiveInAppDismissType);
                }
            });
        } else if ("bottom".equalsIgnoreCase(str)) {
            InAppViewUtil.l(this.f31208f, new Runnable() { // from class: q4.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81775a.K(proactiveInAppDismissType);
                }
            });
        } else {
            InAppViewUtil.m(this.f31208f, new Runnable() { // from class: q4.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81777a.L(proactiveInAppDismissType);
                }
            });
        }
    }

    private JSONObject D(Context context, JSONObject jSONObject) {
        return !jSONObject.has("landscape") ? jSONObject.optJSONObject("portrait") : ViewUtil.isDeviceInLandscape(context) ? jSONObject.optJSONObject("landscape") : jSONObject.optJSONObject("portrait");
    }

    private LinearLayout E(Context context) {
        this.f31208f = new LinearLayout(context);
        this.f31208f.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (this.f31209g.f81819c == InAppViewConstants$InAppNotificationType.MODAL) {
            this.f31208f.setBackgroundColor(Color.parseColor("#99000012"));
        }
        return this.f31208f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F() {
        if (isInAppDisplayed()) {
            z zVar = this.f31209g;
            C(zVar.f81819c, zVar.f81820d, ProactiveInAppDismissType.NAVIGATE);
        } else {
            Activity activity = this.f31203a;
            if (activity != null) {
                activity.onBackPressed();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean G(View view, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 1 || !isInAppDisplayed()) {
            return false;
        }
        z zVar = this.f31209g;
        C(zVar.f81819c, zVar.f81820d, ProactiveInAppDismissType.NAVIGATE);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void H(JSONObject jSONObject, View view, Context context) {
        try {
            int[] iArr = new int[4];
            InAppViewUtil.u(jSONObject.optJSONArray("margin"), iArr);
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            int iDisplayCutout = WindowInsets.Type.displayCutout() | WindowInsets.Type.systemBars();
            view.setPadding(0, ViewUtil.dpToPx(context, iArr[1]) + rootWindowInsets.getInsets(iDisplayCutout).top, 0, ViewUtil.dpToPx(context, iArr[3]) + rootWindowInsets.getInsets(iDisplayCutout).bottom);
        } catch (Exception e10) {
            HSLogger.e(f31202p, "Error in applying window insets", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(View view) {
        C(InAppViewConstants$InAppNotificationType.MODAL, "center", ProactiveInAppDismissType.CROSS_BUTTON);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(Context context, int i10, int i11) {
        d dVar;
        ViewGroup.LayoutParams layoutParams = this.f31207e.getLayoutParams();
        int i12 = context.getResources().getDisplayMetrics().heightPixels;
        if (layoutParams != null && this.f31207e != null) {
            layoutParams.height = Math.min((int) (i12 * 0.7f), i11);
            this.f31207e.setLayoutParams(layoutParams);
        }
        ViewGroup viewGroup = this.f31205c;
        if (viewGroup == null || (dVar = (d) viewGroup.getTag()) == null) {
            return;
        }
        this.f31205c.getViewTreeObserver().removeOnGlobalLayoutListener(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        if (r0 != 3) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ boolean N(float[] r5, float[] r6, boolean[] r7, android.widget.TextView r8, android.view.View r9, android.view.MotionEvent r10) {
        /*
            int r0 = r10.getAction()
            android.content.Context r1 = r9.getContext()
            android.view.ViewConfiguration r1 = android.view.ViewConfiguration.get(r1)
            int r1 = r1.getScaledTouchSlop()
            r2 = 0
            if (r0 == 0) goto L72
            r3 = 1
            if (r0 == r3) goto L49
            r4 = 2
            if (r0 == r4) goto L1d
            r6 = 3
            if (r0 == r6) goto L49
            goto L7c
        L1d:
            float r5 = r10.getY()
            r7 = r6[r2]
            float r7 = r5 - r7
            r10 = -1
            boolean r10 = r8.canScrollVertically(r10)
            boolean r8 = r8.canScrollVertically(r3)
            r0 = 0
            if (r10 != 0) goto L35
            int r10 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r10 > 0) goto L3b
        L35:
            if (r8 != 0) goto L3d
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 >= 0) goto L3d
        L3b:
            r7 = r3
            goto L3e
        L3d:
            r7 = r2
        L3e:
            android.view.ViewParent r8 = r9.getParent()
            r7 = r7 ^ r3
            r8.requestDisallowInterceptTouchEvent(r7)
            r6[r2] = r5
            goto L7c
        L49:
            android.view.ViewParent r6 = r9.getParent()
            r6.requestDisallowInterceptTouchEvent(r2)
            float r6 = r10.getY()
            r5 = r5[r2]
            float r6 = r6 - r5
            float r5 = java.lang.Math.abs(r6)
            float r6 = (float) r1
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 > 0) goto L71
            boolean r5 = r7[r2]
            if (r5 != 0) goto L71
            boolean r5 = r9.hasOnClickListeners()
            if (r5 != 0) goto L71
            boolean r5 = com.helpshift.util.ViewUtil.performAncestorClick(r9)
            if (r5 == 0) goto L71
            return r3
        L71:
            return r2
        L72:
            float r8 = r10.getY()
            r5[r2] = r8
            r6[r2] = r8
            r7[r2] = r2
        L7c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.helpshift.proactive.a.N(float[], float[], boolean[], android.widget.TextView, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O() {
        z zVar = this.f31209g;
        if (zVar == null) {
            return;
        }
        C(zVar.f81819c, zVar.f81820d, ProactiveInAppDismissType.AUTO_DISMISS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void P(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(u uVar, Map map, int i10, View view) throws JSONException {
        String str = uVar.f81801b.value;
        if (!ProactiveActions.DISMISS.value.equalsIgnoreCase(str)) {
            ProactiveActionHandler.handleProactiveAction(this.f31203a, this.f31214l, uVar.f81800a, map, uVar.f81801b.value, uVar.f81802c);
        }
        Map<String, Object> commonEventData = ProactiveAnalyticsUtil.getCommonEventData(this.f31209g);
        ProactiveAnalyticsUtil.addPriority(i10, commonEventData);
        ProactiveAnalyticsUtil.addActionType(str, commonEventData);
        ProactiveAnalyticsUtil.addViewTime(this.f31209g.f81829m, commonEventData);
        ProactiveAnalyticsUtil.sendInAppEventToAnalytics(this.f31213k, "p_ic", System.currentTimeMillis(), commonEventData);
        M(ProactiveInAppDismissType.VIEW_CLICK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(View view) {
        z zVar = this.f31209g;
        C(zVar.f81819c, zVar.f81820d, ProactiveInAppDismissType.OUTSIDE_CLICK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S() {
        M(ProactiveInAppDismissType.SWIPE_DISMISS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(ViewGroup viewGroup) {
        viewGroup.post(new Runnable() { // from class: q4.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f81779a.S();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean U(float[] fArr, long[] jArr, float[] fArr2, final ViewGroup viewGroup, View view, MotionEvent motionEvent) {
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int longPressTimeout = ViewConfiguration.getLongPressTimeout();
        int action = motionEvent.getAction();
        if (action == 0) {
            fArr[0] = motionEvent.getRawX();
            jArr[0] = motionEvent.getEventTime();
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                float rawX = motionEvent.getRawX() - fArr[0];
                if (Math.abs(rawX) > scaledTouchSlop) {
                    fArr2[0] = rawX;
                    view.setTranslationX(rawX);
                }
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        float rawX2 = motionEvent.getRawX() - fArr[0];
        float width = view.getWidth() * 0.33333334f;
        long eventTime = motionEvent.getEventTime() - jArr[0];
        if (Math.abs(rawX2) < scaledTouchSlop && eventTime < longPressTimeout) {
            view.performClick();
            return true;
        }
        if (Math.abs(rawX2) > width) {
            view.animate().translationX((rawX2 <= 0.0f ? -1.0f : 1.0f) * view.getWidth()).alpha(0.0f).setDuration(300L).withEndAction(new Runnable() { // from class: q4.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81771a.T(viewGroup);
                }
            }).start();
        } else {
            view.animate().translationX(0.0f).alpha(1.0f).setDuration(200L).start();
        }
        return true;
    }

    private void V(final TextView textView, JSONObject jSONObject) {
        try {
            textView.setMaxLines(jSONObject.optInt("maxLines", 5));
            textView.setEllipsize(TextUtils.TruncateAt.END);
            if ("scroll".equalsIgnoreCase(jSONObject.optString("overflow", "ellipsize"))) {
                final float[] fArr = {0.0f};
                final float[] fArr2 = {0.0f};
                final boolean[] zArr = {false};
                textView.setMovementMethod(new ScrollingMovementMethod());
                textView.setOnTouchListener(new g(new View.OnTouchListener() { // from class: q4.k
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        return com.helpshift.proactive.a.N(fArr2, fArr, zArr, textView, view, motionEvent);
                    }
                }));
            }
        } catch (Exception e10) {
            HSLogger.e(f31202p, "Error in making text scrollable", e10);
        }
    }

    private void W(long j10, boolean z10) throws JSONException {
        Map<String, Object> commonEventData = ProactiveAnalyticsUtil.getCommonEventData(this.f31209g);
        ProactiveAnalyticsUtil.addIsForegroundEventType(commonEventData, z10);
        ProactiveAnalyticsUtil.sendInAppEventToAnalytics(this.f31213k, "p_iv", j10, commonEventData);
    }

    private void X(View view) {
        z zVar = this.f31209g;
        boolean z10 = zVar.f81822f;
        int i10 = zVar.f81821e;
        if (!z10 || i10 == 0) {
            HSLogger.d(f31202p, "Auto-dismiss not enabled for in-app");
            return;
        }
        f fVar = new f(new Runnable() { // from class: q4.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f81794a.O();
            }
        });
        this.f31217o = fVar;
        view.postDelayed(fVar, ((long) i10) * 1000);
    }

    private void Y(View view, JSONObject jSONObject, boolean z10) {
        try {
            GradientDrawable gradientDrawable = new GradientDrawable();
            if (jSONObject.has(TJAdUnitConstants.String.BACKGROUND) || z10) {
                gradientDrawable.setColor(Color.parseColor(jSONObject.optString(TJAdUnitConstants.String.BACKGROUND, "#FFFFFF")));
            }
            gradientDrawable.setCornerRadius(ViewUtil.dpToPx(view.getContext(), jSONObject.optInt("radius", 0)));
            gradientDrawable.setStroke(jSONObject.optInt("strokeWidth", 0), Color.parseColor(jSONObject.optString("strokeColor", "#000000")));
            view.setBackground(gradientDrawable);
        } catch (Exception e10) {
            view.setBackgroundColor(Color.parseColor("#FFFFFF"));
            HSLogger.e(f31202p, "Error in setting background property", e10);
        }
    }

    private void Z(View view, JSONObject jSONObject, boolean z10, boolean z11) {
        try {
            if (!jSONObject.has("actionConfig")) {
                if (z11) {
                    view.setOnClickListener(new View.OnClickListener() { // from class: q4.q
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            com.helpshift.proactive.a.P(view2);
                        }
                    });
                    return;
                }
                return;
            }
            final u uVarExtractProactiveActionEntity = ProactiveNotificationParser.extractProactiveActionEntity(jSONObject);
            final int i10 = uVarExtractProactiveActionEntity.f81803d;
            final HashMap map = new HashMap();
            map.put("analyticsId", this.f31209g.f81818b);
            map.put("notificationId", this.f31209g.f81817a);
            map.put("encodedNotificationPayload", this.f31209g.f81839w);
            map.put("deliveryTime", String.valueOf(this.f31209g.f81830n));
            if (i10 != -1) {
                map.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, String.valueOf(i10));
            }
            if (z10) {
                InAppViewUtil.z(view, jSONObject.optInt("radius"));
            }
            view.setClickable(true);
            view.setOnClickListener(new t4.e(new View.OnClickListener() { // from class: q4.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws JSONException {
                    this.f81795a.Q(uVarExtractProactiveActionEntity, map, i10, view2);
                }
            }));
        } catch (Exception e10) {
            HSLogger.e(f31202p, "Error in setting click listener", e10);
        }
    }

    private void a0(LinearLayout linearLayout) {
        if (this.f31209g.f81819c != InAppViewConstants$InAppNotificationType.MODAL) {
            return;
        }
        linearLayout.setOnClickListener(new t4.e(new View.OnClickListener() { // from class: q4.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f81784a.R(view);
            }
        }));
    }

    private void b0(TextView textView, JSONObject jSONObject) {
        try {
            textView.setTextColor(Color.parseColor(jSONObject.optString("textColor", "#FF000000")));
            textView.setTextSize((float) jSONObject.optDouble("fontSize"));
        } catch (Exception e10) {
            HSLogger.e(f31202p, "Error in setting font color and size", e10);
        }
    }

    private void c0(LinearLayout linearLayout, JSONObject jSONObject) {
        try {
            if (!jSONObject.has("orientation")) {
                linearLayout.setOrientation(1);
            } else if ("horizontal".equalsIgnoreCase(jSONObject.optString("orientation"))) {
                linearLayout.setOrientation(0);
            } else {
                linearLayout.setOrientation(1);
            }
        } catch (Exception e10) {
            HSLogger.e(f31202p, "Error in setting orientation", e10);
        }
    }

    private void d0(LinearLayout linearLayout) {
        linearLayout.setGravity(InAppViewUtil.p(this.f31209g.f81820d));
    }

    private void e0(final ViewGroup viewGroup) {
        if (this.f31209g.f81819c == InAppViewConstants$InAppNotificationType.MODAL) {
            return;
        }
        final float[] fArr = new float[1];
        final float[] fArr2 = new float[1];
        final long[] jArr = new long[1];
        viewGroup.setOnTouchListener(new g(new View.OnTouchListener() { // from class: q4.o
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f81789a.U(fArr, jArr, fArr2, viewGroup, view, motionEvent);
            }
        }));
    }

    private boolean f0(boolean z10) {
        Activity activity = this.f31203a;
        if (activity == null || activity.isFinishing() || this.f31203a.isDestroyed()) {
            HSLogger.d(f31202p, "Not showing in-app notification, current-activity is null");
            closeInAppNotification(true);
            return false;
        }
        JSONObject jSONObjectD = D(this.f31203a, this.f31209g.f81823g);
        ViewGroup viewGroup = (ViewGroup) this.f31203a.findViewById(R.id.content);
        this.f31204b = viewGroup;
        this.f31208f = E(viewGroup.getContext());
        ViewGroup viewGroup2 = (ViewGroup) A(this.f31204b.getContext(), jSONObjectD, this.f31210h, true);
        this.f31205c = viewGroup2;
        this.f31207e = h0(viewGroup2, jSONObjectD);
        d0(this.f31208f);
        X(this.f31207e);
        e0(this.f31207e);
        a0(this.f31208f);
        t(this.f31205c);
        ViewGroup viewGroupG0 = g0(this.f31207e, jSONObjectD);
        this.f31206d = viewGroupG0;
        r(viewGroupG0);
        this.f31208f.addView(this.f31206d);
        this.f31204b.addView(this.f31208f);
        this.f31212j.storeInAppNotificationData("");
        s(this.f31208f, jSONObjectD);
        q(this.f31208f);
        HSLogger.d(f31202p, "In-app notification shown, id " + Utils.getMaskedString(this.f31209g.f81817a));
        return true;
    }

    private ViewGroup g0(ViewGroup viewGroup, JSONObject jSONObject) {
        Context context = viewGroup.getContext();
        if (this.f31209g.f81819c != InAppViewConstants$InAppNotificationType.MODAL) {
            return viewGroup;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageViewV = v(context, jSONObject.optJSONObject("crossButton"));
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams((ViewUtil.isDeviceInLandscape(viewGroup.getContext()) || ViewUtil.isTablet(context)) ? -2 : -1, -2));
        frameLayout.addView(viewGroup);
        if (imageViewV != null) {
            frameLayout.addView(imageViewV);
        }
        return frameLayout;
    }

    private ViewGroup h0(ViewGroup viewGroup, JSONObject jSONObject) {
        Context context = viewGroup.getContext();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i10 = displayMetrics.widthPixels;
        int i11 = displayMetrics.heightPixels;
        int iOptInt = jSONObject.optInt("radius", 0);
        viewGroup.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = viewGroup.getMeasuredHeight();
        viewGroup.getMeasuredWidth();
        if (measuredHeight <= ((double) i11) * 0.7d && this.f31209g.f81819c != InAppViewConstants$InAppNotificationType.MODAL) {
            InAppViewUtil.c((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams(), viewGroup, jSONObject);
            return viewGroup;
        }
        ScrollView scrollView = new ScrollView(context);
        scrollView.setClipToPadding(false);
        scrollView.setOverScrollMode(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((ViewUtil.isDeviceInLandscape(this.f31205c.getContext()) || ViewUtil.isTablet(context)) ? -2 : -1, Math.min((int) (i11 * 0.7f), measuredHeight));
        InAppViewUtil.c(layoutParams, scrollView, jSONObject);
        layoutParams.width -= layoutParams.leftMargin + layoutParams.rightMargin;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(ViewUtil.dpToPx(context, iOptInt));
        scrollView.setBackground(gradientDrawable);
        scrollView.setLayoutParams(layoutParams);
        scrollView.addView(viewGroup);
        return scrollView;
    }

    private void q(ViewGroup viewGroup) {
        if (this.f31209g.f81819c != InAppViewConstants$InAppNotificationType.MODAL) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                this.f31216n = new OnBackInvokedCallback() { // from class: q4.s
                    public final void onBackInvoked() {
                        this.f81799a.F();
                    }
                };
                this.f31203a.getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.f31216n);
            } else {
                viewGroup.setFocusableInTouchMode(true);
                viewGroup.setFocusable(true);
                viewGroup.requestFocus();
                viewGroup.setOnKeyListener(new View.OnKeyListener() { // from class: q4.e
                    @Override // android.view.View.OnKeyListener
                    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
                        return this.f81770a.G(view, i10, keyEvent);
                    }
                });
            }
        } catch (Exception e10) {
            HSLogger.e(f31202p, "Error in adding back button handling", e10);
        }
    }

    private void r(ViewGroup viewGroup) {
        z zVar = this.f31209g;
        if (zVar.f81819c == InAppViewConstants$InAppNotificationType.MODAL) {
            InAppViewUtil.f(viewGroup);
        } else if ("bottom".equalsIgnoreCase(zVar.f81820d)) {
            InAppViewUtil.h(viewGroup);
        } else {
            InAppViewUtil.g(viewGroup);
        }
    }

    private void s(final View view, final JSONObject jSONObject) {
        if (Build.VERSION.SDK_INT < 35) {
            return;
        }
        if (ViewUtil.isEdgeToEdgeOptedOut(this.f31203a)) {
            HSLogger.d(f31202p, "applyWindowInsets : Edge-to-edge is opted out, no need to apply insets");
        } else {
            final Context context = view.getContext();
            view.post(new Runnable() { // from class: q4.m
                @Override // java.lang.Runnable
                public final void run() {
                    com.helpshift.proactive.a.H(jSONObject, view, context);
                }
            });
        }
    }

    private void t(ViewGroup viewGroup) {
        viewGroup.setClipToOutline(true);
    }

    private Button u(Context context, JSONObject jSONObject, Map map) {
        try {
            Button button = new Button(context);
            String strOptString = jSONObject.optString("text");
            int iResolveDimension = InAppViewUtil.resolveDimension(context, jSONObject.optString("height"));
            int iResolveDimension2 = InAppViewUtil.resolveDimension(context, jSONObject.optString("width"));
            double dOptDouble = jSONObject.optDouble(TJAdUnitConstants.String.WEIGHT, 0.0d);
            String strOptString2 = jSONObject.optString("visibility");
            String strOptString3 = jSONObject.optString("textAlignment");
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iResolveDimension2, iResolveDimension);
            layoutParams.weight = (float) dOptDouble;
            button.setText(Html.fromHtml(strOptString));
            InAppViewUtil.x(button, jSONObject);
            InAppViewUtil.c(layoutParams, button, jSONObject);
            InAppViewUtil.d(button, jSONObject);
            InAppViewUtil.A(button, strOptString3);
            Y(button, jSONObject, false);
            b0(button, jSONObject);
            InAppViewUtil.B(button, strOptString2);
            InAppViewUtil.applyFontsToText(button, strOptString, this.f31209g, map);
            Z(button, jSONObject, true, false);
            InAppViewUtil.y(button, jSONObject);
            button.setGravity(InAppViewUtil.p(jSONObject.optString("gravity")));
            button.setLayoutParams(layoutParams);
            button.setAllCaps(false);
            return button;
        } catch (Exception e10) {
            HSLogger.e(f31202p, "Error in creating button view", e10);
            return null;
        }
    }

    private ImageView v(Context context, JSONObject jSONObject) {
        ImageView imageView = new ImageView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(ViewUtil.dpToPx(this.f31205c.getContext(), 38), ViewUtil.dpToPx(this.f31205c.getContext(), 38));
        int color = ViewUtil.parseColor("#FF000000", "#FF000000");
        int[] iArr = {8, 24};
        if (jSONObject != null) {
            color = ViewUtil.parseColor(jSONObject.optString("color", "#FF000000"), "#FF000000");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("margin");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() == 2) {
                iArr[0] = jSONArrayOptJSONArray.optInt(0, iArr[0]);
                iArr[1] = jSONArrayOptJSONArray.optInt(1, iArr[1]);
            }
        }
        imageView.setColorFilter(color);
        layoutParams.rightMargin = ViewUtil.dpToPx(context, iArr[1]);
        layoutParams.topMargin = ViewUtil.dpToPx(context, iArr[0]);
        imageView.setImageResource(R$drawable.f30896a);
        imageView.setClickable(true);
        imageView.setOnClickListener(new t4.e(new View.OnClickListener() { // from class: q4.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f81788a.I(view);
            }
        }));
        imageView.setContentDescription("Cross Button");
        InAppViewUtil.b(imageView);
        int iDpToPx = ViewUtil.dpToPx(context, 6);
        imageView.setPadding(iDpToPx, iDpToPx, iDpToPx, iDpToPx);
        layoutParams.gravity = GravityCompat.END;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    private View w(Context context, JSONObject jSONObject, Map map) {
        try {
            GifView gifView = new GifView(context);
            int iResolveDimension = InAppViewUtil.resolveDimension(context, jSONObject.optString("height", ""));
            int iResolveDimension2 = InAppViewUtil.resolveDimension(context, jSONObject.optString("width", ""));
            double dOptDouble = jSONObject.optDouble(TJAdUnitConstants.String.WEIGHT, 0.0d);
            String strOptString = jSONObject.optString("imageUrl", "");
            int iOptInt = jSONObject.optInt("strokeWidth", 0);
            double dOptDouble2 = jSONObject.optDouble("aspectRatio", 1.0d);
            String strOptString2 = jSONObject.optString("strokeColor", "#FF000000");
            String strOptString3 = jSONObject.optString("visibility");
            float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
            GifView.ScaleType scaleTypeQ = InAppViewUtil.q(jSONObject.optString("scaleType"));
            if (Utils.isEmpty(strOptString)) {
                return null;
            }
            gifView.setGif((File) map.get(strOptString));
            gifView.setStroke(iOptInt, strOptString2);
            gifView.setAspectRatio((float) dOptDouble2);
            gifView.setScaleType(scaleTypeQ);
            if (InAppViewUtil.v(gifView.getContext(), jSONObject.optJSONArray("radii"), fArr)) {
                gifView.setCornerRadius(fArr);
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iResolveDimension2, iResolveDimension, (float) dOptDouble);
            InAppViewUtil.d(gifView, jSONObject);
            InAppViewUtil.c(layoutParams, gifView, jSONObject);
            InAppViewUtil.y(gifView, jSONObject);
            InAppViewUtil.B(gifView, strOptString3);
            try {
                Z(gifView, jSONObject, false, false);
                layoutParams.gravity = InAppViewUtil.p(jSONObject.optString("gravity"));
                gifView.setLayoutParams(layoutParams);
                return gifView;
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
        }
        HSLogger.e(f31202p, "Error in creating GIF view", e);
        return null;
    }

    private b x(Context context, JSONObject jSONObject, Map map) {
        b bVar;
        int iResolveDimension;
        int iResolveDimension2;
        double dOptDouble;
        ImageView.ScaleType scaleTypeR;
        double dOptDouble2;
        int iDpToPx;
        int color;
        float[] fArr;
        String strOptString;
        String strOptString2;
        try {
            bVar = new b(context);
            iResolveDimension = InAppViewUtil.resolveDimension(context, jSONObject.optString("height", ""));
            iResolveDimension2 = InAppViewUtil.resolveDimension(context, jSONObject.optString("width", ""));
            dOptDouble = jSONObject.optDouble(TJAdUnitConstants.String.WEIGHT, 0.0d);
            scaleTypeR = InAppViewUtil.r(jSONObject.optString("scaleType"));
            dOptDouble2 = jSONObject.optDouble("aspectRatio", 1.0d);
            iDpToPx = ViewUtil.dpToPx(bVar.getContext(), jSONObject.optInt("strokeWidth", 0));
            color = Color.parseColor(jSONObject.optString("strokeColor", "#FF000000"));
            fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
            strOptString = jSONObject.optString("visibility");
            strOptString2 = jSONObject.optString("imageUrl");
        } catch (Exception e10) {
            e = e10;
        }
        try {
            Bitmap bitmapO = InAppViewUtil.o(bVar.getContext(), this.f31212j, strOptString2, map);
            if (Utils.isEmpty(strOptString2)) {
                return null;
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iResolveDimension2, iResolveDimension);
            layoutParams.weight = (float) dOptDouble;
            layoutParams.gravity = InAppViewUtil.p(jSONObject.optString("gravity"));
            InAppViewUtil.c(layoutParams, bVar, jSONObject);
            InAppViewUtil.d(bVar, jSONObject);
            bVar.setScaleType(scaleTypeR);
            bVar.setImageBitmap(bitmapO);
            bVar.setAspectRatio((float) dOptDouble2);
            bVar.setLayoutParams(layoutParams);
            bVar.setClipToOutline(true);
            bVar.setStroke(color, iDpToPx);
            bVar.setBitmap(bitmapO);
            InAppViewUtil.B(bVar, strOptString);
            InAppViewUtil.w(bVar, jSONObject);
            InAppViewUtil.y(bVar, jSONObject);
            if (InAppViewUtil.v(bVar.getContext(), jSONObject.optJSONArray("radii"), fArr)) {
                bVar.setCornerRadius(fArr);
            }
            Z(bVar, jSONObject, false, false);
            return bVar;
        } catch (Exception e11) {
            e = e11;
            HSLogger.e(f31202p, "Error in creating image view", e);
            return null;
        }
    }

    private LinearLayout y(final Context context, JSONObject jSONObject, Map map, boolean z10) throws Exception {
        LinearLayout linearLayout = new LinearLayout(context);
        try {
            int iResolveDimension = InAppViewUtil.resolveDimension(context, jSONObject.optString("height", ""), jSONObject.optString("tabHeight", ""));
            int iResolveDimension2 = InAppViewUtil.resolveDimension(context, jSONObject.optString("width", ""), jSONObject.optString("tabWidth", ""));
            double dOptDouble = jSONObject.optDouble(TJAdUnitConstants.String.WEIGHT, 0.0d);
            String strOptString = jSONObject.optString("visibility");
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iResolveDimension2, iResolveDimension, (float) dOptDouble);
            if (!z10) {
                InAppViewUtil.c(layoutParams, linearLayout, jSONObject);
            }
            InAppViewUtil.d(linearLayout, jSONObject);
            InAppViewUtil.y(linearLayout, jSONObject);
            Y(linearLayout, jSONObject, z10);
            c0(linearLayout, jSONObject);
            Z(linearLayout, jSONObject, !z10, z10);
            InAppViewUtil.B(linearLayout, strOptString);
            InAppViewUtil.setImageForLayout(this.f31212j, linearLayout, jSONObject, map, iResolveDimension2, iResolveDimension, new t() { // from class: q4.d
                @Override // q4.t
                public final void onSuccess(int i10, int i11) {
                    this.f81768a.J(context, i10, i11);
                }
            });
            linearLayout.setGravity(InAppViewUtil.p(jSONObject.optString("gravity")));
            if (jSONObject.has("children")) {
                JSONArray jSONArray = jSONObject.getJSONArray("children");
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    View viewA = A(context, jSONArray.getJSONObject(i10), map, false);
                    if (viewA != null) {
                        linearLayout.addView(viewA);
                    }
                }
            }
            linearLayout.setLayoutParams(layoutParams);
        } catch (Exception e10) {
            HSLogger.e(f31202p, "Error in creating layout", e10);
            if (z10) {
                throw e10;
            }
        }
        return linearLayout;
    }

    private TextView z(Context context, JSONObject jSONObject, Map map) {
        try {
            TextView textView = new TextView(context);
            String strOptString = jSONObject.optString("text");
            int iResolveDimension = InAppViewUtil.resolveDimension(context, jSONObject.optString("height"));
            int iResolveDimension2 = InAppViewUtil.resolveDimension(context, jSONObject.optString("width"));
            double dOptDouble = jSONObject.optDouble(TJAdUnitConstants.String.WEIGHT, 0.0d);
            String strOptString2 = jSONObject.optString("visibility");
            String strOptString3 = jSONObject.optString("textAlignment");
            textView.setText(Html.fromHtml(strOptString));
            textView.setGravity(InAppViewUtil.p(jSONObject.optString("gravity")));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iResolveDimension2, iResolveDimension);
            layoutParams.weight = (float) dOptDouble;
            InAppViewUtil.x(textView, jSONObject);
            InAppViewUtil.applyFontsToText(textView, strOptString, this.f31209g, map);
            InAppViewUtil.c(layoutParams, textView, jSONObject);
            InAppViewUtil.d(textView, jSONObject);
            InAppViewUtil.A(textView, strOptString3);
            Y(textView, jSONObject, false);
            V(textView, jSONObject);
            InAppViewUtil.y(textView, jSONObject);
            InAppViewUtil.B(textView, strOptString2);
            b0(textView, jSONObject);
            Z(textView, jSONObject, false, false);
            textView.setLayoutParams(layoutParams);
            return textView;
        } catch (Exception e10) {
            HSLogger.e(f31202p, "Error in creating text view", e10);
            return null;
        }
    }

    @RequiresApi(api = 16)
    public void closeInAppNotification(boolean z10) {
        try {
            HSLogger.d(f31202p, "Closing in-app notification");
            Activity activity = this.f31203a;
            if (activity != null && Build.VERSION.SDK_INT >= 33 && this.f31216n != null) {
                activity.getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.f31216n);
            }
            ViewGroup viewGroup = this.f31205c;
            if (viewGroup != null) {
                d dVar = (d) viewGroup.getTag();
                if (dVar != null) {
                    this.f31205c.getViewTreeObserver().removeOnGlobalLayoutListener(dVar);
                }
                Runnable runnable = this.f31217o;
                if (runnable != null) {
                    this.f31205c.removeCallbacks(runnable);
                    this.f31217o = null;
                }
            }
            ViewGroup viewGroup2 = this.f31204b;
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.f31208f);
            }
            if (z10) {
                this.f31209g = null;
            }
            this.f31205c = null;
            this.f31208f = null;
            this.f31206d = null;
            this.f31207e = null;
            this.f31204b = null;
        } catch (Exception e10) {
            HSLogger.e(f31202p, "Error in closing in-app notification", e10);
        }
    }

    public boolean isInAppDisplayed() {
        return this.f31209g != null;
    }

    @RequiresApi(api = 21)
    public void onAppResumed(Activity activity, boolean z10) {
        try {
            Activity activity2 = this.f31203a;
            boolean z11 = (activity2 == null || activity2 == activity) ? false : true;
            this.f31203a = activity;
            if (isInAppDisplayed()) {
                if (z10) {
                    closeInAppNotification(false);
                    f0(true);
                } else if (z11) {
                    M(ProactiveInAppDismissType.NAVIGATE);
                }
                if (this.f31209g != null) {
                    HSLogger.d(f31202p, "In-app is currently displayed, id " + Utils.getMaskedString(this.f31209g.f81817a));
                }
            }
        } catch (Exception e10) {
            HSLogger.e(f31202p, "Error on activity resumed", e10);
        }
    }

    @RequiresApi(api = 16)
    public void onAppStopped() {
        if (isInAppDisplayed()) {
            M(ProactiveInAppDismissType.NAVIGATE);
        }
        this.f31203a = null;
    }

    @RequiresApi(api = 21)
    public void showInAppNotification(e eVar, f4.a aVar, z zVar, Map<String, File> map, boolean z10, q4.c cVar) {
        z zVar2;
        String str;
        try {
            try {
                zVar2 = this.f31209g;
            } catch (Exception e10) {
                HSLogger.e(f31202p, "Error in showing in-app notification", e10);
                ProactiveAnalyticsUtil.sendInAppEventToAnalytics(eVar, "p_irf", System.currentTimeMillis(), ProactiveAnalyticsUtil.getCommonEventData(zVar));
                this.f31212j.storeInAppNotificationData("");
                this.f31212j.storeLastProactiveNotificationData("");
                closeInAppNotification(true);
                if (cVar != null) {
                }
            }
            if (zVar2 != null && (str = zVar2.f81818b) != null && str.equals(zVar.f81818b)) {
                HSLogger.d(f31202p, "Same in-app notification is already displayed");
                return;
            }
            if (this.f31209g != null && this.f31204b != null && this.f31208f != null) {
                HSLogger.d(f31202p, "Removing existing in-app notification before showing new");
                closeInAppNotification(true);
            }
            this.f31209g = zVar;
            this.f31210h = map;
            this.f31213k = eVar;
            this.f31215m = cVar;
            this.f31214l = aVar;
            if (f0(false)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                W(jCurrentTimeMillis, z10);
                zVar.setViewTime(jCurrentTimeMillis);
            }
            if (cVar != null) {
                cVar.inAppViewed();
            }
            ApplicationUtil.cancelNotification(this.f31203a.getApplicationContext(), zVar.f81817a);
        } finally {
            if (cVar != null) {
                cVar.inAppViewed();
            }
            ApplicationUtil.cancelNotification(this.f31203a.getApplicationContext(), zVar.f81817a);
        }
    }
}
