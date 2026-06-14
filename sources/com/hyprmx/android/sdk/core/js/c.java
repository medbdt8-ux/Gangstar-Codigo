package com.hyprmx.android.sdk.core.js;

import com.hyprmx.android.sdk.core.f;
import com.hyprmx.android.sdk.initialization.h;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.koushikdutta.quack.JavaScriptObject;
import com.koushikdutta.quack.QuackContext;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final QuackContext f31704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f31705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f31706c;

    public c() {
        QuackContext quackContextCreate;
        try {
            quackContextCreate = QuackContext.create();
        } catch (Error e10) {
            HyprMXLog.e("Error creating context: " + e10);
            quackContextCreate = null;
        }
        this.f31704a = quackContextCreate;
        this.f31705b = new ArrayList();
        this.f31706c = new f(this);
    }

    public final void a(String name, Object obj) {
        JavaScriptObject globalObject;
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(name, "name");
        QuackContext quackContext = this.f31704a;
        if (quackContext == null || (globalObject = quackContext.getGlobalObject()) == null) {
            return;
        }
        globalObject.set(name, obj);
    }

    public final Object b(String script) {
        String string;
        Intrinsics.checkNotNullParameter(script, "script");
        try {
            String message = "evaluateScriptForResponse " + script;
            Intrinsics.checkNotNullParameter(message, "message");
            String strTrimIndent = j.trimIndent("\n          var response = undefined;\n          try {\n            response = " + script + "\n          } catch (error) {\n            response = \"HyprEvalError \" + error;\n          }\n          response;\n        ");
            QuackContext quackContext = this.f31704a;
            Object objEvaluate = quackContext != null ? quackContext.evaluate(strTrimIndent) : null;
            if (objEvaluate != null && (string = objEvaluate.toString()) != null && j.contains$default((CharSequence) string, (CharSequence) "HyprEvalError", false, 2, (Object) null)) {
                throw new Exception(objEvaluate.toString());
            }
            return objEvaluate;
        } catch (Exception e10) {
            HyprMXLog.e("evaluateScriptForResponse " + script + " failed with exception " + e10, e10);
            for (d dVar : this.f31705b) {
                String error = e10.getLocalizedMessage();
                if (error == null) {
                    error = e10.getStackTrace().toString();
                } else {
                    Intrinsics.checkNotNullExpressionValue(error, "exception.localizedMessa…ion.stackTrace.toString()");
                }
                com.hyprmx.android.sdk.initialization.d dVar2 = (com.hyprmx.android.sdk.initialization.d) dVar;
                dVar2.getClass();
                Intrinsics.checkNotNullParameter(error, "error");
                dVar2.a(new h(error));
            }
            return null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        QuackContext quackContext = this.f31704a;
        if (quackContext != null) {
            quackContext.close();
        }
    }

    public final void a(String script) {
        String string;
        Intrinsics.checkNotNullParameter(script, "script");
        try {
            String message = "evaluate " + script;
            Intrinsics.checkNotNullParameter(message, "message");
            String strTrimIndent = j.trimIndent("\n          var response = undefined;\n          try {\n            " + script + "\n          } catch (error) {\n            response = \"HyprEvalError \" + error;\n          }\n          response;\n        ");
            QuackContext quackContext = this.f31704a;
            Object objEvaluate = quackContext != null ? quackContext.evaluate(strTrimIndent) : null;
            if (objEvaluate != null && (string = objEvaluate.toString()) != null && j.contains$default((CharSequence) string, (CharSequence) "HyprEvalError", false, 2, (Object) null)) {
                throw new Exception(objEvaluate.toString());
            }
        } catch (Exception e10) {
            HyprMXLog.e("Evaluate " + script + " failed with exception " + e10, e10);
            for (d dVar : this.f31705b) {
                String error = e10.getLocalizedMessage();
                if (error == null) {
                    error = e10.getStackTrace().toString();
                } else {
                    Intrinsics.checkNotNullExpressionValue(error, "exception.localizedMessa…ion.stackTrace.toString()");
                }
                com.hyprmx.android.sdk.initialization.d dVar2 = (com.hyprmx.android.sdk.initialization.d) dVar;
                dVar2.getClass();
                Intrinsics.checkNotNullParameter(error, "error");
                dVar2.a(new h(error));
            }
        }
    }
}
