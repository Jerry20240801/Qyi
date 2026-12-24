package androidx.work;

import A.d0;
import G0.AbstractC0042s;
import G0.AbstractC0046w;
import G0.C0037m;
import G0.K;
import G0.L;
import a.AbstractC0052a;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.graphics.Paint;
import android.os.Build;
import android.os.Trace;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.ActionMode;
import android.view.View;
import android.widget.TextView;
import androidx.work.impl.WorkDatabase;
import g0.AbstractC0143f;
import g0.C0147j;
import g0.C0153p;
import g0.C0154q;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import k.f1;
import k.h1;
import n0.AbstractC0275g;
import n0.C0271c;
import x.C0315c;
import y.C0317b;

/* loaded from: classes.dex */
public abstract class C implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public static long f1428a;

    /* renamed from: b, reason: collision with root package name */
    public static Method f1429b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static H.b A(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j2;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i2 = byteBufferDuplicate.getShort() & 65535;
        if (i2 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                j2 = -1;
                break;
            }
            int i4 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j2 = byteBufferDuplicate.getInt() & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i4) {
                break;
            }
            i3++;
        }
        if (j2 != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j2 - byteBufferDuplicate.position())));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j3 = byteBufferDuplicate.getInt() & 4294967295L;
            for (int i5 = 0; i5 < j3; i5++) {
                int i6 = byteBufferDuplicate.getInt();
                long j4 = byteBufferDuplicate.getInt() & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i6 || 1701669481 == i6) {
                    byteBufferDuplicate.position((int) (j4 + j2));
                    H.b bVar = new H.b();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    bVar.f11d = byteBufferDuplicate;
                    bVar.f8a = iPosition;
                    int i7 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    bVar.f9b = i7;
                    bVar.f10c = ((ByteBuffer) bVar.f11d).getShort(i7);
                    return bVar;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void B(TextView textView, int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            F.q.d(textView, i2);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), i2 + i3, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void C(TextView textView, int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i2 - i3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void D(TextView textView, int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        }
        if (i2 != textView.getPaint().getFontMetricsInt(null)) {
            textView.setLineSpacing(i2 - r0, 1.0f);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void E(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            f1.a(view, charSequence);
            return;
        }
        h1 h1Var = h1.f2432k;
        if (h1Var != null && h1Var.f2434a == view) {
            h1.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new h1(view, charSequence);
            return;
        }
        h1 h1Var2 = h1.f2433l;
        if (h1Var2 != null && h1Var2.f2434a == view) {
            h1Var2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object F(L0.u uVar, L0.u uVar2, y0.p pVar) throws Throwable {
        Object c0037m;
        Object objL;
        K k2;
        try {
            z0.q.a(2, pVar);
            c0037m = pVar.a(uVar2, uVar);
        } catch (Throwable th) {
            c0037m = new C0037m(th, false);
        }
        r0.a aVar = r0.a.f2796b;
        if (c0037m == aVar || (objL = uVar.L(c0037m)) == AbstractC0046w.f256d) {
            return aVar;
        }
        if (objL instanceof C0037m) {
            throw ((C0037m) objL).f241a;
        }
        L l2 = objL instanceof L ? (L) objL : null;
        return (l2 == null || (k2 = l2.f200a) == null) ? objL : k2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void G(Object obj) {
        if (obj instanceof m0.c) {
            throw ((m0.c) obj).f2619b;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ActionMode.Callback H(ActionMode.Callback callback) {
        return (!(callback instanceof F.s) || Build.VERSION.SDK_INT < 26) ? callback : ((F.s) callback).f165a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ActionMode.Callback I(ActionMode.Callback callback, TextView textView) {
        int i2 = Build.VERSION.SDK_INT;
        return (i2 < 26 || i2 > 27 || (callback instanceof F.s) || callback == null) ? callback : new F.s(callback, textView);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static I0.e d(int i2, int i3, int i4) {
        I0.e pVar;
        if ((i4 & 2) != 0) {
            i3 = 1;
        }
        if (i2 != -2) {
            if (i2 == -1) {
                if (i3 == 1) {
                    return new I0.p(1, 2, null);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
            }
            if (i2 != 0) {
                return i2 != Integer.MAX_VALUE ? i3 == 1 ? new I0.e(i2, null) : new I0.p(i2, i3, null) : new I0.e(Integer.MAX_VALUE, null);
            }
            pVar = i3 == 1 ? new I0.e(0, null) : new I0.p(1, i3, null);
        } else if (i3 == 1) {
            I0.i.f331a.getClass();
            pVar = new I0.e(I0.h.f330b, null);
        } else {
            pVar = new I0.p(1, i3, null);
        }
        return pVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static o0.b e(o0.b bVar) {
        if (bVar.f2713f != null) {
            throw new IllegalStateException();
        }
        bVar.g();
        bVar.f2712e = true;
        return bVar.f2711d > 0 ? bVar : o0.b.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void i(WorkDatabase workDatabase, C0083a c0083a, Y.o oVar) {
        int i2;
        z0.i.e(workDatabase, "workDatabase");
        z0.i.e(c0083a, "configuration");
        z0.i.e(oVar, "continuation");
        ArrayList arrayList = new ArrayList(new C0271c(new Y.o[]{oVar}, true));
        int i3 = 0;
        while (!arrayList.isEmpty()) {
            if (arrayList.isEmpty()) {
                throw new NoSuchElementException("List is empty.");
            }
            List list = ((Y.o) arrayList.remove(AbstractC0275g.J(arrayList))).f741f;
            z0.i.d(list, "current.work");
            if (list.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it = list.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if ((!((D) it.next()).f1434b.f1913j.h.isEmpty()) && (i2 = i2 + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            i3 += i2;
        }
        if (i3 == 0) {
            return;
        }
        C0154q c0154qU = workDatabase.u();
        c0154qU.getClass();
        N.m mVarA = N.m.a("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)", 0);
        WorkDatabase workDatabase2 = c0154qU.f1927a;
        workDatabase2.b();
        Cursor cursorN = workDatabase2.n(mVarA, null);
        try {
            int i4 = cursorN.moveToFirst() ? cursorN.getInt(0) : 0;
            cursorN.close();
            mVarA.b();
            int i5 = i4 + i3;
            int i6 = c0083a.f1455i;
            if (i5 <= i6) {
                return;
            }
            throw new IllegalArgumentException("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: " + i6 + ";\nalready enqueued count: " + i4 + ";\ncurrent enqueue operation count: " + i3 + ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.");
        } catch (Throwable th) {
            cursorN.close();
            mVarA.b();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void j(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                AbstractC0052a.a(th, th2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int k(int i2, int i3) {
        if (i3 >= 0) {
            if (i2 < 0) {
                return 0;
            }
            return i2 > i3 ? i3 : i2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum 0.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static androidx.emoji2.text.r l(Context context) {
        ProviderInfo providerInfo;
        C0315c c0315c;
        ApplicationInfo applicationInfo;
        H.c cVar = Build.VERSION.SDK_INT >= 28 ? new androidx.emoji2.text.c(11) : new H.c(11);
        PackageManager packageManager = context.getPackageManager();
        AbstractC0143f.h(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            c0315c = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrD = cVar.d(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrD) {
                    arrayList.add(signature.toByteArray());
                }
                c0315c = new C0315c(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e2);
            }
        }
        if (c0315c == null) {
            return null;
        }
        return new androidx.emoji2.text.r(new androidx.emoji2.text.q(context, c0315c));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: y0.p */
    /* JADX WARN: Multi-variable type inference failed */
    public static q0.d m(y0.p pVar, Object obj, q0.d dVar) {
        z0.i.e(dVar, "completion");
        return ((s0.b) pVar).b(obj, dVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final m0.c n(Throwable th) {
        z0.i.e(th, "exception");
        return new m0.c(th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean o(String str, String str2) {
        z0.i.e(str, "current");
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i2 < str.length()) {
                    char cCharAt = str.charAt(i2);
                    int i5 = i4 + 1;
                    if (i4 == 0 && cCharAt != '(') {
                        break;
                    }
                    if (cCharAt != '(') {
                        if (cCharAt == ')' && i3 - 1 == 0 && i4 != str.length() - 1) {
                            break;
                        }
                    } else {
                        i3++;
                    }
                    i2++;
                    i4 = i5;
                } else if (i3 == 0) {
                    String strSubstring = str.substring(1, str.length() - 1);
                    z0.i.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    return z0.i.a(F0.l.P(strSubstring).toString(), str2);
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final C0147j p(C0153p c0153p) {
        z0.i.e(c0153p, "<this>");
        return new C0147j(c0153p.f1905a, c0153p.f1923t);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static q0.g q(q0.g gVar, q0.h hVar) {
        z0.i.e(hVar, "key");
        if (z0.i.a(gVar.getKey(), hVar)) {
            return gVar;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Class r(D0.b bVar) {
        z0.i.e(bVar, "<this>");
        Class clsA = ((z0.d) bVar).a();
        if (!clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (!name.equals("double")) {
                }
                break;
            case 104431:
                if (!name.equals("int")) {
                }
                break;
            case 3039496:
                if (!name.equals("byte")) {
                }
                break;
            case 3052374:
                if (!name.equals("char")) {
                }
                break;
            case 3327612:
                if (!name.equals("long")) {
                }
                break;
            case 3625364:
                if (!name.equals("void")) {
                }
                break;
            case 64711720:
                if (!name.equals("boolean")) {
                }
                break;
            case 97526364:
                if (!name.equals("float")) {
                }
                break;
            case 109413500:
                if (!name.equals("short")) {
                }
                break;
        }
        return clsA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static C0317b s(TextView textView) {
        TextDirectionHeuristic textDirectionHeuristic;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            return new C0317b(F.q.c(textView));
        }
        TextPaint textPaint = new TextPaint(textView.getPaint());
        TextDirectionHeuristic textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int iA = F.o.a(textView);
        int iD = F.o.d(textView);
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else {
            if (i2 < 28 || (textView.getInputType() & 15) != 3) {
                boolean z2 = textView.getLayoutDirection() == 1;
                switch (textView.getTextDirection()) {
                    case 2:
                        textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                        break;
                    case 3:
                        textDirectionHeuristic = TextDirectionHeuristics.LTR;
                        break;
                    case 4:
                        textDirectionHeuristic = TextDirectionHeuristics.RTL;
                        break;
                    case 5:
                        textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                        break;
                    case 6:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                        break;
                    case 7:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        break;
                    default:
                        if (!z2) {
                            textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                            break;
                        } else {
                            textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                            break;
                        }
                }
            } else {
                byte directionality = Character.getDirectionality(F.q.b(F.p.a(textView.getTextLocale()))[0].codePointAt(0));
                textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            }
        }
        return new C0317b(textPaint, textDirectionHeuristic, iA, iD);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static q0.d t(q0.d dVar) {
        z0.i.e(dVar, "<this>");
        s0.b bVar = dVar instanceof s0.b ? (s0.b) dVar : null;
        if (bVar == null) {
            return dVar;
        }
        q0.d dVar2 = bVar.f2844d;
        if (dVar2 != null) {
            return dVar2;
        }
        q0.i iVar = bVar.f2843c;
        z0.i.b(iVar);
        q0.f fVar = (q0.f) iVar.i(q0.e.f2792b);
        q0.d hVar = fVar != null ? new L0.h((AbstractC0042s) fVar, bVar) : bVar;
        bVar.f2844d = hVar;
        return hVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean u() {
        try {
            if (f1429b == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f1429b == null) {
                f1428a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f1429b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f1429b.invoke(null, Long.valueOf(f1428a))).booleanValue();
        } catch (Exception e2) {
            if (!(e2 instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e2);
                return false;
            }
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static List v(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        z0.i.d(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static q0.i w(q0.g gVar, q0.h hVar) {
        z0.i.e(hVar, "key");
        return z0.i.a(gVar.getKey(), hVar) ? q0.j.f2793b : gVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static q0.i x(q0.g gVar, q0.i iVar) {
        z0.i.e(iVar, "context");
        return AbstractC0052a.v(gVar, iVar);
    }

    public abstract boolean f(o.g gVar, o.c cVar, o.c cVar2);

    public abstract boolean g(o.g gVar, Object obj, Object obj2);

    public abstract boolean h(o.g gVar, o.f fVar, o.f fVar2);

    public abstract void y(o.f fVar, o.f fVar2);

    public abstract void z(o.f fVar, Thread thread);

    @Override // A.d0
    public void b() {
    }

    @Override // A.d0
    public void c() {
    }
}
