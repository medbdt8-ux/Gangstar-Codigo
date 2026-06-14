package com.mbridge.msdk.config.component.common.util;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.mbridge.msdk.config.component.common.express.d;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes7.dex */
public class c {
    public static boolean a(int i10) {
        return i10 == 301 || i10 == 302 || i10 == 303 || i10 == 307 || i10 == 308;
    }

    public static Map<String, Object> b(Map<String, Object> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry.getValue() instanceof Map) {
                linkedHashMap.put(entry.getKey(), b((Map) entry.getValue()));
            } else if (entry.getValue() instanceof List) {
                List list = (List) entry.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof String) {
                        arrayList.add(obj);
                    }
                    if (obj instanceof Map) {
                        arrayList.add(b((Map) obj));
                    }
                    linkedHashMap.put(entry.getKey(), arrayList);
                }
            } else {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public static String a(String str, Map<String, String> map) {
        if (!TextUtils.isEmpty(str) && map != null && !map.isEmpty()) {
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry != null) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        String str2 = "{" + key + "}";
                        if (str.contains(str2)) {
                            str = str.replace(str2, value);
                        }
                    }
                }
            } catch (Exception e10) {
                q0.b("ComponentUtil", "Macro replacement error: " + e10.getMessage());
            }
        }
        return str;
    }

    public static List<View> a(ViewGroup viewGroup, String str) {
        ArrayList arrayList = new ArrayList();
        if (viewGroup == null) {
            return arrayList;
        }
        a(viewGroup, arrayList, str);
        return arrayList;
    }

    private static void a(ViewGroup viewGroup, List<View> list, String str) {
        if (viewGroup == null) {
            return;
        }
        boolean z10 = false;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (str.equals(childAt.getTag())) {
                z10 = true;
            } else {
                if (z10 && childAt.getVisibility() == 0) {
                    list.add(childAt);
                }
                if (childAt instanceof ViewGroup) {
                    a((ViewGroup) childAt, list, str);
                }
            }
        }
    }

    public static int a(Context context) {
        View viewFindViewById;
        View decorView;
        WindowInsets rootWindowInsets;
        try {
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(identifier);
                q0.a("ComponentUtil", "通过资源ID获取状态栏高度: " + dimensionPixelSize + "px");
                return dimensionPixelSize;
            }
        } catch (Exception e10) {
            q0.a("ComponentUtil", "通过资源ID获取状态栏高度失败: " + e10.getMessage());
        }
        try {
            if ((context instanceof Activity) && (decorView = ((Activity) context).getWindow().getDecorView()) != null && (rootWindowInsets = decorView.getRootWindowInsets()) != null) {
                int systemWindowInsetTop = rootWindowInsets.getSystemWindowInsetTop();
                q0.a("ComponentUtil", "通过WindowInsets获取状态栏高度: " + systemWindowInsetTop + "px");
                return systemWindowInsetTop;
            }
        } catch (Exception e11) {
            q0.a("ComponentUtil", "通过WindowInsets获取状态栏高度失败: " + e11.getMessage());
        }
        try {
            if ((context instanceof Activity) && (viewFindViewById = ((Activity) context).findViewById(R.id.content)) != null) {
                int[] iArr = new int[2];
                viewFindViewById.getLocationInWindow(iArr);
                int i10 = iArr[1];
                q0.a("ComponentUtil", "通过content view获取状态栏高度: " + i10 + "px");
                return i10;
            }
        } catch (Exception e12) {
            q0.a("ComponentUtil", "通过content view获取状态栏高度失败: " + e12.getMessage());
        }
        int i11 = (int) (context.getResources().getDisplayMetrics().density * 24.0f);
        q0.d("ComponentUtil", "所有方法都失败，使用默认状态栏高度: " + i11 + "px");
        return i11;
    }

    public static void a(Map<String, Object> map, Map<String, Object> map2) {
        if (map2 == null) {
            return;
        }
        try {
            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (map.containsKey(key)) {
                    Object obj = map.get(key);
                    if ((obj instanceof Map) && (value instanceof Map)) {
                        a((Map<String, Object>) obj, (Map<String, Object>) value);
                    } else {
                        map.put(key, value);
                    }
                } else {
                    map.put(key, value);
                }
            }
        } catch (Throwable th) {
            q0.b("ComponentUtil", th.getMessage(), th);
        }
    }

    public static Map<String, Object> a(Map<String, Object> map, com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        d dVar = new d();
        if (map != null && !map.isEmpty()) {
            try {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    if (entry.getKey().equals("EventConfig")) {
                        if (entry.getValue() instanceof Map) {
                            linkedHashMap.put(entry.getKey(), b((Map) entry.getValue()));
                        } else {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    } else {
                        if (entry.getValue() instanceof String) {
                            linkedHashMap.put(entry.getKey(), dVar.a((String) entry.getValue(), aVar));
                        }
                        if (entry.getValue() instanceof Map) {
                            linkedHashMap.put(entry.getKey(), a((Map<String, Object>) entry.getValue(), aVar));
                        }
                        if (entry.getValue() instanceof List) {
                            List list = (List) entry.getValue();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                if (obj instanceof String) {
                                    arrayList.add(dVar.a((String) obj, aVar));
                                }
                                if (obj instanceof Map) {
                                    arrayList.add(a((Map<String, Object>) obj, aVar));
                                }
                                linkedHashMap.put(entry.getKey(), arrayList);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                q0.b("ComponentUtil", th.getMessage(), th);
            }
        }
        return linkedHashMap;
    }

    public static Map<String, Object> a(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getValue() instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) {
                    map2.put(entry.getKey(), a(((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) entry.getValue()).b()));
                } else if (entry.getValue() instanceof Map) {
                    map2.put(entry.getKey(), a((Map<String, Object>) entry.getValue()));
                } else {
                    map2.put(entry.getKey(), entry.getValue());
                }
            }
        } catch (Throwable th) {
            q0.b("ComponentUtil", th.getMessage(), th);
        }
        return map2;
    }

    public static String a() {
        String str;
        try {
            str = UUID.randomUUID().toString() + System.currentTimeMillis();
        } catch (Throwable th) {
            q0.a("ComponentUtil", th.getMessage(), th);
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        return System.currentTimeMillis() + "";
    }
}
