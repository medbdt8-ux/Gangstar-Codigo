package io.didomi.sdk;

import android.content.SharedPreferences;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import io.didomi.sdk.user.model.UserAuth;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class pl {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f67265e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final String[] f67266f = {"Didomi_DCS", "Didomi_Token", "IABGPP_HDR_GppString", "IABTCF_AddtlConsent", AndroidTcfDataSource.TCF_TCSTRING_KEY};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f67267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final ja f67268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final kotlin.f f67270d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements oc.a {
        b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(o.b(pl.this.f67267a.b()));
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Regulation invoke() {
            return pl.this.f67267a.h();
        }
    }

    public pl(@NotNull n0 configurationRepository, @NotNull ja organizationUserRepository) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(organizationUserRepository, "organizationUserRepository");
        this.f67267a = configurationRepository;
        this.f67268b = organizationUserRepository;
        this.f67269c = kotlin.g.lazy(new b());
        this.f67270d = kotlin.g.lazy(new c());
    }

    private final boolean b() {
        return a() && !Intrinsics.areEqual(this.f67268b.d(), Boolean.FALSE);
    }

    private final Regulation c() {
        return (Regulation) this.f67270d.getValue();
    }

    private final String d() {
        return this.f67268b.g();
    }

    private final boolean a() {
        return ((Boolean) this.f67269c.getValue()).booleanValue();
    }

    public final void b(@NotNull SharedPreferences sharedPreferences) {
        int i10;
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        String strD = d();
        if (strD != null) {
            Set<String> setKeySet = sharedPreferences.getAll().keySet();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setKeySet.iterator();
            while (true) {
                i10 = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str = (String) next;
                String[] strArr = f67266f;
                int length = strArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length) {
                        String str2 = strArr[i11];
                        Intrinsics.checkNotNull(str);
                        if (kotlin.text.j.startsWith$default(str, str2, false, 2, (Object) null)) {
                            Intrinsics.checkNotNull(str);
                            if (kotlin.text.j.endsWith$default(str, strD, false, 2, (Object) null)) {
                                arrayList.add(next);
                            }
                        } else {
                            i11++;
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                Log.d$default("No data to delete for user with suffix " + strD + ".", null, 2, null);
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            int size = arrayList.size();
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                editorEdit.remove((String) obj);
            }
            editorEdit.apply();
        }
    }

    public final void c(@NotNull SharedPreferences sharedPreferences) {
        int i10;
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        if (!a()) {
            if (Intrinsics.areEqual(this.f67268b.d(), Boolean.FALSE)) {
                Log.e$default("Multiple storage feature is not enabled, `overrideMainStorage` will be ignored.", null, 2, null);
                return;
            }
            return;
        }
        if (!b()) {
            Log.d$default("Don't override main storage because of `overrideMainStorage` false.", null, 2, null);
            return;
        }
        String strD = d();
        if (strD == null || kotlin.text.j.isBlank(strD)) {
            Log.d$default("Don't override main storage because of user not set (no suffix).", null, 2, null);
            return;
        }
        String strD2 = d();
        if (strD2 == null) {
            strD2 = "";
        }
        Map<String, ?> all = sharedPreferences.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
        while (true) {
            i10 = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it.next();
            String key = next.getKey();
            Intrinsics.checkNotNull(key);
            if (kotlin.text.j.contains$default((CharSequence) key, (CharSequence) strD2, false, 2, (Object) null)) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            Intrinsics.checkNotNull(str);
            arrayList.add(TuplesKt.to(kotlin.text.j.removeSuffix(str, (CharSequence) strD2), String.valueOf(value)));
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Pair pair = (Pair) obj;
            editorEdit.putString((String) pair.component1(), (String) pair.component2());
        }
        editorEdit.apply();
    }

    public final void a(@NotNull SharedPreferences sharedPreferences) {
        int i10;
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Set<String> setKeySet = sharedPreferences.getAll().keySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setKeySet.iterator();
        while (true) {
            i10 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            String[] strArr = f67266f;
            int length = strArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                String str2 = strArr[i11];
                Intrinsics.checkNotNull(str);
                if (kotlin.text.j.startsWith$default(str, str2, false, 2, (Object) null)) {
                    Intrinsics.checkNotNull(str);
                    if (kotlin.text.j.contains$default((CharSequence) str, (CharSequence) UserAuth.SUFFIX_SEPARATOR, false, 2, (Object) null)) {
                        if (d() != null ? !kotlin.text.j.endsWith$default(str, r7, false, 2, (Object) null) : true) {
                            i10 = 1;
                        }
                    }
                } else {
                    i11++;
                }
            }
            if (i10 != 0) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            Log.d$default("No data to delete for all users.", null, 2, null);
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            editorEdit.remove((String) obj);
        }
        editorEdit.apply();
    }

    @NotNull
    public final String a(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (a() && d() != null) {
            String str = null;
            if (!kotlin.text.j.contains$default((CharSequence) key, (CharSequence) UserAuth.SUFFIX_SEPARATOR, false, 2, (Object) null)) {
                String[] strArr = f67266f;
                int length = strArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        break;
                    }
                    if (kotlin.text.j.startsWith$default(key, strArr[i10], false, 2, (Object) null)) {
                        str = key;
                        break;
                    }
                    i10++;
                }
                if (str != null) {
                    String str2 = str + d();
                    if (str2 != null) {
                        return str2;
                    }
                }
            }
        }
        return key;
    }

    @NotNull
    public final String[] b(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (a() && d() != null && !kotlin.text.j.contains$default((CharSequence) key, (CharSequence) UserAuth.SUFFIX_SEPARATOR, false, 2, (Object) null)) {
            for (String str : f67266f) {
                if (kotlin.text.j.startsWith$default(key, str, false, 2, (Object) null)) {
                    if (b()) {
                        return new String[]{key, key + d()};
                    }
                    return new String[]{key + d()};
                }
            }
            return new String[]{key};
        }
        return new String[]{key};
    }

    public final boolean a(@NotNull SharedPreferences sharedPreferences, @NotNull UserAuth userAuth) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(userAuth, "userAuth");
        return sharedPreferences.contains(c().getTokenKey() + yk.a(userAuth));
    }
}
