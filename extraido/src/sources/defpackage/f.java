package defpackage;

/* JADX INFO: loaded from: bounce_tales_es.jar:f.class */
public final class f {
    public h a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f47a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f48a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public b f49a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int[] f50a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f51a;

    public f() {
        this.a = null;
        this.f47a = true;
        this.f48a = -1;
        this.f51a = null;
    }

    public f(String str, int i, h hVar, int i2) {
        this.a = null;
        this.f47a = true;
        this.f48a = -1;
        this.f51a = null;
        this.a = hVar;
        this.f48a = i2;
        a(str, i);
    }

    public final int a() {
        if (a(5) != 256) {
            if (a(8) != 4096) {
                return a(10);
            }
            if (this.a != null) {
                return this.a.m11b();
            }
            return 0;
        }
        b bVar = this.f49a;
        if (bVar != null) {
            return (bVar.f0a == null || bVar.f0a.length() < 1) ? (bVar.b - b.a) + a(13) + a(14) : bVar.b + a(13) + a(14);
        }
        if (this.a != null) {
            return this.a.m11b();
        }
        return 0;
    }

    public final int b() {
        b bVar = this.f49a;
        return (bVar != null ? bVar.c : 0) + a(11) + a(12);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final boolean m3a() {
        return this.f48a != -1;
    }

    public final void a(int i, int i2) {
        this.f50a = h.a(i, i2, this.f50a, 1);
    }

    public final int a(int i) {
        return (h.a(i, this.f50a) || this.a == null) ? h.a(i, this.f50a, 1) : h.a(i, this.a.f61a, 1);
    }

    public final void a(String str, int i) {
        if (str == null) {
            str = "";
        }
        b bVar = this.f49a;
        this.f49a = null;
        int iA = a();
        this.f49a = bVar;
        int iA2 = iA - (a(13) + a(14));
        int iA3 = 0;
        for (int i2 = 0; i2 < 9; i2++) {
            iA3 |= a(i2);
        }
        this.f49a = new b(str, iA2, a(9), iA3, i);
    }
}
