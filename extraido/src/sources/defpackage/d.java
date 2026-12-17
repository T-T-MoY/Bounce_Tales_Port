package defpackage;

/* JADX INFO: loaded from: bounce_tales_es.jar:d.class */
public final class d {
    public int b;
    public int c;
    public int d;
    public int f;
    public static int g;
    public static int h;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static d f41a = new d();
    public int a = 65536;
    public int e = 65536;

    public final void a(int i, int i2) {
        g = ((int) (((((long) this.a) * ((long) i)) + (((long) this.b) * ((long) i2))) >> 16)) + this.c;
        h = ((int) (((((long) this.d) * ((long) i)) + (((long) this.e) * ((long) i2))) >> 16)) + this.f;
    }

    public final void b(int i, int i2) {
        g = (int) (((((long) this.a) * ((long) i)) + (((long) this.b) * ((long) i2))) >> 16);
        h = (int) (((((long) this.d) * ((long) i)) + (((long) this.e) * ((long) i2))) >> 16);
    }

    public final void a(d dVar) {
        this.a = dVar.a;
        this.b = dVar.b;
        this.c = dVar.c;
        this.d = dVar.d;
        this.e = dVar.e;
        this.f = dVar.f;
    }

    public final void b(d dVar) {
        int i = (int) (((((long) this.a) * ((long) dVar.a)) + (((long) this.b) * ((long) dVar.d))) >> 16);
        int i2 = (int) (((((long) this.a) * ((long) dVar.b)) + (((long) this.b) * ((long) dVar.e))) >> 16);
        int i3 = (int) ((((((long) this.a) * ((long) dVar.c)) + (((long) this.b) * ((long) dVar.f))) >> 16) + ((long) this.c));
        int i4 = (int) (((((long) this.d) * ((long) dVar.a)) + (((long) this.e) * ((long) dVar.d))) >> 16);
        int i5 = (int) (((((long) this.d) * ((long) dVar.b)) + (((long) this.e) * ((long) dVar.e))) >> 16);
        int i6 = (int) ((((((long) this.d) * ((long) dVar.c)) + (((long) this.e) * ((long) dVar.f))) >> 16) + ((long) this.f));
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }

    public static void a(d dVar, d dVar2, d dVar3) {
        int i = (int) (((((long) dVar.a) * ((long) dVar2.a)) + (((long) dVar.b) * ((long) dVar2.d))) >> 16);
        int i2 = (int) (((((long) dVar.a) * ((long) dVar2.b)) + (((long) dVar.b) * ((long) dVar2.e))) >> 16);
        int i3 = (int) ((((((long) dVar.a) * ((long) dVar2.c)) + (((long) dVar.b) * ((long) dVar2.f))) >> 16) + ((long) dVar.c));
        int i4 = (int) (((((long) dVar.d) * ((long) dVar2.a)) + (((long) dVar.e) * ((long) dVar2.d))) >> 16);
        int i5 = (int) (((((long) dVar.d) * ((long) dVar2.b)) + (((long) dVar.e) * ((long) dVar2.e))) >> 16);
        int i6 = (int) ((((((long) dVar.d) * ((long) dVar2.c)) + (((long) dVar.e) * ((long) dVar2.f))) >> 16) + ((long) dVar.f));
        dVar3.a = i;
        dVar3.b = i2;
        dVar3.c = i3;
        dVar3.d = i4;
        dVar3.e = i5;
        dVar3.f = i6;
    }

    public final void c(d dVar) {
        long j = ((((long) this.a) * ((long) this.e)) - (((long) this.b) * ((long) this.d))) >> 16;
        if (j == 0) {
            throw new ArithmeticException("Non-invertible matrix.");
        }
        dVar.a = (int) ((((long) this.e) << 16) / j);
        dVar.b = (int) ((((long) this.d) << 16) / j);
        dVar.d = (int) ((((long) this.b) << 16) / j);
        dVar.e = (int) ((((long) this.a) << 16) / j);
        dVar.c = -((int) (((((long) this.c) * ((long) dVar.a)) + (((long) this.f) * ((long) dVar.b))) >> 16));
        dVar.f = -((int) (((((long) this.c) * ((long) dVar.d)) + (((long) this.f) * ((long) dVar.e))) >> 16));
    }

    public final void a(float f) {
        int iCos = (int) (((float) Math.cos(f)) * 65536.0f);
        int iSin = (int) (((float) Math.sin(f)) * 65536.0f);
        this.a = iCos;
        this.b = -iSin;
        this.d = iSin;
        this.e = iCos;
    }

    public final String toString() {
        return new String(new StringBuffer().append(this.a).append(" ").append(this.b).append(" ").append(this.c).append("\n").append(this.d).append(" ").append(this.e).append(" ").append(this.f).toString());
    }
}
