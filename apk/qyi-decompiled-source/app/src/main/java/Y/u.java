package Y;

import android.content.Context;
import androidx.work.C0083a;
import androidx.work.impl.WorkDatabase;
import f0.InterfaceC0114a;
import g0.C0153p;
import j0.InterfaceC0188a;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final Context f762a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0114a f763b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0188a f764c;

    /* renamed from: d, reason: collision with root package name */
    public final C0083a f765d;

    /* renamed from: e, reason: collision with root package name */
    public final WorkDatabase f766e;

    /* renamed from: f, reason: collision with root package name */
    public final C0153p f767f;

    /* renamed from: g, reason: collision with root package name */
    public final List f768g;
    public E.h h = new E.h();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public u(Context context, C0083a c0083a, InterfaceC0188a interfaceC0188a, InterfaceC0114a interfaceC0114a, WorkDatabase workDatabase, C0153p c0153p, ArrayList arrayList) {
        this.f762a = context.getApplicationContext();
        this.f764c = interfaceC0188a;
        this.f763b = interfaceC0114a;
        this.f765d = c0083a;
        this.f766e = workDatabase;
        this.f767f = c0153p;
        this.f768g = arrayList;
    }
}
