package com.helpshift.proactive;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.core.view.GravityCompat;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.helpshift.log.HSLogger;
import com.helpshift.proactive.GifView;
import com.helpshift.util.JsonUtils;
import com.helpshift.util.Utils;
import com.helpshift.util.ViewUtil;
import com.tapjoy.TJAdUnitConstants;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q4.t;
import q4.z;
import r4.c;
import t4.d;

/* JADX INFO: loaded from: classes7.dex */
public class InAppViewUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f31171a = "InAppViewUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f31172b = new HashSet(Arrays.asList("imageUrl", "regularUrl", "boldUrl", "italicsUrl", "boldItalicsUrl"));

    class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LinearLayout f31173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f31174b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ JSONObject f31175c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f31176e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Bitmap f31177f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f31178g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f31179h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f31180i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ t f31181j;

        a(LinearLayout linearLayout, int i10, JSONObject jSONObject, float f10, Bitmap bitmap, int i11, String str, int i12, t tVar) {
            this.f31173a = linearLayout;
            this.f31174b = i10;
            this.f31175c = jSONObject;
            this.f31176e = f10;
            this.f31177f = bitmap;
            this.f31178g = i11;
            this.f31179h = str;
            this.f31180i = i12;
            this.f31181j = tVar;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f31173a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            int width = this.f31173a.getWidth();
            int height = this.f31174b;
            if (this.f31175c.has("aspectRatio")) {
                height = (int) (width / this.f31176e);
            } else if (!ViewUtil.hasIntrinsicSize(height)) {
                height = this.f31173a.getHeight();
            }
            int i10 = height;
            ViewGroup.LayoutParams layoutParams = this.f31173a.getLayoutParams();
            layoutParams.height = i10;
            this.f31173a.setBackground(InAppViewUtil.j(this.f31173a.getContext(), this.f31177f, width, i10, this.f31178g, this.f31179h, this.f31180i));
            this.f31173a.setLayoutParams(layoutParams);
            this.f31181j.onSuccess(width, i10);
        }
    }

    protected static void A(View view, String str) {
        if ("right".equalsIgnoreCase(str)) {
            view.setTextAlignment(6);
        } else if ("left".equalsIgnoreCase(str)) {
            view.setTextAlignment(5);
        } else {
            view.setTextAlignment(4);
        }
    }

    protected static void B(View view, String str) {
        if ("gone".equalsIgnoreCase(str)) {
            view.setVisibility(8);
        } else if ("invisible".equalsIgnoreCase(str)) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
    }

    @RequiresApi(api = 4)
    public static void applyFontsToText(TextView textView, String str, z zVar, Map<String, File> map) {
        boolean z10;
        Typeface typeface;
        StyleSpan[] styleSpanArr;
        boolean z11;
        try {
            Typeface typefaceS = s(map, zVar.f81824h);
            Typeface typefaceS2 = s(map, zVar.f81826j);
            Typeface typefaceS3 = s(map, zVar.f81825i);
            Typeface typefaceS4 = s(map, zVar.f81827k);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(str, 63));
            int i10 = 0;
            StyleSpan[] styleSpanArr2 = (StyleSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), StyleSpan.class);
            int length = spannableStringBuilder.length();
            int i11 = 0;
            while (i11 < length) {
                int length2 = styleSpanArr2.length;
                int i12 = i10;
                int i13 = i12;
                int i14 = i13;
                while (true) {
                    z10 = true;
                    if (i12 >= length2) {
                        break;
                    }
                    StyleSpan styleSpan = styleSpanArr2[i12];
                    int spanStart = spannableStringBuilder.getSpanStart(styleSpan);
                    int spanEnd = spannableStringBuilder.getSpanEnd(styleSpan);
                    int style = styleSpan.getStyle();
                    if (i11 >= spanStart && i11 < spanEnd) {
                        if (style == 1) {
                            i13 = 1;
                        }
                        if (style == 2) {
                            i14 = 1;
                        }
                    }
                    i12++;
                }
                int i15 = i11 + 1;
                while (true) {
                    if (i15 >= length) {
                        typeface = typefaceS4;
                        styleSpanArr = styleSpanArr2;
                        break;
                    }
                    int length3 = styleSpanArr2.length;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    while (i16 < length3) {
                        StyleSpan styleSpan2 = styleSpanArr2[i16];
                        Typeface typeface2 = typefaceS4;
                        int spanStart2 = spannableStringBuilder.getSpanStart(styleSpan2);
                        StyleSpan[] styleSpanArr3 = styleSpanArr2;
                        int spanEnd2 = spannableStringBuilder.getSpanEnd(styleSpan2);
                        int style2 = styleSpan2.getStyle();
                        if (i15 < spanStart2 || i15 >= spanEnd2) {
                            z11 = true;
                        } else {
                            z11 = true;
                            if (style2 == 1) {
                                i17 = 1;
                            }
                            if (style2 == 2) {
                                i18 = 1;
                            }
                        }
                        i16++;
                        z10 = z11;
                        typefaceS4 = typeface2;
                        styleSpanArr2 = styleSpanArr3;
                    }
                    typeface = typefaceS4;
                    styleSpanArr = styleSpanArr2;
                    boolean z12 = z10;
                    if (i17 != i13 || i18 != i14) {
                        break;
                    }
                    i15++;
                    z10 = z12;
                    typefaceS4 = typeface;
                    styleSpanArr2 = styleSpanArr;
                }
                Typeface typeface3 = (i13 == 0 || i14 == 0) ? i13 != 0 ? typefaceS2 : i14 != 0 ? typefaceS3 : typefaceS : typeface;
                if (typeface3 != null) {
                    spannableStringBuilder.setSpan(new CustomTypefaceSpan(typeface3), i11, i15, 33);
                }
                i11 = i15;
                typefaceS4 = typeface;
                styleSpanArr2 = styleSpanArr;
                i10 = 0;
            }
            textView.setText(spannableStringBuilder);
        } catch (Exception e10) {
            HSLogger.e(f31171a, "Error in setting fonts to text", e10);
        }
    }

    protected static void b(View view) {
        Context context = view.getContext();
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorControlHighlight, typedValue, true);
        int i10 = typedValue.data;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(-1);
        view.setBackground(new RippleDrawable(ColorStateList.valueOf(i10), null, shapeDrawable));
    }

    protected static void c(ViewGroup.MarginLayoutParams marginLayoutParams, View view, JSONObject jSONObject) {
        try {
            int[] iArr = {-1, -1, -1, -1};
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("margin");
            if (jSONArrayOptJSONArray == null || !u(jSONArrayOptJSONArray, iArr)) {
                return;
            }
            marginLayoutParams.setMarginStart(ViewUtil.dpToPx(view.getContext(), iArr[0]));
            marginLayoutParams.setMarginEnd(ViewUtil.dpToPx(view.getContext(), iArr[2]));
            marginLayoutParams.topMargin = ViewUtil.dpToPx(view.getContext(), iArr[1]);
            marginLayoutParams.bottomMargin = ViewUtil.dpToPx(view.getContext(), iArr[3]);
        } catch (Exception e10) {
            HSLogger.e(f31171a, "Error in adding margin", e10);
        }
    }

    protected static void d(View view, JSONObject jSONObject) {
        try {
            int[] iArr = {-1, -1, -1, -1};
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("padding");
            if (jSONArrayOptJSONArray == null || !u(jSONArrayOptJSONArray, iArr)) {
                return;
            }
            view.setPaddingRelative(ViewUtil.dpToPx(view.getContext(), iArr[0]), ViewUtil.dpToPx(view.getContext(), iArr[1]), ViewUtil.dpToPx(view.getContext(), iArr[2]), ViewUtil.dpToPx(view.getContext(), iArr[3]));
        } catch (Exception e10) {
            HSLogger.e(f31171a, "Error in adding padding", e10);
        }
    }

    protected static void e(Canvas canvas, Paint paint, float f10, float f11, int i10) {
        if (paint == null) {
            return;
        }
        RectF rectF = new RectF(paint.getStrokeWidth() / 2.0f, paint.getStrokeWidth() / 2.0f, f10 - (paint.getStrokeWidth() / 2.0f), f11 - (paint.getStrokeWidth() / 2.0f));
        Path path = new Path();
        float f12 = i10;
        path.addRoundRect(rectF, new float[]{f12, f12, f12, f12, f12, f12, f12, f12}, Path.Direction.CW);
        canvas.drawPath(path, paint);
    }

    protected static void f(ViewGroup viewGroup) {
        viewGroup.setScaleX(0.8f);
        viewGroup.setScaleY(0.8f);
        viewGroup.setAlpha(0.0f);
        viewGroup.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(600L).setInterpolator(new OvershootInterpolator()).start();
    }

    protected static void g(ViewGroup viewGroup) {
        viewGroup.setAlpha(0.0f);
        viewGroup.setTranslationY(-800.0f);
        viewGroup.animate().alpha(1.0f).translationY(0.0f).setDuration(500L).setInterpolator(new DecelerateInterpolator()).start();
    }

    protected static void h(ViewGroup viewGroup) {
        viewGroup.setAlpha(0.0f);
        viewGroup.setTranslationY(800.0f);
        viewGroup.animate().alpha(1.0f).translationY(0.0f).setDuration(500L).setInterpolator(new DecelerateInterpolator()).start();
    }

    protected static void i(Canvas canvas, float[] fArr, float f10, float f11) {
        Path path = new Path();
        path.addRoundRect(new RectF(0.0f, 0.0f, f10, f11), fArr, Path.Direction.CW);
        canvas.clipPath(path);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static BitmapDrawable j(Context context, Bitmap bitmap, int i10, int i11, int i12, String str, int i13) {
        float f10 = i12;
        return new BitmapDrawable(context.getResources(), ViewUtil.clipBitmapWithCornersRadiiAndStroke(Bitmap.createScaledBitmap(bitmap, i10, i11, true), f10, f10, f10, f10, Color.parseColor(str), i13));
    }

    protected static void k(View view, Runnable runnable) {
        view.animate().scaleX(0.0f).scaleY(0.0f).alpha(0.0f).setDuration(500L).withEndAction(runnable).start();
    }

    protected static void l(View view, Runnable runnable) {
        view.animate().translationY(800.0f).alpha(0.0f).setDuration(500L).withEndAction(runnable).start();
    }

    protected static void m(View view, Runnable runnable) {
        view.animate().translationY(-view.getHeight()).alpha(0.0f).setDuration(500L).withEndAction(runnable).start();
    }

    private static void n(Object obj, Set set) {
        try {
            if (!(obj instanceof JSONObject)) {
                if (obj instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) obj;
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        n(jSONArray.opt(i10), set);
                    }
                    return;
                }
                return;
            }
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                if (f31172b.contains(next) && (objOpt instanceof String) && !TextUtils.isEmpty((String) objOpt)) {
                    set.add((String) objOpt);
                }
                if ((objOpt instanceof JSONObject) || (objOpt instanceof JSONArray)) {
                    n(objOpt, set);
                }
            }
        } catch (Exception e10) {
            HSLogger.e(f31171a, "Error is extracting URLs", e10);
        }
    }

    protected static Bitmap o(Context context, c cVar, String str, Map map) {
        if (Utils.isNotEmpty(str) && map.containsKey(str) && map.get(str) != null && ((File) map.get(str)).exists()) {
            return BitmapFactory.decodeFile(((File) map.get(str)).getAbsolutePath());
        }
        int iIntValue = ((Integer) Utils.getOrDefault(JsonUtils.jsonStringToMap(cVar.getProactivePushNotificationDefaults()), "largeNotificationIconId", 0)).intValue();
        if (iIntValue == 0) {
            return null;
        }
        return BitmapFactory.decodeResource(context.getResources(), iIntValue);
    }

    protected static int p(String str) {
        if (TextUtils.isEmpty(str)) {
            return 17;
        }
        if ("left".equalsIgnoreCase(str)) {
            return GravityCompat.START;
        }
        if ("right".equalsIgnoreCase(str)) {
            return GravityCompat.END;
        }
        if (ViewHierarchyConstants.DIMENSION_TOP_KEY.equalsIgnoreCase(str)) {
            return 49;
        }
        return "bottom".equalsIgnoreCase(str) ? 81 : 17;
    }

    public static void parseProactiveDataAndGetURLs(JSONObject jSONObject, Set<String> set) {
        n(jSONObject, set);
    }

    protected static GifView.ScaleType q(String str) {
        return TextUtils.isEmpty(str) ? GifView.ScaleType.FIT_CENTER : "fill".equalsIgnoreCase(str) ? GifView.ScaleType.FIT_XY : "crop".equalsIgnoreCase(str) ? GifView.ScaleType.CENTER_CROP : GifView.ScaleType.FIT_CENTER;
    }

    protected static ImageView.ScaleType r(String str) {
        return TextUtils.isEmpty(str) ? ImageView.ScaleType.FIT_CENTER : "fill".equalsIgnoreCase(str) ? ImageView.ScaleType.FIT_XY : "crop".equalsIgnoreCase(str) ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_CENTER;
    }

    @RequiresApi(api = 4)
    public static int resolveDimension(Context context, String str, String str2) {
        return (ViewUtil.isTablet(context) && Utils.isNotEmpty(str2)) ? ViewUtil.dpToPx(context, Integer.parseInt(str2)) : resolveDimension(context, String.valueOf(str));
    }

    private static Typeface s(Map map, String str) {
        File file;
        if (!TextUtils.isEmpty(str) && (file = (File) map.get(str)) != null && file.exists()) {
            try {
                return Typeface.createFromFile(file);
            } catch (Exception e10) {
                HSLogger.e(f31171a, "Error in getting typeface", e10);
            }
        }
        return null;
    }

    @RequiresApi(api = 16)
    public static void setImageForLayout(c cVar, LinearLayout linearLayout, JSONObject jSONObject, Map<String, File> map, int i10, int i11, t tVar) {
        try {
            if (jSONObject.has("imageUrl")) {
                String strOptString = jSONObject.optString(TJAdUnitConstants.String.BACKGROUND);
                Bitmap bitmapO = o(linearLayout.getContext(), cVar, jSONObject.optString("imageUrl"), map);
                if (bitmapO == null) {
                    linearLayout.setBackgroundColor(ViewUtil.parseColor(strOptString, "#FFFFFF"));
                    return;
                }
                int iDpToPx = ViewUtil.dpToPx(linearLayout.getContext(), jSONObject.optInt("radius", 0));
                int iDpToPx2 = ViewUtil.dpToPx(linearLayout.getContext(), jSONObject.optInt("strokeWidth", 0));
                String strOptString2 = jSONObject.optString("strokeColor", "#FF000000");
                if (t(i10, i11, jSONObject)) {
                    linearLayout.setBackground(j(linearLayout.getContext(), bitmapO, i10, jSONObject.has("aspectRatio") ? (int) (((double) i10) / jSONObject.optDouble("aspectRatio", 1.0d)) : i11, iDpToPx, strOptString2, iDpToPx2));
                    return;
                }
                ViewTreeObserver.OnGlobalLayoutListener dVar = new d(new a(linearLayout, i11, jSONObject, (float) jSONObject.optDouble("aspectRatio"), bitmapO, iDpToPx, strOptString2, iDpToPx2, tVar));
                linearLayout.setTag(dVar);
                linearLayout.getViewTreeObserver().addOnGlobalLayoutListener(dVar);
            }
        } catch (Exception e10) {
            HSLogger.e(f31171a, "Error in setting image", e10);
        }
    }

    private static boolean t(int i10, int i11, JSONObject jSONObject) {
        return ViewUtil.hasIntrinsicSize(i10) && (jSONObject.has("aspectRatio") || ViewUtil.hasIntrinsicSize(i11));
    }

    protected static boolean u(JSONArray jSONArray, int[] iArr) throws JSONException {
        if (jSONArray == null) {
            return false;
        }
        int length = jSONArray.length();
        if (length == 1) {
            int i10 = jSONArray.getInt(0);
            for (int i11 = 0; i11 < 4; i11++) {
                iArr[i11] = i10;
            }
            return true;
        }
        if (length != 4) {
            return false;
        }
        for (int i12 = 0; i12 < 4; i12++) {
            int i13 = jSONArray.getInt(i12);
            if (i13 == -1) {
                iArr[i12] = 0;
            } else {
                iArr[i12] = i13;
            }
        }
        return true;
    }

    protected static boolean v(Context context, JSONArray jSONArray, float[] fArr) throws JSONException {
        if (jSONArray == null) {
            return false;
        }
        int length = jSONArray.length();
        if (length == 1) {
            Arrays.fill(fArr, ViewUtil.dpToPx(context, jSONArray.getInt(0)));
            return true;
        }
        if (length != 8) {
            return false;
        }
        for (int i10 = 0; i10 < 8; i10++) {
            if (jSONArray.getInt(i10) < 0) {
                fArr[i10] = 0.0f;
            } else {
                fArr[i10] = ViewUtil.dpToPx(context, r1);
            }
        }
        return true;
    }

    protected static void w(ImageView imageView, JSONObject jSONObject) {
        try {
            if (Utils.isNotEmpty(jSONObject.optString("maxWidth"))) {
                imageView.setMaxWidth(resolveDimension(imageView.getContext(), jSONObject.optString("maxWidth", "")));
            }
            String strOptString = jSONObject.optString("maxHeight");
            if (Utils.isNotEmpty(strOptString)) {
                imageView.setMaxHeight(resolveDimension(imageView.getContext(), strOptString));
            }
        } catch (Exception e10) {
            HSLogger.e(f31171a, "Error in setting max width and height", e10);
        }
    }

    protected static void x(TextView textView, JSONObject jSONObject) {
        try {
            if (Utils.isNotEmpty(jSONObject.optString("maxWidth"))) {
                textView.setMaxWidth(resolveDimension(textView.getContext(), jSONObject.optString("maxWidth", "")));
            }
            if (Utils.isNotEmpty(jSONObject.optString("maxHeight"))) {
                textView.setMaxHeight(resolveDimension(textView.getContext(), jSONObject.optString("maxHeight", "")));
            }
        } catch (Exception e10) {
            HSLogger.e(f31171a, "Error in setting max width and height", e10);
        }
    }

    protected static void y(View view, JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("minWidth");
            if (Utils.isNotEmpty(strOptString)) {
                view.setMinimumWidth(resolveDimension(view.getContext(), strOptString));
            }
            String strOptString2 = jSONObject.optString("minHeight");
            if (Utils.isNotEmpty(strOptString2)) {
                view.setMinimumHeight(resolveDimension(view.getContext(), strOptString2));
            }
        } catch (Exception e10) {
            HSLogger.e(f31171a, "Error in setting max width and height", e10);
        }
    }

    protected static void z(View view, int i10) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(1073741824);
        Drawable background = view.getBackground();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(ViewUtil.dpToPx(view.getContext(), i10));
        gradientDrawable.setColor(-1);
        view.setBackground(new RippleDrawable(colorStateListValueOf, background, gradientDrawable));
    }

    public static int resolveDimension(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str) || "wrap_content".equalsIgnoreCase(str)) {
                return -2;
            }
            if ("match_parent".equalsIgnoreCase(str)) {
                return -1;
            }
            return ViewUtil.dpToPx(context, Integer.parseInt(str));
        } catch (Exception e10) {
            HSLogger.e(f31171a, "Error in getting dimension", e10);
            return -2;
        }
    }
}
