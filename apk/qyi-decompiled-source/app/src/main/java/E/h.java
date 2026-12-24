package E;

import a.AbstractC0052a;
import android.content.ClipDescription;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import androidx.emoji2.text.o;
import androidx.emoji2.text.p;
import androidx.emoji2.text.s;
import androidx.emoji2.text.v;
import androidx.emoji2.text.w;
import androidx.lifecycle.AbstractC0075o;
import androidx.lifecycle.C0081v;
import androidx.lifecycle.EnumC0073m;
import androidx.lifecycle.K;
import androidx.lifecycle.N;
import androidx.lifecycle.P;
import androidx.lifecycle.Q;
import androidx.lifecycle.S;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import androidx.work.C;
import g0.C0146i;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.LinkedHashMap;
import k.C0235v;
import n.C0262f;
import org.xmlpull.v1.XmlPullParserException;
import s.AbstractC0301b;
import s.InterfaceC0304e;
import s.m;
import z0.n;

/* loaded from: classes.dex */
public final class h implements i, J0.f {

    /* renamed from: f, reason: collision with root package name */
    public static h f126f;

    /* renamed from: c, reason: collision with root package name */
    public Object f127c;

    /* renamed from: d, reason: collision with root package name */
    public Object f128d;

    /* renamed from: e, reason: collision with root package name */
    public Object f129e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ h(Object obj, Object obj2, Object obj3) {
        this.f127c = obj;
        this.f128d = obj2;
        this.f129e = obj3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean g(Editable editable, KeyEvent keyEvent, boolean z2) {
        w[] wVarArr;
        if (!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (wVarArr = (w[]) editable.getSpans(selectionStart, selectionEnd, w.class)) != null && wVarArr.length > 0) {
            for (w wVar : wVarArr) {
                int spanStart = editable.getSpanStart(wVar);
                int spanEnd = editable.getSpanEnd(wVar);
                if ((z2 && spanStart == selectionStart) || ((!z2 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static h n(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3) {
        return new h(context, context.obtainStyledAttributes(attributeSet, iArr, i2, i3));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // J0.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(Object obj, q0.d dVar) {
        J0.c cVar;
        if (dVar instanceof J0.c) {
            cVar = (J0.c) dVar;
            int i2 = cVar.f355g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.f355g = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new J0.c(this, dVar);
            }
        }
        Object obj2 = cVar.f353e;
        r0.a aVar = r0.a.f2796b;
        int i3 = cVar.f355g;
        m0.g gVar = m0.g.f2624a;
        if (i3 == 0) {
            C.G(obj2);
            J0.d dVar2 = (J0.d) this.f127c;
            Object objInvoke = dVar2.f357b.invoke(obj);
            n nVar = (n) this.f128d;
            Object obj3 = nVar.f2930b;
            if (obj3 != K0.h.f393a && ((Boolean) dVar2.f358c.a(obj3, objInvoke)).booleanValue()) {
                return gVar;
            }
            nVar.f2930b = objInvoke;
            cVar.f355g = 1;
            if (((J0.f) this.f129e).a(obj, cVar) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C.G(obj2);
        }
        return gVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // E.i
    public ClipDescription b() {
        return (ClipDescription) this.f129e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // E.i
    public Uri d() {
        return (Uri) this.f128d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // E.i
    public Object e() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // E.i
    public Uri f() {
        return (Uri) this.f127c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Q h(String str, Class cls) {
        Q qH;
        z0.i.e(str, "key");
        V v2 = (V) this.f127c;
        v2.getClass();
        LinkedHashMap linkedHashMap = v2.f1386a;
        Q q2 = (Q) linkedHashMap.get(str);
        boolean zIsInstance = cls.isInstance(q2);
        U u2 = (U) this.f128d;
        if (!zIsInstance) {
            K.c cVar = new K.c((K.b) this.f129e);
            cVar.f367a.put(S.f1378b, str);
            try {
                qH = u2.o(cls, cVar);
            } catch (AbstractMethodError unused) {
                qH = u2.h(cls);
            }
            z0.i.e(qH, "viewModel");
            Q q3 = (Q) linkedHashMap.put(str, qH);
            if (q3 != null) {
                q3.b();
            }
            return qH;
        }
        N n2 = u2 instanceof N ? (N) u2 : null;
        if (n2 != null) {
            z0.i.b(q2);
            AbstractC0075o abstractC0075o = n2.f1365d;
            if (abstractC0075o != null) {
                Q.e eVar = n2.f1366e;
                z0.i.b(eVar);
                K.a(q2, eVar, abstractC0075o);
            }
        }
        z0.i.c(q2, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
        return q2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ColorStateList i(int i2) {
        int resourceId;
        ColorStateList colorStateListK;
        TypedArray typedArray = (TypedArray) this.f128d;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (colorStateListK = AbstractC0052a.k((Context) this.f127c, resourceId)) == null) ? typedArray.getColorStateList(i2) : colorStateListK;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Drawable j(int i2) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f128d;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0) ? typedArray.getDrawable(i2) : AbstractC0052a.n((Context) this.f127c, resourceId);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Drawable k(int i2) {
        int resourceId;
        Drawable drawableF;
        if (!((TypedArray) this.f128d).hasValue(i2) || (resourceId = ((TypedArray) this.f128d).getResourceId(i2, 0)) == 0) {
            return null;
        }
        C0235v c0235vA = C0235v.a();
        Context context = (Context) this.f127c;
        synchronized (c0235vA) {
            drawableF = c0235vA.f2555a.f(context, resourceId, true);
        }
        return drawableF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Typeface l(int i2, int i3, k.V v2) throws Resources.NotFoundException {
        int i4 = 7;
        int resourceId = ((TypedArray) this.f128d).getResourceId(i2, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f129e) == null) {
            this.f129e = new TypedValue();
        }
        TypedValue typedValue = (TypedValue) this.f129e;
        ThreadLocal threadLocal = m.f2828a;
        Context context = (Context) this.f127c;
        if (context.isRestricted()) {
            return null;
        }
        Resources resources = context.getResources();
        resources.getValue(resourceId, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (!string.startsWith("res/")) {
            v2.a();
            return null;
        }
        int i5 = typedValue.assetCookie;
        C0262f c0262f = t.f.f2856b;
        Typeface typeface = (Typeface) c0262f.a(t.f.b(resources, resourceId, string, i5, i3));
        if (typeface != null) {
            new Handler(Looper.getMainLooper()).post(new M.g(v2, i4, typeface));
            return typeface;
        }
        try {
            if (string.toLowerCase().endsWith(".xml")) {
                InterfaceC0304e interfaceC0304eC = AbstractC0301b.c(resources.getXml(resourceId), resources);
                if (interfaceC0304eC != null) {
                    return t.f.a(context, interfaceC0304eC, resources, resourceId, string, typedValue.assetCookie, i3, v2);
                }
                Log.e("ResourcesCompat", "Failed to find font-family tag");
                v2.a();
                return null;
            }
            int i6 = typedValue.assetCookie;
            Typeface typefaceM = t.f.f2855a.m(context, resources, resourceId, string, i3);
            if (typefaceM != null) {
                c0262f.b(t.f.b(resources, resourceId, string, i6, i3), typefaceM);
            }
            if (typefaceM != null) {
                new Handler(Looper.getMainLooper()).post(new M.g(v2, i4, typefaceM));
            } else {
                v2.a();
            }
            return typefaceM;
        } catch (IOException e2) {
            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e2);
            v2.a();
            return null;
        } catch (XmlPullParserException e3) {
            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e3);
            v2.a();
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean m(CharSequence charSequence, int i2, int i3, v vVar) {
        if ((vVar.f1200c & 3) == 0) {
            androidx.emoji2.text.g gVar = (androidx.emoji2.text.g) this.f129e;
            H.a aVarC = vVar.c();
            int iA = aVarC.a(8);
            if (iA != 0) {
                ((ByteBuffer) aVarC.f11d).getShort(iA + aVarC.f8a);
            }
            androidx.emoji2.text.d dVar = (androidx.emoji2.text.d) gVar;
            dVar.getClass();
            ThreadLocal threadLocal = androidx.emoji2.text.d.f1152b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i2 < i3) {
                sb.append(charSequence.charAt(i2));
                i2++;
            }
            TextPaint textPaint = dVar.f1153a;
            String string = sb.toString();
            int i4 = t.e.f2854a;
            boolean zA = t.d.a(textPaint, string);
            int i5 = vVar.f1200c & 4;
            vVar.f1200c = zA ? i5 | 2 : i5 | 1;
        }
        return (vVar.f1200c & 3) == 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void o(EnumC0073m enumC0073m) {
        P p2 = (P) this.f129e;
        if (p2 != null) {
            p2.run();
        }
        P p3 = new P((C0081v) this.f127c, enumC0073m);
        this.f129e = p3;
        ((Handler) this.f128d).postAtFrontOfQueue(p3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Object p(CharSequence charSequence, int i2, int i3, int i4, boolean z2, o oVar) {
        char c2;
        s sVar = null;
        p pVar = new p((s) ((C0146i) this.f128d).f1888c, false, null);
        int iCodePointAt = Character.codePointAt(charSequence, i2);
        int i5 = 0;
        boolean zA = true;
        int iCharCount = i2;
        int i6 = iCharCount;
        while (iCharCount < i3 && i5 < i4 && zA) {
            SparseArray sparseArray = pVar.f1175c.f1191a;
            s sVar2 = sparseArray == null ? sVar : (s) sparseArray.get(iCodePointAt);
            if (pVar.f1173a == 2) {
                if (sVar2 != null) {
                    pVar.f1175c = sVar2;
                    pVar.f1178f++;
                } else {
                    if (iCodePointAt == 65038) {
                        pVar.a();
                    } else if (iCodePointAt != 65039) {
                        s sVar3 = pVar.f1175c;
                        if (sVar3.f1192b != null) {
                            if (pVar.f1178f != 1) {
                                pVar.f1176d = sVar3;
                                pVar.a();
                            } else if (pVar.b()) {
                                pVar.f1176d = pVar.f1175c;
                                pVar.a();
                            } else {
                                pVar.a();
                            }
                            c2 = 3;
                        } else {
                            pVar.a();
                        }
                    }
                    c2 = 1;
                }
                c2 = 2;
            } else if (sVar2 == null) {
                pVar.a();
                c2 = 1;
            } else {
                pVar.f1173a = 2;
                pVar.f1175c = sVar2;
                pVar.f1178f = 1;
                c2 = 2;
            }
            pVar.f1177e = iCodePointAt;
            if (c2 != 1) {
                if (c2 == 2) {
                    int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                    if (iCharCount2 < i3) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                    }
                    iCharCount = iCharCount2;
                } else if (c2 == 3) {
                    if (z2 || !m(charSequence, i6, iCharCount, pVar.f1176d.f1192b)) {
                        zA = oVar.a(charSequence, i6, iCharCount, pVar.f1176d.f1192b);
                        i5++;
                    }
                }
                sVar = null;
            } else {
                iCharCount = Character.charCount(Character.codePointAt(charSequence, i6)) + i6;
                if (iCharCount < i3) {
                    iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                }
            }
            i6 = iCharCount;
            sVar = null;
        }
        if (pVar.f1173a == 2 && pVar.f1175c.f1192b != null && ((pVar.f1178f > 1 || pVar.b()) && i5 < i4 && zA && (z2 || !m(charSequence, i6, iCharCount, pVar.f1175c.f1192b)))) {
            oVar.a(charSequence, i6, iCharCount, pVar.f1175c.f1192b);
        }
        return oVar.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void q() {
        ((TypedArray) this.f128d).recycle();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public h(V v2, U u2, K.b bVar) {
        z0.i.e(v2, "store");
        z0.i.e(bVar, "defaultCreationExtras");
        this.f127c = v2;
        this.f128d = u2;
        this.f129e = bVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(V v2, U u2) {
        this(v2, u2, (K.b) K.a.f366b);
        z0.i.e(v2, "store");
    }

    public h(Context context, TypedArray typedArray) {
        this.f127c = context;
        this.f128d = typedArray;
    }

    public h() {
        this.f127c = Collections.emptyList();
        this.f128d = Collections.emptyList();
    }

    @Override // E.i
    public void c() {
    }
}
