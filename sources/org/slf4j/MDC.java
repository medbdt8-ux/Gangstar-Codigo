package org.slf4j;

import java.io.Closeable;
import java.util.Deque;
import java.util.Map;
import org.slf4j.helpers.Reporter;
import org.slf4j.helpers.i;
import wd.d;
import wd.e;

/* JADX INFO: loaded from: classes10.dex */
public class MDC {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static d f81438a;

    public static class b implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f81439a;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            MDC.remove(this.f81439a);
        }

        private b(String str) {
            this.f81439a = str;
        }
    }

    private static void a(e eVar) {
        if (eVar instanceof i) {
            Reporter.info("Temporary mdcAdapter given by SubstituteServiceProvider.");
            Reporter.info("This mdcAdapter will be replaced after backend initialization has completed.");
        }
    }

    private static d b() {
        e eVarK = LoggerFactory.k();
        if (eVarK != null) {
            d mDCAdapter = eVarK.getMDCAdapter();
            a(eVarK);
            return mDCAdapter;
        }
        Reporter.error("Failed to find provider.");
        Reporter.error("Defaulting to no-operation MDCAdapter implementation.");
        return new org.slf4j.helpers.e();
    }

    static void c(d dVar) {
        if (dVar == null) {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
        f81438a = dVar;
    }

    public static void clear() {
        if (getMDCAdapter() == null) {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
        getMDCAdapter().clear();
    }

    public static String get(String str) throws IllegalArgumentException {
        if (str == null) {
            throw new IllegalArgumentException("key parameter cannot be null");
        }
        if (getMDCAdapter() != null) {
            return getMDCAdapter().get(str);
        }
        throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
    }

    public static Map<String, String> getCopyOfContextMap() {
        if (getMDCAdapter() != null) {
            return getMDCAdapter().getCopyOfContextMap();
        }
        throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
    }

    public static d getMDCAdapter() {
        if (f81438a == null) {
            f81438a = b();
        }
        return f81438a;
    }

    public static String popByKey(String str) {
        if (getMDCAdapter() != null) {
            return getMDCAdapter().popByKey(str);
        }
        throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
    }

    public static void pushByKey(String str, String str2) {
        if (getMDCAdapter() == null) {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
        getMDCAdapter().pushByKey(str, str2);
    }

    public static void put(String str, String str2) throws IllegalArgumentException {
        if (str == null) {
            throw new IllegalArgumentException("key parameter cannot be null");
        }
        if (getMDCAdapter() == null) {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
        getMDCAdapter().put(str, str2);
    }

    public static b putCloseable(String str, String str2) throws IllegalArgumentException {
        put(str, str2);
        return new b(str);
    }

    public static void remove(String str) throws IllegalArgumentException {
        if (str == null) {
            throw new IllegalArgumentException("key parameter cannot be null");
        }
        if (getMDCAdapter() == null) {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
        getMDCAdapter().remove(str);
    }

    public static void setContextMap(Map<String, String> map) {
        if (getMDCAdapter() == null) {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
        getMDCAdapter().setContextMap(map);
    }

    public Deque<String> getCopyOfDequeByKey(String str) {
        if (getMDCAdapter() != null) {
            return getMDCAdapter().getCopyOfDequeByKey(str);
        }
        throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
    }
}
