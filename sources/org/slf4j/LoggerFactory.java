package org.slf4j;

import com.ironsource.C3411b4;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.LoggerFactory;
import org.slf4j.helpers.Reporter;
import org.slf4j.helpers.Util;
import org.slf4j.helpers.f;
import org.slf4j.helpers.g;
import org.slf4j.helpers.i;
import vd.a;
import vd.c;
import wd.d;
import wd.e;

/* JADX INFO: loaded from: classes10.dex */
public final class LoggerFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile int f81432a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static volatile e f81436e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final i f81433b = new i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final f f81434c = new f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static boolean f81435d = Util.safeGetBooleanSystemProperty("slf4j.detectLoggerNameMismatch");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f81437f = {"2.0"};

    private static final void b() {
        try {
            List listI = i();
            w(listI);
            if (listI == null || listI.isEmpty()) {
                f81432a = 4;
                Reporter.warn("No SLF4J providers were found.");
                Reporter.warn("Defaulting to no-operation (NOP) logger implementation");
                Reporter.warn("See https://www.slf4j.org/codes.html#noProviders for further details.");
                v(h());
            } else {
                f81436e = (e) listI.get(0);
                c();
                f81436e.initialize();
                f81432a = 3;
                u(listI);
            }
            r();
        } catch (Exception e10) {
            g(e10);
            throw new IllegalStateException("Unexpected initialization failure", e10);
        }
    }

    private static void c() {
        d mDCAdapter = f81436e.getMDCAdapter();
        if (mDCAdapter != null) {
            MDC.c(mDCAdapter);
        }
    }

    private static void d(org.slf4j.event.d dVar, int i10) {
        if (dVar.getLogger().isDelegateEventAware()) {
            e(i10);
        } else {
            if (dVar.getLogger().isDelegateNOP()) {
                return;
            }
            f();
        }
    }

    private static void e(int i10) {
        Reporter.warn("A number (" + i10 + ") of logging calls during the initialization phase have been intercepted and are");
        Reporter.warn("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        Reporter.warn("See also https://www.slf4j.org/codes.html#replay");
    }

    private static void f() {
        Reporter.warn("The following set of substitute loggers may have been accessed");
        Reporter.warn("during the initialization phase. Logging calls during this");
        Reporter.warn("phase were not honored. However, subsequent logging calls to these");
        Reporter.warn("loggers will work as normally expected.");
        Reporter.warn("See also https://www.slf4j.org/codes.html#substituteLogger");
    }

    static void g(Throwable th) {
        f81432a = 2;
        Reporter.error("Failed to instantiate SLF4J LoggerFactory", th);
    }

    public static a getILoggerFactory() {
        return k().getLoggerFactory();
    }

    public static c getLogger(String str) {
        return getILoggerFactory().getLogger(str);
    }

    static Set h() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = LoggerFactory.class.getClassLoader();
            Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class") : classLoader.getResources("org/slf4j/impl/StaticLoggerBinder.class");
            while (systemResources.hasMoreElements()) {
                linkedHashSet.add(systemResources.nextElement());
            }
        } catch (IOException e10) {
            Reporter.error("Error getting resources from path", e10);
        }
        return linkedHashSet;
    }

    static List i() {
        ArrayList arrayList = new ArrayList();
        ClassLoader classLoader = LoggerFactory.class.getClassLoader();
        e eVarO = o(classLoader);
        if (eVarO != null) {
            arrayList.add(eVarO);
            return arrayList;
        }
        Iterator it = l(classLoader).iterator();
        while (it.hasNext()) {
            y(arrayList, it);
        }
        return arrayList;
    }

    private static void j() {
        i iVar = f81433b;
        synchronized (iVar) {
            try {
                iVar.getSubstituteLoggerFactory().postInitialization();
                for (g gVar : iVar.getSubstituteLoggerFactory().getLoggers()) {
                    gVar.setDelegate(getLogger(gVar.getName()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static e k() {
        if (f81432a == 0) {
            synchronized (LoggerFactory.class) {
                try {
                    if (f81432a == 0) {
                        f81432a = 1;
                        q();
                    }
                } finally {
                }
            }
        }
        int i10 = f81432a;
        if (i10 == 1) {
            return f81433b;
        }
        if (i10 == 2) {
            throw new IllegalStateException("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit");
        }
        if (i10 == 3) {
            return f81436e;
        }
        if (i10 == 4) {
            return f81434c;
        }
        throw new IllegalStateException("Unreachable code");
    }

    private static ServiceLoader l(final ClassLoader classLoader) {
        return System.getSecurityManager() == null ? ServiceLoader.load(e.class, classLoader) : (ServiceLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: vd.d
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return LoggerFactory.n(classLoader);
            }
        });
    }

    private static boolean m(List list) {
        return list.size() > 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ServiceLoader n(ClassLoader classLoader) {
        return ServiceLoader.load(e.class, classLoader);
    }

    static e o(ClassLoader classLoader) {
        String property = System.getProperty("slf4j.provider");
        if (property != null && !property.isEmpty()) {
            try {
                Reporter.info(String.format("Attempting to load provider \"%s\" specified via \"%s\" system property", property, "slf4j.provider"));
                return (e) classLoader.loadClass(property).getConstructor(null).newInstance(null);
            } catch (ClassCastException e10) {
                Reporter.error(String.format("Specified SLF4JServiceProvider (%s) does not implement SLF4JServiceProvider interface", property), e10);
                return null;
            } catch (ClassNotFoundException e11) {
                e = e11;
                Reporter.error(String.format("Failed to instantiate the specified SLF4JServiceProvider (%s)", property), e);
                return null;
            } catch (IllegalAccessException e12) {
                e = e12;
                Reporter.error(String.format("Failed to instantiate the specified SLF4JServiceProvider (%s)", property), e);
                return null;
            } catch (InstantiationException e13) {
                e = e13;
                Reporter.error(String.format("Failed to instantiate the specified SLF4JServiceProvider (%s)", property), e);
                return null;
            } catch (NoSuchMethodException e14) {
                e = e14;
                Reporter.error(String.format("Failed to instantiate the specified SLF4JServiceProvider (%s)", property), e);
                return null;
            } catch (InvocationTargetException e15) {
                e = e15;
                Reporter.error(String.format("Failed to instantiate the specified SLF4JServiceProvider (%s)", property), e);
                return null;
            }
        }
        return null;
    }

    private static boolean p(Class cls, Class cls2) {
        return !cls2.isAssignableFrom(cls);
    }

    private static final void q() {
        b();
        if (f81432a == 3) {
            z();
        }
    }

    private static void r() {
        j();
        s();
        f81433b.getSubstituteLoggerFactory().clear();
    }

    private static void s() {
        LinkedBlockingQueue<org.slf4j.event.d> eventQueue = f81433b.getSubstituteLoggerFactory().getEventQueue();
        int size = eventQueue.size();
        ArrayList<org.slf4j.event.d> arrayList = new ArrayList(128);
        int i10 = 0;
        while (eventQueue.drainTo(arrayList, 128) != 0) {
            for (org.slf4j.event.d dVar : arrayList) {
                t(dVar);
                int i11 = i10 + 1;
                if (i10 == 0) {
                    d(dVar, size);
                }
                i10 = i11;
            }
            arrayList.clear();
        }
    }

    private static void t(org.slf4j.event.d dVar) {
        if (dVar == null) {
            return;
        }
        g logger = dVar.getLogger();
        String name = logger.getName();
        if (logger.isDelegateNull()) {
            throw new IllegalStateException("Delegate logger cannot be null at this state.");
        }
        if (logger.isDelegateNOP()) {
            return;
        }
        if (!logger.isDelegateEventAware()) {
            Reporter.warn(name);
        } else if (logger.isEnabledForLevel(dVar.getLevel())) {
            logger.log(dVar);
        }
    }

    private static void u(List list) {
        if (list.isEmpty()) {
            throw new IllegalStateException("No providers were found which is impossible after successful initialization.");
        }
        if (m(list)) {
            Reporter.info("Actual provider is of type [" + list.get(0) + C3411b4.j.f36702e);
            return;
        }
        Reporter.debug("Connected with provider of type [" + ((e) list.get(0)).getClass().getName() + C3411b4.j.f36702e);
    }

    private static void v(Set set) {
        if (set.isEmpty()) {
            return;
        }
        Reporter.warn("Class path contains SLF4J bindings targeting slf4j-api versions 1.7.x or earlier.");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Reporter.warn("Ignoring binding found at [" + ((URL) it.next()) + C3411b4.j.f36702e);
        }
        Reporter.warn("See https://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
    }

    private static void w(List list) {
        if (m(list)) {
            Reporter.warn("Class path contains multiple SLF4J providers.");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Reporter.warn("Found provider [" + ((e) it.next()) + C3411b4.j.f36702e);
            }
            Reporter.warn("See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    static void x() {
        f81432a = 0;
    }

    private static void y(List list, Iterator it) {
        try {
            list.add((e) it.next());
        } catch (ServiceConfigurationError e10) {
            Reporter.error("A service provider failed to instantiate:\n" + e10.getMessage());
        }
    }

    private static final void z() {
        try {
            String requestedApiVersion = f81436e.getRequestedApiVersion();
            boolean z10 = false;
            for (String str : f81437f) {
                if (requestedApiVersion.startsWith(str)) {
                    z10 = true;
                }
            }
            if (z10) {
                return;
            }
            Reporter.warn("The requested version " + requestedApiVersion + " by your slf4j provider is not compatible with " + Arrays.asList(f81437f).toString());
            Reporter.warn("See https://www.slf4j.org/codes.html#version_mismatch for further details.");
        } catch (Throwable th) {
            Reporter.error("Unexpected problem occurred during version sanity check", th);
        }
    }

    public static c getLogger(Class<?> cls) {
        Class<?> callingClass;
        c logger = getLogger(cls.getName());
        if (f81435d && (callingClass = Util.getCallingClass()) != null && p(cls, callingClass)) {
            Reporter.warn(String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", logger.getName(), callingClass.getName()));
            Reporter.warn("See https://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
        }
        return logger;
    }
}
