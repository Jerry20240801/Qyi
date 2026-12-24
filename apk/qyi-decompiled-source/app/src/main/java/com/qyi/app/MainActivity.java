package com.qyi.app;

import A.C0008i;
import A.s0;
import A.t0;
import A.u0;
import Y.o;
import Y.t;
import a.AbstractC0052a;
import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.activity.m;
import androidx.fragment.app.r;
import androidx.work.A;
import androidx.work.C0086d;
import androidx.work.s;
import androidx.work.u;
import com.qyi.app.MainActivity;
import com.qyi.app.StatusCheckWorker;
import g.AbstractActivityC0133k;
import g.C0132j;
import g0.AbstractC0143f;
import g0.C0153p;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import n0.AbstractC0274f;
import n0.AbstractC0275g;
import org.json.JSONObject;
import z0.n;

/* loaded from: classes.dex */
public final class MainActivity extends AbstractActivityC0133k {
    private volatile boolean currentWebOriginTrusted;
    private ValueCallback<Uri[]> fileCallback;
    private final androidx.activity.result.c filePickerLauncher;
    private volatile boolean isDarkThemeActive;
    private long lastBackPressMs;
    private final androidx.activity.result.c notifPermissionLauncher;
    private long pausedAtMs;
    private volatile boolean showingOfflineFallback;
    private final androidx.activity.result.c unknownSourceLauncher;
    private InAppUpdater updater;
    private WebView webView;

    public final class QyiJsBridge {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public QyiJsBridge() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX INFO: Access modifiers changed from: private */
        public static final void checkUpdate$lambda$1(MainActivity mainActivity) {
            z0.i.e(mainActivity, "this$0");
            mainActivity.checkUpdateManually();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX INFO: Access modifiers changed from: private */
        public static final void retryConnect$lambda$2(MainActivity mainActivity) {
            z0.i.e(mainActivity, "this$0");
            mainActivity.showWarmSplash(mainActivity.isDarkThemeActive);
            mainActivity.fetchStatusAndLoad();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX INFO: Access modifiers changed from: private */
        public static final void syncTheme$lambda$0(MainActivity mainActivity, boolean z2) {
            z0.i.e(mainActivity, "this$0");
            mainActivity.applySystemBarTheme(z2);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @JavascriptInterface
        public final void checkUpdate() {
            if (MainActivity.this.currentWebOriginTrusted) {
                MainActivity mainActivity = MainActivity.this;
                mainActivity.runOnUiThread(new k(mainActivity, 3));
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @JavascriptInterface
        public final String getRemoteConfig() {
            String string;
            return (MainActivity.this.currentWebOriginTrusted && (string = MainActivity.this.getSharedPreferences("qyi_hot_prefs", 0).getString("remote_config", "{}")) != null) ? string : "{}";
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @JavascriptInterface
        public final int getUiRev() {
            if (MainActivity.this.currentWebOriginTrusted) {
                return MainActivity.this.getSharedPreferences("qyi_hot_prefs", 0).getInt("ui_rev", 0);
            }
            return 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @JavascriptInterface
        public final String getUiVersion() {
            String string;
            return (MainActivity.this.currentWebOriginTrusted && (string = MainActivity.this.getSharedPreferences("qyi_hot_prefs", 0).getString("ui_version", "")) != null) ? string : "";
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @JavascriptInterface
        public final int getVersionCode() {
            return MainActivity.this.currentWebOriginTrusted ? 11 : 0;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @JavascriptInterface
        public final String getVersionName() {
            return MainActivity.this.currentWebOriginTrusted ? BuildConfig.VERSION_NAME : "";
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @JavascriptInterface
        public final void retryConnect() {
            if (MainActivity.this.currentWebOriginTrusted) {
                MainActivity mainActivity = MainActivity.this;
                mainActivity.runOnUiThread(new k(mainActivity, 2));
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @JavascriptInterface
        public final void syncTheme(final boolean z2) {
            if (MainActivity.this.currentWebOriginTrusted) {
                final MainActivity mainActivity = MainActivity.this;
                mainActivity.runOnUiThread(new Runnable() { // from class: com.qyi.app.i
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        MainActivity.QyiJsBridge.syncTheme$lambda$0(mainActivity, z2);
                    }
                });
            }
        }
    }

    public static final class ThemePalette {
        private final String accent;
        private final String bg;
        private final String ink;
        private final String line;
        private final String muted;
        private final String surf;
        private final String warm;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public ThemePalette(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            z0.i.e(str, "bg");
            z0.i.e(str2, "surf");
            z0.i.e(str3, "ink");
            z0.i.e(str4, "muted");
            z0.i.e(str5, "line");
            z0.i.e(str6, "accent");
            z0.i.e(str7, "warm");
            this.bg = str;
            this.surf = str2;
            this.ink = str3;
            this.muted = str4;
            this.line = str5;
            this.accent = str6;
            this.warm = str7;
        }

        public static /* synthetic */ ThemePalette copy$default(ThemePalette themePalette, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = themePalette.bg;
            }
            if ((i2 & 2) != 0) {
                str2 = themePalette.surf;
            }
            String str8 = str2;
            if ((i2 & 4) != 0) {
                str3 = themePalette.ink;
            }
            String str9 = str3;
            if ((i2 & 8) != 0) {
                str4 = themePalette.muted;
            }
            String str10 = str4;
            if ((i2 & 16) != 0) {
                str5 = themePalette.line;
            }
            String str11 = str5;
            if ((i2 & 32) != 0) {
                str6 = themePalette.accent;
            }
            String str12 = str6;
            if ((i2 & 64) != 0) {
                str7 = themePalette.warm;
            }
            return themePalette.copy(str, str8, str9, str10, str11, str12, str7);
        }

        public final String component1() {
            return this.bg;
        }

        public final String component2() {
            return this.surf;
        }

        public final String component3() {
            return this.ink;
        }

        public final String component4() {
            return this.muted;
        }

        public final String component5() {
            return this.line;
        }

        public final String component6() {
            return this.accent;
        }

        public final String component7() {
            return this.warm;
        }

        public final ThemePalette copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            z0.i.e(str, "bg");
            z0.i.e(str2, "surf");
            z0.i.e(str3, "ink");
            z0.i.e(str4, "muted");
            z0.i.e(str5, "line");
            z0.i.e(str6, "accent");
            z0.i.e(str7, "warm");
            return new ThemePalette(str, str2, str3, str4, str5, str6, str7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ThemePalette)) {
                return false;
            }
            ThemePalette themePalette = (ThemePalette) obj;
            return z0.i.a(this.bg, themePalette.bg) && z0.i.a(this.surf, themePalette.surf) && z0.i.a(this.ink, themePalette.ink) && z0.i.a(this.muted, themePalette.muted) && z0.i.a(this.line, themePalette.line) && z0.i.a(this.accent, themePalette.accent) && z0.i.a(this.warm, themePalette.warm);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String getAccent() {
            return this.accent;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String getBg() {
            return this.bg;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String getInk() {
            return this.ink;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String getLine() {
            return this.line;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String getMuted() {
            return this.muted;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String getSurf() {
            return this.surf;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String getWarm() {
            return this.warm;
        }

        public int hashCode() {
            return this.warm.hashCode() + ((this.accent.hashCode() + ((this.line.hashCode() + ((this.muted.hashCode() + ((this.ink.hashCode() + ((this.surf.hashCode() + (this.bg.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        }

        public String toString() {
            return "ThemePalette(bg=" + this.bg + ", surf=" + this.surf + ", ink=" + this.ink + ", muted=" + this.muted + ", line=" + this.line + ", accent=" + this.accent + ", warm=" + this.warm + ")";
        }
    }

    /* renamed from: com.qyi.app.MainActivity$checkUpdateManually$1, reason: invalid class name */
    public static final class AnonymousClass1 extends z0.j implements y0.a {
        final /* synthetic */ String $statusUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str) {
            super(0);
            this.$statusUrl = str;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(int i2, MainActivity mainActivity, String str, String str2, String str3, String str4, JSONObject jSONObject) {
            z0.i.e(mainActivity, "this$0");
            z0.i.e(str, "$updateApk");
            z0.i.e(jSONObject, "$j");
            if (i2 > 11 && mainActivity.isTrustedApkUri(Uri.parse(str))) {
                InAppUpdater inAppUpdater = mainActivity.updater;
                if (inAppUpdater == null) {
                    z0.i.g("updater");
                    throw null;
                }
                z0.i.b(str2);
                z0.i.b(str3);
                z0.i.b(str4);
                inAppUpdater.showUpdatePrompt(str2, str, str3, str4);
                return;
            }
            String str5 = "";
            String strOptString = jSONObject.optString("ui_version", "");
            z0.i.b(strOptString);
            if (!F0.l.I(strOptString)) {
                str5 = "（热更新 UI：" + strOptString + "）";
            }
            Toast.makeText(mainActivity, "当前已是最新客户端 v1.1.5-レイム" + str5, 0).show();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$1(MainActivity mainActivity) {
            z0.i.e(mainActivity, "this$0");
            Toast.makeText(mainActivity, "检查更新失败，请稍后再试", 0).show();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$2(MainActivity mainActivity) {
            z0.i.e(mainActivity, "this$0");
            Toast.makeText(mainActivity, "网络连接异常，无法检查更新", 0).show();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // y0.a
        public /* bridge */ /* synthetic */ Object invoke() throws IOException {
            m2invoke();
            return m0.g.f2624a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Possible override for method y0.a.invoke()Ljava/lang/Object; */
        /* renamed from: invoke, reason: collision with other method in class */
        public final void m2invoke() throws IOException {
            try {
                HttpURLConnection httpURLConnectionOpenHttpsWithRedirects = MainActivity.this.openHttpsWithRedirects(this.$statusUrl, 6000);
                if (httpURLConnectionOpenHttpsWithRedirects.getResponseCode() == 200) {
                    InputStream inputStream = httpURLConnectionOpenHttpsWithRedirects.getInputStream();
                    z0.i.d(inputStream, "getInputStream(...)");
                    final JSONObject jSONObject = new JSONObject(AbstractC0052a.w(new BufferedReader(new InputStreamReader(inputStream, F0.a.f171a), 8192)));
                    final int iOptInt = jSONObject.optInt("version_code", 1);
                    final String strOptString = jSONObject.optString("latest_version", "");
                    String strOptString2 = jSONObject.optString("apk_url", "");
                    MainActivity mainActivity = MainActivity.this;
                    z0.i.b(strOptString2);
                    final String strAppendCacheBust = mainActivity.appendCacheBust(strOptString2, iOptInt);
                    final String strOptString3 = jSONObject.optString("notice", "");
                    final String strOptString4 = jSONObject.optString("apk_sha256", "");
                    final MainActivity mainActivity2 = MainActivity.this;
                    mainActivity2.runOnUiThread(new Runnable() { // from class: com.qyi.app.j
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            MainActivity.AnonymousClass1.invoke$lambda$0(iOptInt, mainActivity2, strAppendCacheBust, strOptString, strOptString3, strOptString4, jSONObject);
                        }
                    });
                } else {
                    MainActivity mainActivity3 = MainActivity.this;
                    mainActivity3.runOnUiThread(new k(mainActivity3, 0));
                }
                httpURLConnectionOpenHttpsWithRedirects.disconnect();
            } catch (Exception unused) {
                MainActivity mainActivity4 = MainActivity.this;
                mainActivity4.runOnUiThread(new k(mainActivity4, 1));
            }
        }
    }

    /* renamed from: com.qyi.app.MainActivity$fetchStatusAndLoad$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01001 extends z0.j implements y0.a {
        final /* synthetic */ String $hubBase;
        final /* synthetic */ String $statusUrl;
        final /* synthetic */ MainActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01001(String str, MainActivity mainActivity, String str2) {
            super(0);
            this.$hubBase = str;
            this.this$0 = mainActivity;
            this.$statusUrl = str2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(z0.l lVar, MainActivity mainActivity, n nVar, n nVar2, n nVar3, n nVar4, n nVar5) {
            z0.i.e(lVar, "$shouldClearCache");
            z0.i.e(mainActivity, "this$0");
            z0.i.e(nVar, "$targetUrl");
            z0.i.e(nVar2, "$updateVer");
            z0.i.e(nVar3, "$updateApk");
            z0.i.e(nVar4, "$updateNotice");
            z0.i.e(nVar5, "$updateSha");
            if (lVar.f2928b) {
                WebView webView = mainActivity.webView;
                if (webView == null) {
                    z0.i.g("webView");
                    throw null;
                }
                webView.clearCache(true);
            }
            if (nVar.f2930b != null) {
                WebView webView2 = mainActivity.webView;
                if (webView2 == null) {
                    z0.i.g("webView");
                    throw null;
                }
                Object obj = nVar.f2930b;
                z0.i.b(obj);
                webView2.loadUrl((String) obj);
            } else {
                mainActivity.showNativeOfflineCard(mainActivity.isDarkThemeActive);
            }
            if (((CharSequence) nVar2.f2930b).length() <= 0 || !mainActivity.isTrustedApkUri(Uri.parse((String) nVar3.f2930b))) {
                return;
            }
            InAppUpdater inAppUpdater = mainActivity.updater;
            if (inAppUpdater != null) {
                inAppUpdater.showUpdatePrompt((String) nVar2.f2930b, (String) nVar3.f2930b, (String) nVar4.f2930b, (String) nVar5.f2930b);
            } else {
                z0.i.g("updater");
                throw null;
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // y0.a
        public /* bridge */ /* synthetic */ Object invoke() throws IOException {
            m3invoke();
            return m0.g.f2624a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Possible override for method y0.a.invoke()Ljava/lang/Object; */
        /* renamed from: invoke, reason: collision with other method in class */
        public final void m3invoke() throws IOException {
            n nVar;
            n nVar2;
            n nVar3;
            HttpURLConnection httpURLConnection;
            String string;
            n nVar4 = new n();
            nVar4.f2930b = this.$hubBase + "/?app=1";
            n nVar5 = new n();
            nVar5.f2930b = "";
            n nVar6 = new n();
            nVar6.f2930b = "";
            n nVar7 = new n();
            nVar7.f2930b = "";
            n nVar8 = new n();
            nVar8.f2930b = "";
            z0.l lVar = new z0.l();
            try {
                HttpURLConnection httpURLConnectionOpenHttpsWithRedirects = this.this$0.openHttpsWithRedirects(this.$statusUrl, 6000);
                if (httpURLConnectionOpenHttpsWithRedirects.getResponseCode() == 200) {
                    InputStream inputStream = httpURLConnectionOpenHttpsWithRedirects.getInputStream();
                    z0.i.d(inputStream, "getInputStream(...)");
                    httpURLConnection = httpURLConnectionOpenHttpsWithRedirects;
                    JSONObject jSONObject = new JSONObject(AbstractC0052a.w(new BufferedReader(new InputStreamReader(inputStream, F0.a.f171a), 8192)));
                    try {
                        SharedPreferences sharedPreferences = this.this$0.getSharedPreferences("qyi_hot_prefs", 0);
                        int iOptInt = jSONObject.optInt("ui_rev", 0);
                        try {
                            if (iOptInt > sharedPreferences.getInt("ui_rev", 0)) {
                                lVar.f2928b = true;
                            }
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("config");
                            if (jSONObjectOptJSONObject == null || (string = jSONObjectOptJSONObject.toString()) == null) {
                                string = "{}";
                            }
                            String strOptString = jSONObject.optString("ui_version", "");
                            try {
                                String strOptString2 = jSONObject.optString("apk_sha256", "");
                                sharedPreferences.edit().putInt("ui_rev", iOptInt).putString("ui_version", strOptString).putString("apk_sha256", strOptString2).putString("last_hours", jSONObject.optString("open_hours", "不定期开放")).putString("last_notice", jSONObject.optString("notice", "")).putString("remote_config", string).apply();
                                boolean zOptBoolean = jSONObject.optBoolean("is_open", false);
                                String strOptString3 = jSONObject.optString("chat_url", "");
                                z0.i.d(strOptString3, "optString(...)");
                                String string2 = F0.l.P(strOptString3).toString();
                                if (zOptBoolean && F0.l.M(string2, "https://", false) && this.this$0.isChatUrlAlive(string2)) {
                                    this.this$0.showingOfflineFallback = false;
                                    if (lVar.f2928b) {
                                        string2 = this.this$0.appendUiRevParam(string2, iOptInt);
                                    }
                                    nVar4.f2930b = string2;
                                } else if (zOptBoolean) {
                                    this.this$0.showingOfflineFallback = true;
                                    nVar4.f2930b = this.$hubBase + "/?app=1&offline=1&r=" + iOptInt;
                                } else {
                                    this.this$0.showingOfflineFallback = true;
                                    nVar4.f2930b = this.$hubBase + "/?app=1&r=" + iOptInt;
                                }
                                int iOptInt2 = jSONObject.optInt("version_code", 1);
                                if (iOptInt2 > 11) {
                                    String strOptString4 = jSONObject.optString("latest_version", "");
                                    z0.i.d(strOptString4, "optString(...)");
                                    nVar5.f2930b = strOptString4;
                                    MainActivity mainActivity = this.this$0;
                                    String strOptString5 = jSONObject.optString("apk_url", "");
                                    z0.i.d(strOptString5, "optString(...)");
                                    nVar3 = nVar6;
                                    try {
                                        nVar3.f2930b = mainActivity.appendCacheBust(strOptString5, iOptInt2);
                                        String strOptString6 = jSONObject.optString("notice", "");
                                        z0.i.d(strOptString6, "optString(...)");
                                        nVar2 = nVar7;
                                        try {
                                            nVar2.f2930b = strOptString6;
                                            z0.i.b(strOptString2);
                                            nVar = nVar8;
                                        } catch (Exception unused) {
                                            nVar = nVar8;
                                            nVar4.f2930b = null;
                                            MainActivity mainActivity2 = this.this$0;
                                            mainActivity2.runOnUiThread(new e(lVar, mainActivity2, nVar4, nVar5, nVar3, nVar2, nVar, 1));
                                        }
                                    } catch (Exception unused2) {
                                        nVar = nVar8;
                                        nVar2 = nVar7;
                                        nVar4.f2930b = null;
                                        MainActivity mainActivity22 = this.this$0;
                                        mainActivity22.runOnUiThread(new e(lVar, mainActivity22, nVar4, nVar5, nVar3, nVar2, nVar, 1));
                                    }
                                    try {
                                        nVar.f2930b = strOptString2;
                                    } catch (Exception unused3) {
                                        nVar4.f2930b = null;
                                        MainActivity mainActivity222 = this.this$0;
                                        mainActivity222.runOnUiThread(new e(lVar, mainActivity222, nVar4, nVar5, nVar3, nVar2, nVar, 1));
                                    }
                                } else {
                                    nVar = nVar8;
                                    nVar2 = nVar7;
                                    nVar3 = nVar6;
                                }
                                StatusCheckWorker.Companion companion = StatusCheckWorker.Companion;
                                MainActivity mainActivity3 = this.this$0;
                                String strOptString7 = jSONObject.optString("notice", "");
                                z0.i.d(strOptString7, "optString(...)");
                                companion.saveSnapshot(mainActivity3, zOptBoolean, iOptInt2, strOptString7);
                            } catch (Exception unused4) {
                                nVar = nVar8;
                                nVar2 = nVar7;
                                nVar3 = nVar6;
                            }
                        } catch (Exception unused5) {
                            nVar3 = nVar6;
                        }
                    } catch (Exception unused6) {
                        nVar2 = nVar7;
                        nVar = nVar8;
                        nVar3 = nVar6;
                        nVar4.f2930b = null;
                        MainActivity mainActivity2222 = this.this$0;
                        mainActivity2222.runOnUiThread(new e(lVar, mainActivity2222, nVar4, nVar5, nVar3, nVar2, nVar, 1));
                    }
                } else {
                    httpURLConnection = httpURLConnectionOpenHttpsWithRedirects;
                    nVar = nVar8;
                    nVar2 = nVar7;
                    nVar3 = nVar6;
                }
                httpURLConnection.disconnect();
            } catch (Exception unused7) {
                nVar = nVar8;
                nVar2 = nVar7;
            }
            MainActivity mainActivity22222 = this.this$0;
            mainActivity22222.runOnUiThread(new e(lVar, mainActivity22222, nVar4, nVar5, nVar3, nVar2, nVar, 1));
        }
    }

    /* renamed from: com.qyi.app.MainActivity$onCreate$3, reason: invalid class name */
    public static final class AnonymousClass3 extends m {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public AnonymousClass3() {
            super(true);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX INFO: Access modifiers changed from: private */
        public static final void handleOnBackPressed$lambda$0(MainActivity mainActivity, String str) {
            z0.i.e(mainActivity, "this$0");
            if (z0.i.a(str, "true")) {
                return;
            }
            WebView webView = mainActivity.webView;
            if (webView == null) {
                z0.i.g("webView");
                throw null;
            }
            String url = webView.getUrl();
            if (url == null) {
                url = "";
            }
            WebView webView2 = mainActivity.webView;
            if (webView2 == null) {
                z0.i.g("webView");
                throw null;
            }
            if (webView2.canGoBack() && !F0.l.M(url, "about:blank", false) && !F0.l.M(url, "https://local.qyi.app", false)) {
                WebView webView3 = mainActivity.webView;
                if (webView3 != null) {
                    webView3.goBack();
                    return;
                } else {
                    z0.i.g("webView");
                    throw null;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - mainActivity.lastBackPressMs < 2000) {
                mainActivity.finish();
            } else {
                mainActivity.lastBackPressMs = jCurrentTimeMillis;
                Toast.makeText(mainActivity, "再按一次退出 Qyi", 0).show();
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // androidx.activity.m
        public void handleOnBackPressed() {
            WebView webView = MainActivity.this.webView;
            if (webView == null) {
                z0.i.g("webView");
                throw null;
            }
            final MainActivity mainActivity = MainActivity.this;
            webView.evaluateJavascript("(function(){return window.handleAndroidBack ? !!window.handleAndroidBack() : false;})()", new ValueCallback() { // from class: com.qyi.app.l
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    MainActivity.AnonymousClass3.handleOnBackPressed$lambda$0(mainActivity, (String) obj);
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MainActivity() {
        getSavedStateRegistry().c("androidx:appcompat", new Q.a(this));
        addOnContextAvailableListener(new C0132j(this));
        this.currentWebOriginTrusted = true;
        final int i2 = 0;
        androidx.activity.result.c cVarRegisterForActivityResult = registerForActivityResult(new r(1), new androidx.activity.result.b(this) { // from class: com.qyi.app.h

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MainActivity f1591b;

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            {
                this.f1591b = this;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // androidx.activity.result.b
            public final void a(Object obj) {
                switch (i2) {
                    case 0:
                        MainActivity.filePickerLauncher$lambda$0(this.f1591b, (Uri) obj);
                        break;
                    default:
                        MainActivity.unknownSourceLauncher$lambda$2(this.f1591b, (androidx.activity.result.a) obj);
                        break;
                }
            }
        });
        z0.i.d(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.filePickerLauncher = cVarRegisterForActivityResult;
        androidx.activity.result.c cVarRegisterForActivityResult2 = registerForActivityResult(new r(3), new C0008i());
        z0.i.d(cVarRegisterForActivityResult2, "registerForActivityResult(...)");
        this.notifPermissionLauncher = cVarRegisterForActivityResult2;
        final int i3 = 1;
        androidx.activity.result.c cVarRegisterForActivityResult3 = registerForActivityResult(new r(4), new androidx.activity.result.b(this) { // from class: com.qyi.app.h

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MainActivity f1591b;

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            {
                this.f1591b = this;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // androidx.activity.result.b
            public final void a(Object obj) {
                switch (i3) {
                    case 0:
                        MainActivity.filePickerLauncher$lambda$0(this.f1591b, (Uri) obj);
                        break;
                    default:
                        MainActivity.unknownSourceLauncher$lambda$2(this.f1591b, (androidx.activity.result.a) obj);
                        break;
                }
            }
        });
        z0.i.d(cVarRegisterForActivityResult3, "registerForActivityResult(...)");
        this.unknownSourceLauncher = cVarRegisterForActivityResult3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final String appendCacheBust(String str, int i2) {
        if (F0.l.I(str) || F0.l.D(str, "?v=") || F0.l.D(str, "&v=")) {
            return str;
        }
        return str + (F0.l.D(str, "?") ? "&" : "?") + "v=" + i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final String appendUiRevParam(String str, int i2) {
        if (i2 <= 0) {
            return str;
        }
        return str + (F0.l.D(str, "?") ? "&" : "?") + "_r=" + i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final void applySystemBarTheme(boolean z2) {
        this.isDarkThemeActive = z2;
        int color = Color.parseColor(z2 ? "#121417" : "#F5F3EE");
        getWindow().setStatusBarColor(color);
        getWindow().setNavigationBarColor(color);
        getWindow().getDecorView().setBackgroundColor(color);
        WebView webView = this.webView;
        if (webView != null) {
            webView.setBackgroundColor(color);
        }
        Window window = getWindow();
        getWindow().getDecorView();
        int i2 = Build.VERSION.SDK_INT;
        AbstractC0143f u0Var = i2 >= 30 ? new u0(window) : i2 >= 26 ? new t0(window) : new s0(window);
        boolean z3 = !z2;
        u0Var.A(z3);
        u0Var.z(z3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final void checkUpdateManually() {
        String str = F0.l.Q(BuildConfig.HUB_BASE_URL, '/') + "/status.json?t=" + System.currentTimeMillis();
        Toast.makeText(this, "正在检查客户端更新…", 0).show();
        new p0.a(new AnonymousClass1(str)).start();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchStatusAndLoad() {
        String strQ = F0.l.Q(BuildConfig.HUB_BASE_URL, '/');
        new p0.a(new C01001(strQ, this, strQ + "/status.json?t=" + System.currentTimeMillis())).start();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void filePickerLauncher$lambda$0(MainActivity mainActivity, Uri uri) {
        z0.i.e(mainActivity, "this$0");
        ValueCallback<Uri[]> valueCallback = mainActivity.fileCallback;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(uri != null ? new Uri[]{uri} : null);
        }
        mainActivity.fileCallback = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isChatUrlAlive(String str) throws IOException {
        try {
            HttpURLConnection httpURLConnectionOpenHttpsWithRedirects = openHttpsWithRedirects(F0.l.Q(str, '/') + "/api/bootstrap", 3500);
            int responseCode = httpURLConnectionOpenHttpsWithRedirects.getResponseCode();
            httpURLConnectionOpenHttpsWithRedirects.disconnect();
            return 200 <= responseCode && responseCode < 400;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isTrustedApkUri(Uri uri) {
        if (uri == null) {
            return false;
        }
        String scheme = uri.getScheme();
        if (scheme == null) {
            scheme = "";
        }
        Locale locale = Locale.ROOT;
        String lowerCase = scheme.toLowerCase(locale);
        z0.i.d(lowerCase, "toLowerCase(...)");
        String host = uri.getHost();
        if (host == null) {
            host = "";
        }
        String lowerCase2 = host.toLowerCase(locale);
        z0.i.d(lowerCase2, "toLowerCase(...)");
        String path = uri.getPath();
        String lowerCase3 = (path != null ? path : "").toLowerCase(locale);
        z0.i.d(lowerCase3, "toLowerCase(...)");
        if (lowerCase.equals("https") && lowerCase3.endsWith(".apk")) {
            return lowerCase2.equals("untitledcompany.studio") || lowerCase2.endsWith(".untitledcompany.studio") || lowerCase2.equals("qyi-hub.pages.dev") || (lowerCase2.equals("github.com") && F0.l.M(lowerCase3, "/52htlyx-star/qyi-hub/", false)) || lowerCase2.endsWith(".githubusercontent.com");
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isTrustedWebOrigin(String str) {
        if (str == null || F0.l.I(str)) {
            return false;
        }
        if (F0.l.M(str, "about:blank", false) || F0.l.M(str, "https://local.qyi.app", false)) {
            return true;
        }
        try {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            String str2 = "";
            if (scheme == null) {
                scheme = "";
            }
            Locale locale = Locale.ROOT;
            String lowerCase = scheme.toLowerCase(locale);
            z0.i.d(lowerCase, "toLowerCase(...)");
            String host = uri.getHost();
            if (host != null) {
                str2 = host;
            }
            String lowerCase2 = str2.toLowerCase(locale);
            z0.i.d(lowerCase2, "toLowerCase(...)");
            if (!lowerCase.equals("https")) {
                return false;
            }
            if (!lowerCase2.equals("untitledcompany.studio") && !lowerCase2.endsWith(".untitledcompany.studio")) {
                if (!lowerCase2.equals("qyi-hub.pages.dev")) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifPermissionLauncher$lambda$1(Boolean bool) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final HttpURLConnection openHttpsWithRedirects(String str, int i2) throws IOException {
        for (int i3 = 0; i3 < 6; i3++) {
            URL url = new URL(str);
            if (!F0.l.E(url.getProtocol(), "https")) {
                throw new SecurityException("拒绝非 HTTPS 明文连接: " + str);
            }
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            z0.i.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setConnectTimeout(i2);
            httpURLConnection.setReadTimeout(i2);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setRequestProperty("Cache-Control", "no-cache");
            httpURLConnection.setRequestProperty("User-Agent", "QyiAndroid/1.1.5-レイム");
            if (!AbstractC0275g.K(301, 302, 303, 307, 308).contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                return httpURLConnection;
            }
            String headerField = httpURLConnection.getHeaderField("Location");
            httpURLConnection.disconnect();
            if (headerField == null || F0.l.I(headerField)) {
                throw new IllegalStateException("重定向目标为空");
            }
            str = new URL(url, headerField).toString();
            z0.i.d(str, "toString(...)");
        }
        throw new IllegalStateException("重定向次数超限");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ HttpURLConnection openHttpsWithRedirects$default(MainActivity mainActivity, String str, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 6000;
        }
        return mainActivity.openHttpsWithRedirects(str, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ThemePalette palette(boolean z2) {
        return z2 ? new ThemePalette("#121417", "#1B1E23", "#E4E6EA", "#8B919B", "#2A2E35", "#82B5AC", "#D1A27A") : new ThemePalette("#F5F3EE", "#FFFFFF", "#2B2D31", "#8A8F98", "#E8E4DB", "#5B8C85", "#B07A4F");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void requestNotifIfNeeded() {
        if (Build.VERSION.SDK_INT < 33 || AbstractC0143f.i(this, "android.permission.POST_NOTIFICATIONS") == 0) {
            return;
        }
        this.notifPermissionLauncher.a("android.permission.POST_NOTIFICATIONS");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void scheduleBackgroundWatcher() {
        C0086d c0086d = new C0086d(2, false, false, false, false, -1L, -1L, AbstractC0274f.P(new LinkedHashSet()));
        TimeUnit timeUnit = TimeUnit.MINUTES;
        z0.i.e(timeUnit, "repeatIntervalTimeUnit");
        u uVar = new u(StatusCheckWorker.class, 1);
        C0153p c0153p = (C0153p) uVar.f561b;
        long millis = timeUnit.toMillis(15L);
        c0153p.getClass();
        String str = C0153p.f1904x;
        if (millis < 900000) {
            s.d().g(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        long j2 = millis < 900000 ? 900000L : millis;
        if (millis < 900000) {
            millis = 900000;
        }
        if (j2 < 900000) {
            s.d().g(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        c0153p.h = j2 >= 900000 ? j2 : 900000L;
        if (millis < 300000) {
            s.d().g(str, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (millis > c0153p.h) {
            s.d().g(str, "Flex duration greater than interval duration; Changed to " + j2);
        }
        long j3 = c0153p.h;
        if (300000 > j3) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum 300000.");
        }
        if (millis < 300000) {
            millis = 300000;
        } else if (millis > j3) {
            millis = j3;
        }
        c0153p.f1912i = millis;
        ((C0153p) uVar.f561b).f1913j = c0086d;
        new o(t.J(this), "qyi_status_watcher", 2, Collections.singletonList((A) uVar.b())).J();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final void showNativeOfflineCard(boolean z2) {
        this.showingOfflineFallback = true;
        this.currentWebOriginTrusted = true;
        ThemePalette themePalettePalette = palette(z2);
        String strComponent1 = themePalettePalette.component1();
        String strComponent2 = themePalettePalette.component2();
        String strComponent3 = themePalettePalette.component3();
        String strComponent4 = themePalettePalette.component4();
        String strComponent5 = themePalettePalette.component5();
        String strComponent6 = themePalettePalette.component6();
        String strComponent7 = themePalettePalette.component7();
        SharedPreferences sharedPreferences = getSharedPreferences("qyi_hot_prefs", 0);
        String string = sharedPreferences.getString("last_hours", "不定期开放");
        String strL = F0.l.L(F0.l.L(string != null ? string : "不定期开放", "<", ""), ">", "");
        String string2 = sharedPreferences.getString("last_notice", "网络暂时未连通，或主机正在安静休息中。");
        if (string2 == null) {
            string2 = "";
        }
        String strL2 = F0.l.L(F0.l.L(F0.l.L(string2, "<", ""), ">", ""), "\n", "<br>");
        String string3 = sharedPreferences.getString("ui_version", "");
        if (string3 == null) {
            string3 = "";
        }
        String strL3 = F0.l.L(F0.l.L(string3, "<", ""), ">", "");
        String strC = F0.d.C("\n            <!DOCTYPE html>\n            <html><head><meta charset=\"utf-8\"><meta name=\"viewport\" content=\"width=device-width,initial-scale=1\">\n            <style>\n              *{box-sizing:border-box;-webkit-tap-highlight-color:transparent}\n              html,body{margin:0;min-height:100%;background:" + strComponent1 + ";color:" + strComponent3 + ";display:flex;align-items:center;justify-content:center;\n                padding:20px;font-family:\"PingFang SC\",\"Noto Sans SC\",system-ui,sans-serif;user-select:none}\n              .card{width:100%;max-width:390px;background:" + strComponent2 + ";border:1px solid " + strComponent5 + ";border-radius:24px;padding:26px 22px;\n                box-shadow:0 8px 30px rgba(0,0,0,.08);text-align:center;animation:rise .28s ease}\n              .pill{display:inline-flex;align-items:center;gap:6px;padding:5px 13px;border-radius:999px;font-size:12px;font-weight:600;\n                color:" + strComponent7 + ";background:rgba(176,122,79,.12);margin-bottom:14px}\n              .dot{width:7px;height:7px;border-radius:50%;background:" + strComponent7 + "}\n              h2{margin:0;font-size:21px;font-weight:600;letter-spacing:.5px}\n              .sub{font-size:12px;color:" + strComponent4 + ";margin-top:5px}\n              .box{margin:18px 0;padding:14px 15px;border-radius:16px;background:" + strComponent1 + ";border:1px solid " + strComponent5 + ";text-align:left;font-size:12.5px;line-height:1.75;color:" + strComponent4 + "}\n              .row{display:flex;justify-content:space-between;margin-bottom:6px;font-size:12px}\n              .row b{color:" + strComponent3 + ";font-weight:500}\n              .btn{width:100%;padding:12px;border:none;border-radius:14px;background:" + strComponent6 + ";color:#fff;font-size:14px;font-weight:600;cursor:pointer}\n              .btn:active{transform:scale(.97);opacity:.9}\n              .foot{margin-top:14px;font-size:11px;color:" + strComponent4 + ";line-height:1.7}\n              @keyframes rise{from{opacity:0;transform:translateY(8px)}to{opacity:1;transform:none}}\n            </style></head><body>\n              <div class=\"card\">\n                <div class=\"pill\"><span class=\"dot\"></span>主机休息或网络未连通</div>\n                <h2>Qyi</h2>\n                <div class=\"sub\">安静守候 · 随时重连</div>\n                <div class=\"box\">\n                  <div class=\"row\"><span>开放时段</span><b>" + strL + "</b></div>\n                  <div class=\"row\"><span>当前客户端</span><b>v" + (F0.l.I(strL3) ^ true ? "1.1.5-レイム · UI ".concat(strL3) : BuildConfig.VERSION_NAME) + "</b></div>\n                  <div style=\"margin-top:8px;padding-top:8px;border-top:1px dashed " + strComponent5 + "\">" + strL2 + "</div>\n                </div>\n                <button class=\"btn\" onclick=\"window.QyiApp && window.QyiApp.retryConnect()\">重新检测主机连接</button>\n                <div class=\"foot\"><em>Never hardcoded. Always becoming.</em><br>—— Qyi by Untitled-company</div>\n              </div>\n            </body></html>\n        ");
        WebView webView = this.webView;
        if (webView != null) {
            webView.loadDataWithBaseURL("https://local.qyi.app/", strC, "text/html", "UTF-8", null);
        } else {
            z0.i.g("webView");
            throw null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final void showWarmSplash(boolean z2) {
        ThemePalette themePalettePalette = palette(z2);
        String strComponent1 = themePalettePalette.component1();
        String strComponent3 = themePalettePalette.component3();
        String strComponent4 = themePalettePalette.component4();
        String strC = F0.d.C("\n            <!DOCTYPE html>\n            <html><head><meta charset=\"utf-8\"><meta name=\"viewport\" content=\"width=device-width,initial-scale=1\">\n            <style>\n              html,body{margin:0;height:100%;background:" + strComponent1 + ";color:" + strComponent3 + ";display:flex;align-items:center;justify-content:center;\n                font-family:\"PingFang SC\",\"Noto Sans SC\",system-ui,sans-serif;user-select:none}\n              .wrap{text-align:center;animation:fade .32s ease}\n              .dot{width:13px;height:13px;border-radius:50%;background:" + themePalettePalette.component6() + ";margin:0 auto 18px;\n                animation:pulse 2.2s ease-in-out infinite}\n              .t{font-size:20px;font-weight:600;letter-spacing:1.2px}\n              .s{font-size:12px;color:" + strComponent4 + ";margin-top:8px;letter-spacing:.4px}\n              @keyframes pulse{0%,100%{transform:scale(1);opacity:.72}50%{transform:scale(1.38);opacity:1}}\n              @keyframes fade{from{opacity:0;transform:translateY(5px)}to{opacity:1;transform:none}}\n            </style></head><body>\n              <div class=\"wrap\"><div class=\"dot\"></div><div class=\"t\">Qyi</div><div class=\"s\">正在唤醒连接…</div></div>\n            </body></html>\n        ");
        WebView webView = this.webView;
        if (webView != null) {
            webView.loadDataWithBaseURL("https://local.qyi.app/", strC, "text/html", "UTF-8", null);
        } else {
            z0.i.g("webView");
            throw null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void unknownSourceLauncher$lambda$2(MainActivity mainActivity, androidx.activity.result.a aVar) {
        z0.i.e(mainActivity, "this$0");
        InAppUpdater inAppUpdater = mainActivity.updater;
        if (inAppUpdater != null) {
            if (inAppUpdater != null) {
                inAppUpdater.onUnknownSourcePermissionResult();
            } else {
                z0.i.g("updater");
                throw null;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.fragment.app.i, androidx.activity.k, q.j, android.app.Activity
    @SuppressLint({"SetJavaScriptEnabled"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setSoftInputMode(16);
        InAppUpdater inAppUpdater = new InAppUpdater(this, this.unknownSourceLauncher);
        this.updater = inAppUpdater;
        inAppUpdater.cleanupOldApks();
        boolean z2 = (getResources().getConfiguration().uiMode & 48) == 32;
        WebView webView = new WebView(this);
        this.webView = webView;
        setContentView(webView);
        applySystemBarTheme(z2);
        showWarmSplash(z2);
        WebView webView2 = this.webView;
        if (webView2 == null) {
            z0.i.g("webView");
            throw null;
        }
        WebSettings settings = webView2.getSettings();
        z0.i.d(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(true);
        settings.setCacheMode(-1);
        settings.setMixedContentMode(1);
        settings.setTextZoom(100);
        WebView webView3 = this.webView;
        if (webView3 == null) {
            z0.i.g("webView");
            throw null;
        }
        webView3.setVerticalScrollBarEnabled(false);
        WebView webView4 = this.webView;
        if (webView4 == null) {
            z0.i.g("webView");
            throw null;
        }
        webView4.setHorizontalScrollBarEnabled(false);
        WebView webView5 = this.webView;
        if (webView5 == null) {
            z0.i.g("webView");
            throw null;
        }
        webView5.setOverScrollMode(2);
        WebView webView6 = this.webView;
        if (webView6 == null) {
            z0.i.g("webView");
            throw null;
        }
        webView6.addJavascriptInterface(new QyiJsBridge(), "QyiApp");
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        WebView webView7 = this.webView;
        if (webView7 == null) {
            z0.i.g("webView");
            throw null;
        }
        cookieManager.setAcceptThirdPartyCookies(webView7, true);
        WebView webView8 = this.webView;
        if (webView8 == null) {
            z0.i.g("webView");
            throw null;
        }
        webView8.setWebViewClient(new WebViewClient() { // from class: com.qyi.app.MainActivity.onCreate.1
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView9, String str) {
                super.onPageFinished(webView9, str);
                CookieManager.getInstance().flush();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView9, String str, Bitmap bitmap) {
                MainActivity mainActivity = MainActivity.this;
                mainActivity.currentWebOriginTrusted = mainActivity.isTrustedWebOrigin(str);
                if (str != null && !F0.l.I(str) && !F0.l.M(str, "https://local.qyi.app", false)) {
                    MainActivity.this.showingOfflineFallback = F0.l.D(str, "offline=1");
                }
                super.onPageStarted(webView9, str, bitmap);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView9, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                String string;
                if (webResourceRequest == null || !webResourceRequest.isForMainFrame()) {
                    return;
                }
                Uri url = webResourceRequest.getUrl();
                if (url == null || (string = url.toString()) == null) {
                    string = "";
                }
                String strQ = F0.l.Q(BuildConfig.HUB_BASE_URL, '/');
                if (F0.l.M(string, strQ, false) || F0.l.M(string, "https://local.qyi.app", false)) {
                    MainActivity mainActivity = MainActivity.this;
                    mainActivity.showNativeOfflineCard(mainActivity.isDarkThemeActive);
                } else {
                    MainActivity.this.showingOfflineFallback = true;
                    if (webView9 != null) {
                        webView9.loadUrl(strQ.concat("/?app=1&offline=1"));
                    }
                }
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView9, WebResourceRequest webResourceRequest) {
                Uri url = webResourceRequest != null ? webResourceRequest.getUrl() : null;
                if (url == null) {
                    return false;
                }
                String path = url.getPath();
                if (path == null) {
                    path = "";
                }
                String lowerCase = path.toLowerCase(Locale.ROOT);
                z0.i.d(lowerCase, "toLowerCase(...)");
                if (!lowerCase.endsWith(".apk")) {
                    return false;
                }
                if (MainActivity.this.isTrustedApkUri(url)) {
                    String string = MainActivity.this.getSharedPreferences("qyi_hot_prefs", 0).getString("apk_sha256", "");
                    if (string == null) {
                        string = "";
                    }
                    InAppUpdater inAppUpdater2 = MainActivity.this.updater;
                    if (inAppUpdater2 == null) {
                        z0.i.g("updater");
                        throw null;
                    }
                    String string2 = url.toString();
                    z0.i.d(string2, "toString(...)");
                    inAppUpdater2.startDownloadAndInstall("", string2, "", string);
                } else {
                    Toast.makeText(MainActivity.this, "已拦截非官方来源安装包链接", 1).show();
                }
                return true;
            }
        });
        WebView webView9 = this.webView;
        if (webView9 == null) {
            z0.i.g("webView");
            throw null;
        }
        webView9.setWebChromeClient(new WebChromeClient() { // from class: com.qyi.app.MainActivity.onCreate.2
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.webkit.WebChromeClient
            public boolean onShowFileChooser(WebView webView10, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                ValueCallback valueCallback2 = MainActivity.this.fileCallback;
                if (valueCallback2 != null) {
                    valueCallback2.onReceiveValue(null);
                }
                MainActivity.this.fileCallback = valueCallback;
                MainActivity.this.filePickerLauncher.a("*/*");
                return true;
            }
        });
        getOnBackPressedDispatcher().a(this, new AnonymousClass3());
        requestNotifIfNeeded();
        scheduleBackgroundWatcher();
        fetchStatusAndLoad();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.fragment.app.i, android.app.Activity
    public void onPause() {
        super.onPause();
        this.pausedAtMs = System.currentTimeMillis();
        CookieManager.getInstance().flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.fragment.app.i, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.pausedAtMs > 0) {
            long jCurrentTimeMillis = (System.currentTimeMillis() - this.pausedAtMs) / 1000;
            this.pausedAtMs = 0L;
            if (this.showingOfflineFallback && jCurrentTimeMillis >= 10) {
                fetchStatusAndLoad();
                return;
            }
            if (this.showingOfflineFallback || jCurrentTimeMillis < 20) {
                return;
            }
            WebView webView = this.webView;
            if (webView == null) {
                z0.i.g("webView");
                throw null;
            }
            webView.evaluateJavascript("window.onAppReturnFromBackground && window.onAppReturnFromBackground(" + jCurrentTimeMillis + ");", null);
        }
    }
}
