package w;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.download.Command;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f83007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Map f83008d;

    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f83009d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Map f83010e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f83011a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f83012b = f83010e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f83013c = true;

        static {
            String strD = d();
            f83009d = strD;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strD)) {
                map.put(Command.HTTP_HEADER_USER_AGENT, Collections.singletonList(new b(strD)));
            }
            f83010e = Collections.unmodifiableMap(map);
        }

        private Map a() {
            HashMap map = new HashMap(this.f83012b.size());
            for (Map.Entry entry : this.f83012b.entrySet()) {
                map.put(entry.getKey(), new ArrayList((Collection) entry.getValue()));
            }
            return map;
        }

        private void b() {
            if (this.f83011a) {
                this.f83011a = false;
                this.f83012b = a();
            }
        }

        private List c(String str) {
            List list = (List) this.f83012b.get(str);
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            this.f83012b.put(str, arrayList);
            return arrayList;
        }

        static String d() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb2 = new StringBuilder(property.length());
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = property.charAt(i10);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb2.append(cCharAt);
                } else {
                    sb2.append('?');
                }
            }
            return sb2.toString();
        }

        public a addHeader(@NonNull String str, @NonNull String str2) {
            return addHeader(str, new b(str2));
        }

        public e build() {
            this.f83011a = true;
            return new e(this.f83012b);
        }

        public a setHeader(@NonNull String str, @Nullable String str2) {
            return setHeader(str, str2 == null ? null : new b(str2));
        }

        public a addHeader(@NonNull String str, @NonNull d dVar) {
            if (this.f83013c && Command.HTTP_HEADER_USER_AGENT.equalsIgnoreCase(str)) {
                return setHeader(str, dVar);
            }
            b();
            c(str).add(dVar);
            return this;
        }

        public a setHeader(@NonNull String str, @Nullable d dVar) {
            b();
            if (dVar == null) {
                this.f83012b.remove(str);
            } else {
                List listC = c(str);
                listC.clear();
                listC.add(dVar);
            }
            if (this.f83013c && Command.HTTP_HEADER_USER_AGENT.equalsIgnoreCase(str)) {
                this.f83013c = false;
            }
            return this;
        }
    }

    static final class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f83014a;

        b(String str) {
            this.f83014a = str;
        }

        @Override // w.d
        public String buildHeader() {
            return this.f83014a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f83014a.equals(((b) obj).f83014a);
            }
            return false;
        }

        public int hashCode() {
            return this.f83014a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f83014a + "'}";
        }
    }

    e(Map map) {
        this.f83007c = Collections.unmodifiableMap(map);
    }

    private String a(List list) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strBuildHeader = ((d) list.get(i10)).buildHeader();
            if (!TextUtils.isEmpty(strBuildHeader)) {
                sb2.append(strBuildHeader);
                if (i10 != list.size() - 1) {
                    sb2.append(',');
                }
            }
        }
        return sb2.toString();
    }

    private Map b() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f83007c.entrySet()) {
            String strA = a((List) entry.getValue());
            if (!TextUtils.isEmpty(strA)) {
                map.put(entry.getKey(), strA);
            }
        }
        return map;
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f83007c.equals(((e) obj).f83007c);
        }
        return false;
    }

    @Override // w.c
    public Map<String, String> getHeaders() {
        if (this.f83008d == null) {
            synchronized (this) {
                try {
                    if (this.f83008d == null) {
                        this.f83008d = Collections.unmodifiableMap(b());
                    }
                } finally {
                }
            }
        }
        return this.f83008d;
    }

    public int hashCode() {
        return this.f83007c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f83007c + '}';
    }
}
