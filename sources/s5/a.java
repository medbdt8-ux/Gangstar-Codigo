package s5;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f82415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f82416b;

    public a(int i10, String str) {
        this.f82416b = i10;
        this.f82415a = str;
        if (TextUtils.isEmpty(str)) {
            this.f82415a = "([a-zA-Z0-9._-]+@[a-zA-Z0-9._-]+\\.[a-zA-Z0-9._-]+)|(\\+?0?86-?)?1[3-9]\\d{9}|(\\+\\d{1,2}\\s?)?\\(?\\d{3}\\)?[\\s.-]?\\d{3}[\\s.-]?\\d{4}";
        }
    }

    public String getRegexList() {
        return this.f82415a;
    }

    public int getVersion() {
        return this.f82416b;
    }

    public void setRegexList(String str) {
        this.f82415a = str;
    }

    public void setVersion(int i10) {
        this.f82416b = i10;
    }
}
