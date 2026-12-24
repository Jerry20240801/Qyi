package com.qyi.app;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.net.Uri;
import android.os.Build;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.work.C;
import com.qyi.app.InAppUpdater;
import g.AbstractActivityC0133k;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import n0.AbstractC0273e;
import n0.AbstractC0274f;
import n0.AbstractC0275g;
import z0.m;

/* loaded from: classes.dex */
public final class InAppUpdater {
    private final AbstractActivityC0133k activity;
    private final AtomicBoolean isCancelled;
    private final AtomicBoolean isDownloading;
    private File pendingApkFile;
    private AlertDialog progressDialog;
    private final androidx.activity.result.c unknownSourceLauncher;

    /* renamed from: com.qyi.app.InAppUpdater$cleanupOldApks$1, reason: invalid class name */
    public static final class AnonymousClass1 extends z0.j implements y0.a {
        public AnonymousClass1() {
            super(0);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // y0.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m0invoke();
            return m0.g.f2624a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Possible override for method y0.a.invoke()Ljava/lang/Object; */
        /* renamed from: invoke, reason: collision with other method in class */
        public final void m0invoke() {
            File[] fileArrListFiles;
            try {
                File file = new File(InAppUpdater.this.activity.getCacheDir(), "updates");
                if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                    for (File file2 : fileArrListFiles) {
                        file2.delete();
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: com.qyi.app.InAppUpdater$sha256Hex$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00981 extends z0.j implements y0.l {
        public static final C00981 INSTANCE = new C00981();

        public C00981() {
            super(1);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final CharSequence invoke(byte b2) {
            return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b2)}, 1));
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // y0.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).byteValue());
        }
    }

    /* renamed from: com.qyi.app.InAppUpdater$startDownloadAndInstall$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00991 extends z0.j implements y0.a {
        final /* synthetic */ String $apkUrl;
        final /* synthetic */ TextView $detailTv;
        final /* synthetic */ AlertDialog $dialog;
        final /* synthetic */ String $expectedSha256;
        final /* synthetic */ String $notice;
        final /* synthetic */ ProgressBar $progressBar;
        final /* synthetic */ TextView $statusTv;
        final /* synthetic */ String $version;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00991(String str, String str2, ProgressBar progressBar, TextView textView, TextView textView2, AlertDialog alertDialog, String str3, String str4) {
            super(0);
            this.$apkUrl = str;
            this.$expectedSha256 = str2;
            this.$progressBar = progressBar;
            this.$statusTv = textView;
            this.$detailTv = textView2;
            this.$dialog = alertDialog;
            this.$version = str3;
            this.$notice = str4;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$3$lambda$2$lambda$1(long j2, m mVar, ProgressBar progressBar, TextView textView, TextView textView2, double d2, String str) {
            z0.i.e(mVar, "$downloaded");
            z0.i.e(progressBar, "$progressBar");
            z0.i.e(textView, "$statusTv");
            z0.i.e(textView2, "$detailTv");
            z0.i.e(str, "$speedStr");
            if (j2 <= 0) {
                progressBar.setIndeterminate(true);
                textView.setText("正在下载安装包…");
                textView2.setText(String.format(Locale.US, "已下载 %.2f MB  ·  %s", Arrays.copyOf(new Object[]{Double.valueOf(d2), str}, 2)));
                return;
            }
            int iK = C.k((int) ((mVar.f2929b * 100) / j2), 100);
            progressBar.setIndeterminate(false);
            progressBar.setProgress(iK);
            textView.setText("正在下载安装包… " + iK + "%");
            textView2.setText(String.format(Locale.US, "%.2f MB / %.2f MB  ·  %s", Arrays.copyOf(new Object[]{Double.valueOf(d2), Double.valueOf(((double) j2) / 1048576.0d), str}, 3)));
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$4(AlertDialog alertDialog, boolean z2, InAppUpdater inAppUpdater, String str, File file) {
            z0.i.e(inAppUpdater, "this$0");
            z0.i.e(str, "$apkUrl");
            z0.i.e(file, "$finalFile");
            alertDialog.dismiss();
            if (z2) {
                inAppUpdater.showSignatureMigrationDialog(str);
            } else {
                inAppUpdater.installApkOrRequestPermission(file);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$5(AlertDialog alertDialog, InAppUpdater inAppUpdater) {
            z0.i.e(inAppUpdater, "this$0");
            alertDialog.dismiss();
            Toast.makeText(inAppUpdater.activity, "已取消更新下载", 0).show();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$8(AlertDialog alertDialog, InAppUpdater inAppUpdater, String str, String str2, String str3, String str4, String str5) {
            z0.i.e(inAppUpdater, "this$0");
            z0.i.e(str, "$reason");
            z0.i.e(str2, "$version");
            z0.i.e(str3, "$apkUrl");
            z0.i.e(str4, "$notice");
            z0.i.e(str5, "$expectedSha256");
            alertDialog.dismiss();
            if (inAppUpdater.activity.isFinishing() || inAppUpdater.activity.isDestroyed()) {
                return;
            }
            new AlertDialog.Builder(inAppUpdater.activity).setTitle("更新下载失败").setMessage("原因：" + str + "\n\n你可以点击重试，或改用系统浏览器下载。").setPositiveButton("重试下载", new f(inAppUpdater, str2, str3, str4, str5, 0)).setNeutralButton("浏览器下载", new g(inAppUpdater, str3, 0)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$8$lambda$6(InAppUpdater inAppUpdater, String str, String str2, String str3, String str4, DialogInterface dialogInterface, int i2) {
            z0.i.e(inAppUpdater, "this$0");
            z0.i.e(str, "$version");
            z0.i.e(str2, "$apkUrl");
            z0.i.e(str3, "$notice");
            z0.i.e(str4, "$expectedSha256");
            inAppUpdater.startDownloadAndInstall(str, str2, str3, str4);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$8$lambda$7(InAppUpdater inAppUpdater, String str, DialogInterface dialogInterface, int i2) {
            z0.i.e(inAppUpdater, "this$0");
            z0.i.e(str, "$apkUrl");
            try {
                inAppUpdater.activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            } catch (Exception unused) {
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // y0.a
        public /* bridge */ /* synthetic */ Object invoke() throws NoSuchAlgorithmException, IOException {
            m1invoke();
            return m0.g.f2624a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Possible override for method y0.a.invoke()Ljava/lang/Object; */
        /* JADX WARN: Removed duplicated region for block: B:111:0x0285  */
        /* renamed from: invoke, reason: collision with other method in class */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m1invoke() throws NoSuchAlgorithmException, IOException {
            String message;
            BufferedInputStream bufferedInputStream;
            Throwable th;
            FileOutputStream fileOutputStream;
            Throwable th2;
            byte[] bArr;
            long j2;
            final double d2;
            final TextView textView;
            long j3;
            final long j4;
            InAppUpdater inAppUpdater;
            long j5;
            final String str;
            C00991 c00991 = this;
            File file = new File(InAppUpdater.this.activity.getCacheDir(), "updates");
            file.mkdirs();
            File file2 = new File(file, "Qyi-update.apk.tmp");
            final File file3 = new File(file, "Qyi-update.apk");
            try {
                if (file2.exists()) {
                    file2.delete();
                }
                if (file3.exists()) {
                    file3.delete();
                }
                HttpURLConnection httpURLConnectionOpenConnectionWithRedirects = InAppUpdater.this.openConnectionWithRedirects(c00991.$apkUrl);
                int responseCode = httpURLConnectionOpenConnectionWithRedirects.getResponseCode();
                if (200 > responseCode || responseCode >= 300) {
                    httpURLConnectionOpenConnectionWithRedirects.disconnect();
                    throw new IllegalStateException("服务器返回状态码 HTTP " + responseCode);
                }
                long contentLengthLong = httpURLConnectionOpenConnectionWithRedirects.getContentLengthLong();
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                long jCurrentTimeMillis = System.currentTimeMillis();
                final m mVar = new m();
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(httpURLConnectionOpenConnectionWithRedirects.getInputStream(), 16384);
                InAppUpdater inAppUpdater2 = InAppUpdater.this;
                ProgressBar progressBar = c00991.$progressBar;
                TextView textView2 = c00991.$statusTv;
                final TextView textView3 = c00991.$detailTv;
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                    TextView textView4 = textView2;
                    try {
                        bArr = new byte[16384];
                        j2 = 0;
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = fileOutputStream2;
                        bufferedInputStream = bufferedInputStream2;
                    }
                    while (!inAppUpdater2.isCancelled.get()) {
                        final ProgressBar progressBar2 = progressBar;
                        int i2 = bufferedInputStream2.read(bArr);
                        BufferedInputStream bufferedInputStream3 = bufferedInputStream2;
                        if (i2 == -1) {
                            MessageDigest messageDigest2 = messageDigest;
                            fileOutputStream = fileOutputStream2;
                            bufferedInputStream = bufferedInputStream3;
                            fileOutputStream.flush();
                            try {
                                C.j(fileOutputStream, null);
                                try {
                                    C.j(bufferedInputStream, null);
                                    httpURLConnectionOpenConnectionWithRedirects.disconnect();
                                    if (file2.length() < 102400) {
                                        throw new IllegalStateException("安装包体积异常（仅 " + file2.length() + " 字节）");
                                    }
                                    String string = F0.l.P(this.$expectedSha256).toString();
                                    Locale locale = Locale.US;
                                    z0.i.d(locale, "US");
                                    String lowerCase = string.toLowerCase(locale);
                                    z0.i.d(lowerCase, "toLowerCase(...)");
                                    if (lowerCase.length() == 64) {
                                        byte[] bArrDigest = messageDigest2.digest();
                                        z0.i.d(bArrDigest, "digest(...)");
                                        if (!AbstractC0273e.B(bArrDigest, InAppUpdater$startDownloadAndInstall$1$actualHex$1.INSTANCE).equals(lowerCase)) {
                                            throw new SecurityException("安装包 SHA-256 校验未通过，可能网络缓存未刷新，请稍后重试");
                                        }
                                    }
                                    if (!file2.renameTo(file3)) {
                                        w0.c.C(file2, file3);
                                        file2.delete();
                                    }
                                    final boolean zHasSignatureConflict = InAppUpdater.this.hasSignatureConflict(file3);
                                    InAppUpdater.this.isDownloading.set(false);
                                    AbstractActivityC0133k abstractActivityC0133k = InAppUpdater.this.activity;
                                    final AlertDialog alertDialog = this.$dialog;
                                    final InAppUpdater inAppUpdater3 = InAppUpdater.this;
                                    final String str2 = this.$apkUrl;
                                    abstractActivityC0133k.runOnUiThread(new Runnable() { // from class: com.qyi.app.c
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            InAppUpdater.C00991.invoke$lambda$4(alertDialog, zHasSignatureConflict, inAppUpdater3, str2, file3);
                                        }
                                    });
                                    return;
                                } catch (InterruptedException unused) {
                                    c00991 = this;
                                    file2.delete();
                                    InAppUpdater.this.isDownloading.set(false);
                                    AbstractActivityC0133k abstractActivityC0133k2 = InAppUpdater.this.activity;
                                    final AlertDialog alertDialog2 = c00991.$dialog;
                                    final InAppUpdater inAppUpdater4 = InAppUpdater.this;
                                    abstractActivityC0133k2.runOnUiThread(new Runnable() { // from class: com.qyi.app.d
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            InAppUpdater.C00991.invoke$lambda$5(alertDialog2, inAppUpdater4);
                                        }
                                    });
                                } catch (Exception e2) {
                                    e = e2;
                                    c00991 = this;
                                    file2.delete();
                                    InAppUpdater.this.isDownloading.set(false);
                                    message = e.getMessage();
                                    if (message == null) {
                                    }
                                    InAppUpdater.this.activity.runOnUiThread(new e(c00991.$dialog, InAppUpdater.this, message, c00991.$version, c00991.$apkUrl, c00991.$notice, c00991.$expectedSha256, 0));
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                c00991 = this;
                                th = th;
                                try {
                                    throw th;
                                } catch (Throwable th5) {
                                    C.j(bufferedInputStream, th);
                                    throw th5;
                                }
                            }
                        }
                        try {
                            fileOutputStream2.write(bArr, 0, i2);
                            messageDigest.update(bArr, 0, i2);
                            byte[] bArr2 = bArr;
                            FileOutputStream fileOutputStream3 = fileOutputStream2;
                            try {
                                MessageDigest messageDigest3 = messageDigest;
                                mVar.f2929b += i2;
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                try {
                                    if (jCurrentTimeMillis2 - j2 < 120) {
                                        if (contentLengthLong > 0) {
                                            try {
                                                if (mVar.f2929b >= contentLengthLong) {
                                                }
                                            } catch (Throwable th6) {
                                                c00991 = this;
                                                th2 = th6;
                                                fileOutputStream = fileOutputStream3;
                                                bufferedInputStream = bufferedInputStream3;
                                            }
                                        }
                                        c00991 = this;
                                        fileOutputStream2 = fileOutputStream3;
                                        progressBar = progressBar2;
                                        bufferedInputStream2 = bufferedInputStream3;
                                        bArr = bArr2;
                                        messageDigest = messageDigest3;
                                    }
                                    inAppUpdater2.activity.runOnUiThread(new Runnable() { // from class: com.qyi.app.b
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            InAppUpdater.C00991.invoke$lambda$3$lambda$2$lambda$1(j4, mVar, progressBar2, textView, textView3, d2, str);
                                        }
                                    });
                                    c00991 = this;
                                    bufferedInputStream2 = bufferedInputStream;
                                    fileOutputStream2 = fileOutputStream;
                                    inAppUpdater2 = inAppUpdater;
                                    textView4 = textView;
                                    messageDigest = messageDigest3;
                                    j2 = jCurrentTimeMillis2;
                                    bArr = bArr2;
                                    progressBar = progressBar2;
                                    jCurrentTimeMillis = j3;
                                    contentLengthLong = j5;
                                } catch (Throwable th7) {
                                    th = th7;
                                }
                                long j6 = jCurrentTimeMillis2 - jCurrentTimeMillis;
                                if (j6 < 1) {
                                    j6 = 1;
                                }
                                double d3 = (mVar.f2929b / 1024.0d) / (j6 / 1000.0d);
                                d2 = mVar.f2929b / 1048576.0d;
                                textView = textView4;
                                j3 = jCurrentTimeMillis;
                                j4 = contentLengthLong;
                                inAppUpdater = inAppUpdater2;
                                j5 = contentLengthLong;
                                fileOutputStream = fileOutputStream3;
                                bufferedInputStream = bufferedInputStream3;
                                str = d3 >= 1024.0d ? String.format(Locale.US, "%.1f MB/s", Arrays.copyOf(new Object[]{Double.valueOf(d3 / 1024.0d)}, 1)) : String.format(Locale.US, "%.0f KB/s", Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                            } catch (Throwable th8) {
                                th = th8;
                                fileOutputStream = fileOutputStream3;
                                bufferedInputStream = bufferedInputStream3;
                                c00991 = this;
                                th2 = th;
                                throw th2;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            fileOutputStream = fileOutputStream2;
                        }
                        th = th7;
                        c00991 = this;
                        th2 = th;
                        try {
                            throw th2;
                        } catch (Throwable th10) {
                            try {
                                C.j(fileOutputStream, th2);
                                throw th10;
                            } catch (Throwable th11) {
                                th = th11;
                                th = th;
                                throw th;
                            }
                        }
                    }
                    fileOutputStream = fileOutputStream2;
                    bufferedInputStream = bufferedInputStream2;
                    try {
                        httpURLConnectionOpenConnectionWithRedirects.disconnect();
                        throw new InterruptedException("CANCELLED");
                    } catch (Throwable th12) {
                        th = th12;
                    }
                } catch (Throwable th13) {
                    th = th13;
                    bufferedInputStream = bufferedInputStream2;
                }
            } catch (InterruptedException unused2) {
                file2.delete();
                InAppUpdater.this.isDownloading.set(false);
                AbstractActivityC0133k abstractActivityC0133k22 = InAppUpdater.this.activity;
                final AlertDialog alertDialog22 = c00991.$dialog;
                final InAppUpdater inAppUpdater42 = InAppUpdater.this;
                abstractActivityC0133k22.runOnUiThread(new Runnable() { // from class: com.qyi.app.d
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        InAppUpdater.C00991.invoke$lambda$5(alertDialog22, inAppUpdater42);
                    }
                });
            } catch (Exception e3) {
                e = e3;
                file2.delete();
                InAppUpdater.this.isDownloading.set(false);
                message = e.getMessage();
                if (message == null) {
                    message = "网络连接中断";
                }
                InAppUpdater.this.activity.runOnUiThread(new e(c00991.$dialog, InAppUpdater.this, message, c00991.$version, c00991.$apkUrl, c00991.$notice, c00991.$expectedSha256, 0));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public InAppUpdater(AbstractActivityC0133k abstractActivityC0133k, androidx.activity.result.c cVar) {
        z0.i.e(abstractActivityC0133k, "activity");
        z0.i.e(cVar, "unknownSourceLauncher");
        this.activity = abstractActivityC0133k;
        this.unknownSourceLauncher = cVar;
        this.isDownloading = new AtomicBoolean(false);
        this.isCancelled = new AtomicBoolean(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasSignatureConflict(File file) throws PackageManager.NameNotFoundException {
        Signature[] signatureArr;
        Signature[] signatureArr2;
        Set setP;
        Set setP2;
        try {
            PackageManager packageManager = this.activity.getPackageManager();
            if (Build.VERSION.SDK_INT >= 28) {
                PackageInfo packageInfo = packageManager.getPackageInfo(this.activity.getPackageName(), 134217728);
                PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(file.getAbsolutePath(), 134217728);
                if (packageArchiveInfo == null) {
                    return false;
                }
                SigningInfo signingInfo = packageInfo.signingInfo;
                Signature[] apkContentsSigners = signingInfo != null ? signingInfo.getApkContentsSigners() : null;
                if (apkContentsSigners == null) {
                    return false;
                }
                SigningInfo signingInfo2 = packageArchiveInfo.signingInfo;
                Signature[] apkContentsSigners2 = signingInfo2 != null ? signingInfo2.getApkContentsSigners() : null;
                if (apkContentsSigners2 == null) {
                    return false;
                }
                ArrayList arrayList = new ArrayList(apkContentsSigners.length);
                for (Signature signature : apkContentsSigners) {
                    byte[] byteArray = signature.toByteArray();
                    z0.i.d(byteArray, "toByteArray(...)");
                    arrayList.add(sha256Hex(byteArray));
                }
                setP2 = AbstractC0274f.P(arrayList);
                ArrayList arrayList2 = new ArrayList(apkContentsSigners2.length);
                for (Signature signature2 : apkContentsSigners2) {
                    byte[] byteArray2 = signature2.toByteArray();
                    z0.i.d(byteArray2, "toByteArray(...)");
                    arrayList2.add(sha256Hex(byteArray2));
                }
                setP = AbstractC0274f.P(arrayList2);
            } else {
                PackageInfo packageInfo2 = packageManager.getPackageInfo(this.activity.getPackageName(), 64);
                PackageInfo packageArchiveInfo2 = packageManager.getPackageArchiveInfo(file.getAbsolutePath(), 64);
                if (packageArchiveInfo2 == null || (signatureArr = packageInfo2.signatures) == null || (signatureArr2 = packageArchiveInfo2.signatures) == null) {
                    return false;
                }
                ArrayList arrayList3 = new ArrayList(signatureArr.length);
                for (Signature signature3 : signatureArr) {
                    byte[] byteArray3 = signature3.toByteArray();
                    z0.i.d(byteArray3, "toByteArray(...)");
                    arrayList3.add(sha256Hex(byteArray3));
                }
                Set setP3 = AbstractC0274f.P(arrayList3);
                ArrayList arrayList4 = new ArrayList(signatureArr2.length);
                for (Signature signature4 : signatureArr2) {
                    byte[] byteArray4 = signature4.toByteArray();
                    z0.i.d(byteArray4, "toByteArray(...)");
                    arrayList4.add(sha256Hex(byteArray4));
                }
                setP = AbstractC0274f.P(arrayList4);
                setP2 = setP3;
            }
            if ((!setP2.isEmpty()) && (!setP.isEmpty())) {
                return !setP2.equals(setP);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final void installApkOrRequestPermission(File file) {
        if (Build.VERSION.SDK_INT < 26 || this.activity.getPackageManager().canRequestPackageInstalls()) {
            launchSystemInstaller(file);
        } else {
            this.pendingApkFile = file;
            new AlertDialog.Builder(this.activity).setTitle("需要开启应用内安装权限").setMessage("新版本安装包已下载并校验完成！\n\n请在接下来的系统页面中开启「允许来自此来源的应用」，开启后返回 Qyi 即可自动继续安装。").setCancelable(false).setPositiveButton("前往开启", new a(this, 1)).setNegativeButton("取消", new a(this, 2)).show();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void installApkOrRequestPermission$lambda$13(InAppUpdater inAppUpdater, DialogInterface dialogInterface, int i2) {
        z0.i.e(inAppUpdater, "this$0");
        inAppUpdater.unknownSourceLauncher.a(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + inAppUpdater.activity.getPackageName())));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void installApkOrRequestPermission$lambda$14(InAppUpdater inAppUpdater, DialogInterface dialogInterface, int i2) {
        z0.i.e(inAppUpdater, "this$0");
        inAppUpdater.pendingApkFile = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void launchSystemInstaller(File file) {
        try {
            AbstractActivityC0133k abstractActivityC0133k = this.activity;
            Uri uriD = FileProvider.d(abstractActivityC0133k, abstractActivityC0133k.getPackageName() + ".fileprovider", file);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uriD, "application/vnd.android.package-archive");
            intent.addFlags(268435456);
            intent.addFlags(1);
            this.activity.startActivity(intent);
        } catch (Exception e2) {
            Toast.makeText(this.activity, "无法拉起系统安装器：" + e2.getMessage(), 1).show();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final HttpURLConnection openConnectionWithRedirects(String str) throws IOException {
        for (int i2 = 0; i2 < 8; i2++) {
            URL url = new URL(str);
            if (!F0.l.E(url.getProtocol(), "https")) {
                throw new SecurityException("拒绝非 HTTPS 明文下载连接");
            }
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            z0.i.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setConnectTimeout(12000);
            httpURLConnection.setReadTimeout(20000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setRequestProperty("User-Agent", "QyiAndroid/1.1.5-レイム");
            httpURLConnection.setRequestProperty("Accept", "*/*");
            if (!AbstractC0275g.K(301, 302, 303, 307, 308).contains(Integer.valueOf(httpURLConnection.getResponseCode()))) {
                return httpURLConnection;
            }
            String headerField = httpURLConnection.getHeaderField("Location");
            httpURLConnection.disconnect();
            if (headerField == null || F0.l.I(headerField)) {
                throw new IllegalStateException("重定向地址为空");
            }
            str = new URL(url, headerField).toString();
            z0.i.d(str, "toString(...)");
        }
        throw new IllegalStateException("重定向次数过多");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String sha256Hex(byte[] bArr) {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
        z0.i.d(bArrDigest, "digest(...)");
        return AbstractC0273e.B(bArrDigest, C00981.INSTANCE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final void showSignatureMigrationDialog(String str) {
        if (this.activity.isFinishing() || this.activity.isDestroyed()) {
            return;
        }
        new AlertDialog.Builder(this.activity).setTitle("需先卸载旧版完成安全证书升级").setMessage("检测到当前安装的是旧证书版本，而新版本已启用全新的私有隔离安全签名。\n\n受 Android 系统安全限制，请先用浏览器下载新版安装包、卸载桌面旧版 Qyi 后再安装（仅此一次，云端账号存档完全保留，此后均可应用内直接覆盖更新）。").setPositiveButton("去官网下载新版", new g(this, str, 1)).setNegativeButton("知道了", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSignatureMigrationDialog$lambda$11(InAppUpdater inAppUpdater, String str, DialogInterface dialogInterface, int i2) {
        z0.i.e(inAppUpdater, "this$0");
        z0.i.e(str, "$apkUrl");
        try {
            inAppUpdater.activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception unused) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void showUpdatePrompt$default(InAppUpdater inAppUpdater, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str4 = "";
        }
        inAppUpdater.showUpdatePrompt(str, str2, str3, str4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void showUpdatePrompt$lambda$1(InAppUpdater inAppUpdater, String str, String str2, String str3, String str4, DialogInterface dialogInterface, int i2) {
        z0.i.e(inAppUpdater, "this$0");
        z0.i.e(str, "$version");
        z0.i.e(str2, "$apkUrl");
        z0.i.e(str3, "$notice");
        z0.i.e(str4, "$expectedSha256");
        inAppUpdater.startDownloadAndInstall(str, str2, str3, str4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void startDownloadAndInstall$default(InAppUpdater inAppUpdater, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str3 = "";
        }
        if ((i2 & 8) != 0) {
            str4 = "";
        }
        inAppUpdater.startDownloadAndInstall(str, str2, str3, str4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public static final void startDownloadAndInstall$lambda$6(InAppUpdater inAppUpdater, DialogInterface dialogInterface, int i2) {
        z0.i.e(inAppUpdater, "this$0");
        inAppUpdater.isCancelled.set(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void cleanupOldApks() {
        new p0.a(new AnonymousClass1()).start();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onUnknownSourcePermissionResult() {
        File file = this.pendingApkFile;
        if (file == null) {
            return;
        }
        if (!file.exists()) {
            this.pendingApkFile = null;
        } else if (Build.VERSION.SDK_INT >= 26 && !this.activity.getPackageManager().canRequestPackageInstalls()) {
            Toast.makeText(this.activity, "未开启安装权限，无法自动安装更新", 1).show();
        } else {
            this.pendingApkFile = null;
            launchSystemInstaller(file);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void showUpdatePrompt(String str, String str2, String str3, String str4) {
        z0.i.e(str, "version");
        z0.i.e(str2, "apkUrl");
        z0.i.e(str3, "notice");
        z0.i.e(str4, "expectedSha256");
        if (this.activity.isFinishing() || this.activity.isDestroyed()) {
            return;
        }
        String strConcat = F0.l.M(str, "v", true) ? str : "v".concat(str);
        StringBuilder sb = new StringBuilder();
        sb.append(true ^ F0.l.I(str3) ? F0.l.P(str3).toString() : "已有新版 Qyi 客户端可供更新。");
        sb.append("\n\n当前客户端：v1.1.5-レイム");
        sb.append("\n最新客户端：" + strConcat);
        String string = sb.toString();
        z0.i.d(string, "toString(...)");
        new AlertDialog.Builder(this.activity).setTitle("发现 Qyi 客户端更新 " + strConcat).setMessage(string).setPositiveButton("应用内立即更新", new f(this, str, str2, str3, str4, 1)).setNegativeButton("稍后", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void startDownloadAndInstall(String str, String str2, String str3, String str4) {
        z0.i.e(str, "version");
        z0.i.e(str2, "apkUrl");
        z0.i.e(str3, "notice");
        z0.i.e(str4, "expectedSha256");
        if (!this.isDownloading.compareAndSet(false, true)) {
            Toast.makeText(this.activity, "正在下载更新包，请稍候…", 0).show();
            return;
        }
        this.isCancelled.set(false);
        InAppUpdater$startDownloadAndInstall$dp$1 inAppUpdater$startDownloadAndInstall$dp$1 = new InAppUpdater$startDownloadAndInstall$dp$1(this);
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(((Number) inAppUpdater$startDownloadAndInstall$dp$1.invoke((Object) 24)).intValue(), ((Number) inAppUpdater$startDownloadAndInstall$dp$1.invoke((Object) 16)).intValue(), ((Number) inAppUpdater$startDownloadAndInstall$dp$1.invoke((Object) 24)).intValue(), ((Number) inAppUpdater$startDownloadAndInstall$dp$1.invoke((Object) 8)).intValue());
        TextView textView = new TextView(this.activity);
        textView.setText("正在连接更新服务器…");
        textView.setTextSize(14.0f);
        textView.setPadding(0, 0, 0, ((Number) inAppUpdater$startDownloadAndInstall$dp$1.invoke((Object) 12)).intValue());
        ProgressBar progressBar = new ProgressBar(this.activity, null, android.R.attr.progressBarStyleHorizontal);
        progressBar.setIndeterminate(true);
        progressBar.setMax(100);
        progressBar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        TextView textView2 = new TextView(this.activity);
        textView2.setText("准备下载");
        textView2.setTextSize(12.0f);
        textView2.setGravity(8388613);
        textView2.setPadding(0, ((Number) inAppUpdater$startDownloadAndInstall$dp$1.invoke((Object) 8)).intValue(), 0, 0);
        linearLayout.addView(textView);
        linearLayout.addView(progressBar);
        linearLayout.addView(textView2);
        String strConcat = F0.l.I(str) ^ true ? F0.l.M(str, "v", true) ? str : "v".concat(str) : "最新版";
        AlertDialog alertDialog = this.progressDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this.activity).setTitle("正在更新 Qyi " + strConcat).setView(linearLayout).setCancelable(false).setNegativeButton("取消下载", new a(this, 0)).create();
        this.progressDialog = alertDialogCreate;
        alertDialogCreate.show();
        new p0.a(new C00991(str2, str4, progressBar, textView, textView2, alertDialogCreate, str, str3)).start();
    }
}
