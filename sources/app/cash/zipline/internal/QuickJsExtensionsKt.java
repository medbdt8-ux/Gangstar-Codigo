package app.cash.zipline.internal;

import app.cash.zipline.QuickJs;
import com.applovin.shadow.okhttp3.HttpUrl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.d2;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class QuickJsExtensionsKt {
    public static final void collectModuleDependencies(@NotNull QuickJs quickJs) {
        Intrinsics.checkNotNullParameter(quickJs, "quickJs");
        quickJs.evaluate("\n  (function initJsModuleApi() {\n    globalThis.define = function() {\n      var args = Array.from(arguments);\n      var factory = args.pop();\n      var dependencies = (args.length > 0) ? args.pop() : [];\n      var currentModuleDependencies = [];\n\n      dependencies.map(dependency => {\n        if (dependency == 'exports') {\n          return {};\n        } else {\n          currentModuleDependencies.push(dependency);\n        }\n      });\n\n      globalThis.app_cash_zipline_currentModuleDependencies = JSON.stringify(currentModuleDependencies);\n    };\n\n    // By convention, we set 'define.amd' to an object to declare we confirm to the AMD spec.\n    globalThis.define.amd = {};\n  })();\n  ", "collectDependencies.js");
    }

    @Nullable
    public static final String getGlobalThis(@NotNull QuickJs quickJs, @NotNull String key) {
        Intrinsics.checkNotNullParameter(quickJs, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return (String) quickJs.evaluate("globalThis." + key, "getGlobalThis.js");
    }

    @Nullable
    public static final String getLog(@NotNull QuickJs quickJs) {
        Intrinsics.checkNotNullParameter(quickJs, "quickJs");
        return getGlobalThis(quickJs, "log");
    }

    @NotNull
    public static final List<String> getModuleDependencies(@NotNull QuickJs quickJs) {
        Intrinsics.checkNotNullParameter(quickJs, "quickJs");
        String globalThis = getGlobalThis(quickJs, "app_cash_zipline_currentModuleDependencies");
        if (globalThis == null) {
            globalThis = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        Json.a aVar = Json.f79449d;
        aVar.getSerializersModule();
        return (List) aVar.decodeFromString(new kotlinx.serialization.internal.c(d2.f79301a), globalThis);
    }

    public static final void initModuleLoader(@NotNull QuickJs quickJs) {
        Intrinsics.checkNotNullParameter(quickJs, "quickJs");
        quickJs.evaluate("\n  (function initJsModuleApi() {\n    // Maps module IDs (like './kotlin-kotlin-stdlib-js-ir' or 'export') to their exports.\n    var idToExports = {};\n\n    // Retrieve an exported module. This doesn't need to be a global function, but it's convenient\n    // for callers who want access to a library they just loaded.\n    globalThis.require = function(id) {\n      var resolved = idToExports[id];\n      if (!resolved) {\n        throw Error('\"' + id + '\" not found in ' + JSON.stringify(Object.keys(idToExports)));\n      }\n      return resolved;\n    }\n\n    // This function accepts three arguments:\n    //   id: an optional string. If absent, use the currently-loading file name.\n    //   dependencies: an optional array of IDs, empty if absent.\n    //   factory: user code that consumes and exports dependencies. The arguments to this function\n    //      correspond 1:1 with the dependency names.\n    globalThis.define = function() {\n      var args = Array.from(arguments);\n      var factory = args.pop();\n      var dependencies = (args.length > 0) ? args.pop() : [];\n      var id = (args.length > 0) ? args.pop() : globalThis.app_cash_zipline_currentModuleId;\n      var exports = {};\n\n      var args = dependencies.map(dependency => {\n        if (dependency == 'exports') {\n          return exports;\n        } else if (dependency == 'require') {\n          return globalThis.require;\n        } else {\n          return globalThis.require(dependency);\n        }\n      });\n\n      var result = factory(...args);\n\n      idToExports[id] = result || exports;\n    };\n\n    // By convention, we set 'define.amd' to an object to declare we confirm to the AMD spec.\n    globalThis.define.amd = {};\n  })();\n  ", "define.js");
    }

    public static final void loadJsModule(@NotNull QuickJs quickJs, @NotNull String script, @NotNull String id2) {
        Intrinsics.checkNotNullParameter(quickJs, "quickJs");
        Intrinsics.checkNotNullParameter(script, "script");
        Intrinsics.checkNotNullParameter(id2, "id");
        QuickJs.evaluate$default(quickJs, "globalThis.app_cash_zipline_currentModuleId = '" + id2 + "';", null, 2, null);
        quickJs.evaluate(script, id2);
        QuickJs.evaluate$default(quickJs, "delete globalThis.app_cash_zipline_currentModuleId;", null, 2, null);
    }

    public static final void runApplication(@NotNull QuickJs quickJs, @NotNull String mainModuleId, @NotNull String mainFunction) {
        Intrinsics.checkNotNullParameter(quickJs, "quickJs");
        Intrinsics.checkNotNullParameter(mainModuleId, "mainModuleId");
        Intrinsics.checkNotNullParameter(mainFunction, "mainFunction");
        quickJs.evaluate("require('" + mainModuleId + "')." + mainFunction + "()", "RunApplication.kt");
    }

    public static final void loadJsModule(@NotNull QuickJs quickJs, @NotNull String id2, @NotNull byte[] bytecode) {
        Intrinsics.checkNotNullParameter(quickJs, "quickJs");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(bytecode, "bytecode");
        QuickJs.evaluate$default(quickJs, "globalThis.app_cash_zipline_currentModuleId = '" + id2 + "';", null, 2, null);
        quickJs.execute(bytecode);
        QuickJs.evaluate$default(quickJs, "delete globalThis.app_cash_zipline_currentModuleId;", null, 2, null);
    }
}
