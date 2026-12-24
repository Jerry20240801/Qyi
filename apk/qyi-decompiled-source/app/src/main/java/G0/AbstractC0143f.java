package g0;

import G0.C0029e;
import G0.C0039o;
import G0.C0043t;
import a.AbstractC0052a;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.fragment.app.B;
import androidx.work.C;
import androidx.work.C0085c;
import androidx.work.ThreadFactoryC0084b;
import d0.C0104b;
import i0.AbstractC0179i;
import i0.C0174d;
import i0.C0178h;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import q.x;
import s.C0305f;

/* renamed from: g0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0143f implements F.k {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC0143f() {
        new ConcurrentHashMap();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int B(int i2) {
        I0.a.c("state", i2);
        int iA = B.a(i2);
        if (iA == 0) {
            return 0;
        }
        if (iA == 1) {
            return 1;
        }
        if (iA == 2) {
            return 2;
        }
        if (iA == 3) {
            return 3;
        }
        if (iA == 4) {
            return 4;
        }
        if (iA == 5) {
            return 5;
        }
        throw new C0039o();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ExecutorService a(boolean z2) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new ThreadFactoryC0084b(z2));
        z0.i.d(executorServiceNewFixedThreadPool, "newFixedThreadPool(\n    …)),\n        factory\n    )");
        return executorServiceNewFixedThreadPool;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(StringBuilder sb, Object obj, y0.l lVar) {
        if (lVar != null) {
            sb.append((CharSequence) lVar.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) String.valueOf(obj));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x001f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v6, types: [y0.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(I0.s sVar, C0104b c0104b, q0.d dVar) {
        I0.q qVar;
        if (dVar instanceof I0.q) {
            qVar = (I0.q) dVar;
            int i2 = qVar.f340g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qVar.f340g = i2 - Integer.MIN_VALUE;
            } else {
                qVar = new I0.q(dVar);
            }
        }
        Object obj = qVar.f339f;
        r0.a aVar = r0.a.f2796b;
        int i3 = qVar.f340g;
        try {
            if (i3 == 0) {
                C.G(obj);
                q0.i iVar = qVar.f2843c;
                z0.i.b(iVar);
                if (iVar.i(C0043t.f252c) != sVar) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context".toString());
                }
                qVar.getClass();
                qVar.f338e = c0104b;
                qVar.f340g = 1;
                C0029e c0029e = new C0029e(1, C.t(qVar));
                c0029e.q();
                ((I0.r) sVar).f(new F0.k(1, c0029e));
                c0104b = c0104b;
                if (c0029e.p() == aVar) {
                    return aVar;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ?? r5 = qVar.f338e;
                C.G(obj);
                c0104b = r5;
            }
            c0104b.invoke();
            return m0.g.f2624a;
        } catch (Throwable th) {
            c0104b.invoke();
            throw th;
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final LinkedHashSet d(byte[] bArr) {
        ObjectInputStream objectInputStream;
        z0.i.e(bArr, "bytes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
            } finally {
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        try {
            int i2 = objectInputStream.readInt();
            for (int i3 = 0; i3 < i2; i3++) {
                Uri uri = Uri.parse(objectInputStream.readUTF());
                boolean z2 = objectInputStream.readBoolean();
                z0.i.d(uri, "uri");
                linkedHashSet.add(new C0085c(uri, z2));
            }
            C.j(objectInputStream, null);
            C.j(byteArrayInputStream, null);
            return linkedHashSet;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void h(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int i(Context context, String str) {
        if (str != null) {
            return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : q.s.a(new x(context).f2785a) ? 0 : -1;
        }
        throw new NullPointerException("permission must be non-null");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String o(String str, String str2) {
        z0.i.e(str, "tableName");
        z0.i.e(str2, "triggerType");
        return "`room_table_modification_trigger_" + str + '_' + str2 + '`';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int p(int i2) {
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 2;
        }
        throw new IllegalArgumentException("Could not convert " + i2 + " to BackoffPolicy");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int q(int i2) {
        if (i2 == 0) {
            return 1;
        }
        int i3 = 2;
        if (i2 != 1) {
            if (i2 == 2) {
                return 3;
            }
            i3 = 4;
            if (i2 != 3) {
                if (i2 == 4) {
                    return 5;
                }
                if (Build.VERSION.SDK_INT >= 30 && i2 == 5) {
                    return 6;
                }
                throw new IllegalArgumentException("Could not convert " + i2 + " to NetworkType");
            }
        }
        return i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int r(int i2) {
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 2;
        }
        throw new IllegalArgumentException("Could not convert " + i2 + " to OutOfQuotaPolicy");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int s(int i2) {
        if (i2 == 0) {
            return 1;
        }
        int i3 = 2;
        if (i2 != 1) {
            if (i2 == 2) {
                return 3;
            }
            i3 = 4;
            if (i2 != 3) {
                if (i2 == 4) {
                    return 5;
                }
                if (i2 == 5) {
                    return 6;
                }
                throw new IllegalArgumentException("Could not convert " + i2 + " to State");
            }
        }
        return i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.Object, java.util.Map] */
    public static final void t(Context context) {
        LinkedHashMap linkedHashMap;
        z0.i.e(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        z0.i.d(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        if (databasePath.exists()) {
            androidx.work.s.d().a(Y.q.f746a, "Migrating WorkDatabase to the no-backup directory");
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            z0.i.d(databasePath2, "context.getDatabasePath(WORK_DATABASE_NAME)");
            File file = new File(Y.a.f692a.a(context), "androidx.work.workdb");
            String[] strArr = Y.q.f747b;
            int iC = n0.r.C(strArr.length);
            if (iC < 16) {
                iC = 16;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iC);
            for (String str : strArr) {
                linkedHashMap2.put(new File(databasePath2.getPath() + str), new File(file.getPath() + str));
            }
            if (linkedHashMap2.isEmpty()) {
                ?? SingletonMap = Collections.singletonMap(databasePath2, file);
                z0.i.d(SingletonMap, "singletonMap(...)");
                linkedHashMap = SingletonMap;
            } else {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap2);
                linkedHashMap3.put(databasePath2, file);
                linkedHashMap = linkedHashMap3;
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        androidx.work.s.d().g(Y.q.f746a, "Over-writing contents of " + file3);
                    }
                    androidx.work.s.d().a(Y.q.f746a, file2.renameTo(file3) ? "Migrated " + file2 + "to " + file3 : "Renaming " + file2 + " to " + file3 + " failed");
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void y(Object[] objArr, int i2, int i3) {
        z0.i.e(objArr, "<this>");
        while (i2 < i3) {
            objArr[i2] = null;
            i2++;
        }
    }

    public abstract void A(boolean z2);

    public abstract boolean e(AbstractC0179i abstractC0179i, C0174d c0174d, C0174d c0174d2);

    public abstract boolean f(AbstractC0179i abstractC0179i, Object obj, Object obj2);

    public abstract boolean g(AbstractC0179i abstractC0179i, C0178h c0178h, C0178h c0178h2);

    public abstract Typeface j(Context context, C0305f c0305f, Resources resources, int i2);

    public abstract Typeface k(Context context, x.h[] hVarArr, int i2);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Typeface l(Context context, InputStream inputStream) {
        File fileQ = AbstractC0052a.q(context);
        if (fileQ == null) {
            return null;
        }
        try {
            if (AbstractC0052a.f(fileQ, inputStream)) {
                return Typeface.createFromFile(fileQ.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileQ.delete();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Typeface m(Context context, Resources resources, int i2, String str, int i3) {
        File fileQ = AbstractC0052a.q(context);
        if (fileQ == null) {
            return null;
        }
        try {
            if (AbstractC0052a.e(fileQ, resources, i2)) {
                return Typeface.createFromFile(fileQ.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileQ.delete();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public x.h n(int i2, x.h[] hVarArr) {
        H.c cVar = new H.c(19);
        int i3 = (i2 & 1) == 0 ? 400 : 700;
        boolean z2 = (i2 & 2) != 0;
        x.h hVar = null;
        int i4 = Integer.MAX_VALUE;
        for (x.h hVar2 : hVarArr) {
            int iAbs = (Math.abs(cVar.e(hVar2) - i3) * 2) + (cVar.g(hVar2) == z2 ? 0 : 1);
            if (hVar == null || i4 > iAbs) {
                hVar = hVar2;
                i4 = iAbs;
            }
        }
        return hVar;
    }

    public abstract void u(Throwable th);

    public abstract void v(C0146i c0146i);

    public abstract void w(C0178h c0178h, C0178h c0178h2);

    public abstract void x(C0178h c0178h, Thread thread);

    public void z(boolean z2) {
    }
}
