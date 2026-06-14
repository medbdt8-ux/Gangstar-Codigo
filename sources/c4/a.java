package c4;

/* JADX INFO: loaded from: classes7.dex */
public class a implements e {
    @Override // c4.e
    public boolean shouldEvictCache(String str, String str2) {
        return str.startsWith(str2);
    }
}
