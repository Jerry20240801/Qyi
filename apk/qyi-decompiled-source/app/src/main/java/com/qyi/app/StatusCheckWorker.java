package com.qyi.app;

import a.AbstractC0052a;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import g0.AbstractC0143f;
import g0.C0156s;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import n.C0259c;
import n0.AbstractC0275g;
import org.json.JSONObject;
import q.m;
import q.n;
import q.o;
import q.p;
import q.q;
import q.r;
import q.t;
import q.w;
import q.x;

/* loaded from: classes.dex */
public final class StatusCheckWorker extends Worker {
    private static final String CHANNEL_ID = "qyi_updates";
    public static final Companion Companion = new Companion(null);
    private static final String PREFS = "qyi_status_prefs";

    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final void saveSnapshot(Context context, boolean z2, int i2, String str) {
            z0.i.e(context, "ctx");
            z0.i.e(str, "notice");
            context.getSharedPreferences(StatusCheckWorker.PREFS, 0).edit().putBoolean("was_open", z2).putInt("last_code", i2).putString("last_notice", str).apply();
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.qyi.app.StatusCheckWorker.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(z0.f fVar) {
            this();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusCheckWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        z0.i.e(context, "appContext");
        z0.i.e(workerParameters, "params");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void notifyUser(int i2, String str, String str2) {
        Bundle bundle;
        String str3 = str;
        String str4 = str2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 33 || AbstractC0143f.i(getApplicationContext(), "android.permission.POST_NOTIFICATIONS") == 0) {
            Object systemService = getApplicationContext().getSystemService("notification");
            z0.i.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            if (i3 >= 26) {
                B.d.e();
                notificationManager.createNotificationChannel(B.d.b());
            }
            Intent intent = new Intent(getApplicationContext(), (Class<?>) MainActivity.class);
            intent.setFlags(335544320);
            PendingIntent activity = PendingIntent.getActivity(getApplicationContext(), i2, intent, 201326592);
            Context applicationContext = getApplicationContext();
            q.l lVar = new q.l();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            lVar.f2758a = new ArrayList();
            Notification notification = new Notification();
            notification.when = System.currentTimeMillis();
            notification.audioStreamType = -1;
            ArrayList arrayList3 = new ArrayList();
            lVar.f2764g = true;
            notification.icon = R.drawable.ic_qyi_logo;
            CharSequence charSequenceSubSequence = str3;
            if (str3 != null) {
                charSequenceSubSequence = str3;
                if (str.length() > 5120) {
                    charSequenceSubSequence = str3.subSequence(0, 5120);
                }
            }
            lVar.f2759b = charSequenceSubSequence;
            lVar.f2760c = (str4 != null && str2.length() > 5120) ? str4.subSequence(0, 5120) : str4;
            C0156s c0156s = new C0156s();
            CharSequence charSequenceSubSequence2 = str4;
            if (str4 != null) {
                charSequenceSubSequence2 = str4;
                if (str2.length() > 5120) {
                    charSequenceSubSequence2 = str4.subSequence(0, 5120);
                }
            }
            c0156s.f1943b = charSequenceSubSequence2;
            lVar.a(c0156s);
            lVar.f2761d = activity;
            notification.flags |= 16;
            new ArrayList();
            Bundle bundle2 = new Bundle();
            Notification.Builder builderA = i3 >= 26 ? q.a(applicationContext, CHANNEL_ID) : new Notification.Builder(applicationContext);
            builderA.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(lVar.f2759b).setContentText(lVar.f2760c).setContentInfo(null).setContentIntent(lVar.f2761d).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
            o.b(builderA, null);
            builderA.setSubText(null).setUsesChronometer(false).setPriority(0);
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                I0.a.d(it.next());
                throw null;
            }
            Bundle bundle3 = lVar.f2763f;
            if (bundle3 != null) {
                bundle2.putAll(bundle3);
            }
            builderA.setShowWhen(true);
            m.i(builderA, false);
            m.g(builderA, null);
            m.j(builderA, null);
            m.h(builderA, false);
            n.b(builderA, null);
            n.c(builderA, 0);
            n.f(builderA, 0);
            n.d(builderA, null);
            n.e(builderA, notification.sound, notification.audioAttributes);
            if (i3 < 28) {
                ArrayList arrayList4 = new ArrayList(arrayList2.size());
                Iterator it2 = arrayList2.iterator();
                if (it2.hasNext()) {
                    I0.a.d(it2.next());
                    throw null;
                }
                C0259c c0259c = new C0259c(arrayList3.size() + arrayList4.size());
                c0259c.addAll(arrayList4);
                c0259c.addAll(arrayList3);
                arrayList3 = new ArrayList(c0259c);
            }
            if (!arrayList3.isEmpty()) {
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    n.a(builderA, (String) it3.next());
                }
            }
            ArrayList arrayList5 = lVar.f2758a;
            if (arrayList5.size() > 0) {
                if (lVar.f2763f == null) {
                    lVar.f2763f = new Bundle();
                }
                Bundle bundle4 = lVar.f2763f.getBundle("android.car.EXTENSIONS");
                if (bundle4 == null) {
                    bundle4 = new Bundle();
                }
                Bundle bundle5 = new Bundle(bundle4);
                Bundle bundle6 = new Bundle();
                if (arrayList5.size() > 0) {
                    Integer.toString(0);
                    I0.a.d(arrayList5.get(0));
                    new Bundle();
                    throw null;
                }
                bundle4.putBundle("invisible_actions", bundle6);
                bundle5.putBundle("invisible_actions", bundle6);
                if (lVar.f2763f == null) {
                    lVar.f2763f = new Bundle();
                }
                lVar.f2763f.putBundle("android.car.EXTENSIONS", bundle4);
                bundle2.putBundle("android.car.EXTENSIONS", bundle5);
            }
            int i4 = Build.VERSION.SDK_INT;
            builderA.setExtras(lVar.f2763f);
            p.e(builderA, null);
            if (i4 >= 26) {
                q.b(builderA, 0);
                q.e(builderA, null);
                q.f(builderA, null);
                q.g(builderA, 0L);
                q.d(builderA, 0);
                if (!TextUtils.isEmpty(CHANNEL_ID)) {
                    builderA.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                }
            }
            if (i4 >= 28) {
                Iterator it4 = arrayList2.iterator();
                if (it4.hasNext()) {
                    I0.a.d(it4.next());
                    throw null;
                }
            }
            if (i4 >= 29) {
                r.a(builderA, lVar.f2764g);
                r.b(builderA, null);
            }
            C0156s c0156s2 = lVar.f2762e;
            if (c0156s2 != null) {
                new Notification.BigTextStyle(builderA).setBigContentTitle(null).bigText((CharSequence) c0156s2.f1943b);
            }
            Notification notificationBuild = i4 >= 26 ? builderA.build() : builderA.build();
            if (c0156s2 != null) {
                lVar.f2762e.getClass();
            }
            if (c0156s2 != null && (bundle = notificationBuild.extras) != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", "androidx.core.app.NotificationCompat$BigTextStyle");
            }
            z0.i.d(notificationBuild, "build(...)");
            Context applicationContext2 = getApplicationContext();
            x xVar = new x(applicationContext2);
            Bundle bundle7 = notificationBuild.extras;
            if (bundle7 == null || !bundle7.getBoolean("android.support.useSideChannel")) {
                xVar.f2785a.notify(null, i2, notificationBuild);
                return;
            }
            t tVar = new t(applicationContext2.getPackageName(), i2, notificationBuild);
            synchronized (x.f2783e) {
                try {
                    if (x.f2784f == null) {
                        x.f2784f = new w(applicationContext2.getApplicationContext());
                    }
                    x.f2784f.f2777b.obtainMessage(0, tVar).sendToTarget();
                } catch (Throwable th) {
                    throw th;
                }
            }
            xVar.f2785a.cancel(null, i2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final HttpURLConnection openHttpsWithRedirects(String str) throws IOException {
        for (int i2 = 0; i2 < 6; i2++) {
            URL url = new URL(str);
            if (!F0.l.E(url.getProtocol(), "https")) {
                throw new SecurityException("Non-HTTPS redirect blocked");
            }
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            z0.i.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setConnectTimeout(6000);
            httpURLConnection.setReadTimeout(6000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setRequestProperty("Cache-Control", "no-cache");
            if (!AbstractC0275g.K(301, 302, 303, 307, 308).contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                return httpURLConnection;
            }
            String headerField = httpURLConnection.getHeaderField("Location");
            httpURLConnection.disconnect();
            if (headerField == null || F0.l.I(headerField)) {
                throw new IllegalStateException("Empty Location");
            }
            str = new URL(url, headerField).toString();
            z0.i.d(str, "toString(...)");
        }
        throw new IllegalStateException("Too many redirects");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.work.Worker
    public androidx.work.q doWork() throws IOException {
        String str;
        try {
            HttpURLConnection httpURLConnectionOpenHttpsWithRedirects = openHttpsWithRedirects(F0.l.Q(BuildConfig.HUB_BASE_URL, '/') + "/status.json?t=" + System.currentTimeMillis());
            if (httpURLConnectionOpenHttpsWithRedirects.getResponseCode() != 200) {
                return new androidx.work.o();
            }
            InputStream inputStream = httpURLConnectionOpenHttpsWithRedirects.getInputStream();
            z0.i.d(inputStream, "getInputStream(...)");
            String strW = AbstractC0052a.w(new BufferedReader(new InputStreamReader(inputStream, F0.a.f171a), 8192));
            httpURLConnectionOpenHttpsWithRedirects.disconnect();
            JSONObject jSONObject = new JSONObject(strW);
            boolean zOptBoolean = jSONObject.optBoolean("is_open", false);
            String strOptString = jSONObject.optString("open_hours", "");
            int iOptInt = jSONObject.optInt("version_code", 11);
            String strOptString2 = jSONObject.optString("latest_version", "");
            String strOptString3 = jSONObject.optString("notice", "");
            SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences(PREFS, 0);
            boolean z2 = sharedPreferences.getBoolean("was_open", false);
            int i2 = sharedPreferences.getInt("last_code", 11);
            if (zOptBoolean && !z2) {
                z0.i.b(strOptString);
                if (strOptString.length() > 0) {
                    str = "当前开放中（" + strOptString + "），点击立即进入对话。";
                } else {
                    str = "主机已开启对话，点击立即进入。";
                }
                notifyUser(1001, "Qyi 已上线开放啦", str);
            }
            if (iOptInt > 11 && iOptInt > i2) {
                z0.i.b(strOptString2);
                String strConcat = strOptString2.length() > 0 ? "Qyi 有新客户端 v".concat(strOptString2) : "Qyi 客户端更新";
                z0.i.b(strOptString3);
                notifyUser(1002, strConcat, strOptString3.length() > 0 ? strOptString3 : "点击打开应用即可一键内更新。");
            }
            Companion companion = Companion;
            Context applicationContext = getApplicationContext();
            z0.i.d(applicationContext, "getApplicationContext(...)");
            z0.i.b(strOptString3);
            companion.saveSnapshot(applicationContext, zOptBoolean, iOptInt, strOptString3);
            return new androidx.work.p(androidx.work.h.f1476c);
        } catch (Exception unused) {
            return new androidx.work.o();
        }
    }
}
