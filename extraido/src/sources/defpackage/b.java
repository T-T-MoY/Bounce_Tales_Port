package defpackage;

/* JADX INFO: loaded from: bounce_tales_es.jar:b.class */
public final class b {
    public static final int a = p.f247b >>> 5;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h = 0;
    private int i;
    public int b;
    public int c;
    private int j;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f0a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String[] f1a;
    private int k;
    private int l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f2a;

    public b(String str, int i, int i2, int i3, int i4) {
        this.e = i3;
        this.f0a = str;
        this.f = i2;
        switch (this.e & 3) {
            case 1:
                this.g = 2;
                break;
            case 2:
                this.g = 3;
                break;
            default:
                this.g = 1;
                break;
        }
        if (i4 >= 0) {
            this.d = i4;
            this.l = p.m64a(i4, 0) + a;
            this.k = p.m64a(i4, 1);
        } else {
            this.d = -1;
            this.l = 0;
            this.k = 0;
        }
        this.f2a = i > this.l && (this.e & 128) == 128 && (this.e & 48) != 32;
        boolean z = (this.e & 256) == 256;
        this.f0a = str != null ? str : "";
        this.f1a = p.a(this.f0a, i, this.f, this.f2a, this.l, this.k, z);
        a(this.f1a[0]);
    }

    private void a(String str) {
        int[] iArr = new int[4];
        if (str == null) {
            this.j = 0;
            this.h = 0;
            this.i = 0;
            this.b = 0;
            this.c = 0;
            return;
        }
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == ' ') {
                iArr[i] = i2;
                i++;
            }
        }
        try {
            this.j = Integer.valueOf(str.substring(0, iArr[0])).intValue();
        } catch (Exception unused) {
        }
        try {
            this.h = Integer.valueOf(str.substring(iArr[0] + 1, iArr[1])).intValue();
        } catch (Exception unused2) {
            this.h = 0;
        }
        try {
            this.i = Integer.valueOf(str.substring(iArr[1] + 1, iArr[2])).intValue();
        } catch (Exception unused3) {
            this.i = 0;
        }
        try {
            this.b = Integer.valueOf(str.substring(iArr[2] + 1, iArr[3])).intValue();
        } catch (Exception unused4) {
            this.b = 0;
        }
        try {
            this.c = Integer.valueOf(str.substring(iArr[3] + 1, str.length())).intValue();
        } catch (NumberFormatException unused5) {
            this.c = 0;
        }
    }

    public final void a(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = this.j;
        int i8 = i2;
        p.a(this.f, this.g);
        p.b(0, i3);
        p.b(1, i4);
        if (i7 > this.j) {
            i7 = this.j;
        }
        if ((this.e & 48) == 32) {
            i5 = this.b / 2;
            i6 = 17;
        } else {
            int i9 = (this.e & 12) == 8 ? (this.b - this.i) / 2 : 0;
            if ((this.e & 48) == 0) {
                i5 = i9;
                i6 = 20;
            } else {
                i5 = this.b - i9;
                i6 = 24;
            }
        }
        boolean z = (this.e & 48) == 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        switch (this.e & 12) {
            case 0:
                i11 = 20;
                i13 = 0;
                i10 = 20;
                i12 = z ? this.l : 0;
                break;
            case 4:
                i11 = 24;
                i13 = this.b;
                i10 = 24;
                i12 = z ? this.b : this.b - this.l;
                break;
            case 8:
                i11 = 17;
                i13 = this.b / 2;
                if (z) {
                    i10 = 20;
                    i12 = ((this.b - this.i) / 2) + this.l;
                } else {
                    i10 = 24;
                    i12 = (this.b - ((this.b - this.i) / 2)) - this.l;
                }
                break;
        }
        if (this.d >= 0) {
            p.a(i + i5, i8, this.d, i6);
        }
        if (!this.f2a) {
            i8 += this.k;
        }
        int iM54a = 0 * p.m54a(this.f);
        for (int i14 = 0; i14 < i7; i14++) {
            if (this.f1a[i14 + 1] != null) {
                if (i14 < this.h) {
                    p.a(this.f1a[i14 + 1], 0, this.f1a[i14 + 1].length(), i + i12, i8 + iM54a, i10);
                } else {
                    p.a(this.f1a[i14 + 1], 0, this.f1a[i14 + 1].length(), i + i13, i8 + iM54a, i11);
                }
                iM54a += p.m54a(this.f);
            }
        }
    }

    static {
        char[] cArr = {'\n', ' ', '-'};
    }
}
