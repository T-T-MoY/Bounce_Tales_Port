package defpackage;

import com.nokia.mid.ui.DirectGraphics;
import com.nokia.mid.ui.DirectUtils;
import java.util.Random;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: bounce_tales_es.jar:n.class */
public final class n {
    public static final short[] a = {50, 46, 45, 48, 51, 47, 49, 36, 87, 19, 18, 17, 37, 4, 12, 13, 11, 14, 15, 86, 83, 38, 88, 39, 40, 90, 2, 3, 35, 16, 0, 1, 20, 24, 25, 32, 26, 27, 28, 29, 33, 30, 31, 21, 22, 34, 23, 89, 84, 85, 5, 6, 8, 7, 43, 9, 10, 42, 44, 57, 58, 59, 66, 60, 61, 62, 63, 64, 65, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 52, 53, 54, 55, 56, 82, 41, 91};
    private static boolean e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static byte f122a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final byte[] f123a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static final byte[] f124b;
    private static boolean f;
    private static boolean g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f125a;
    private static short[] c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static Random f126a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static int f127a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static int f128b;
    private static int k;
    private static int l;
    private static int m;
    private static int n;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static int f129c;
    public static int d;
    private static int o;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static float[] f130a;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private static int[] f131c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private static int[] f132d;
    private static int p;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private static short[] f133d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private static short[] f134e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private static short[] f135f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private static short[] f136g;
    private static short[] h;
    private static short[] i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    private static short[] f137j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    private static short[] f138k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    private static short[] f139l;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    private static short[] f140m;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    private static short[] f141n;

    /* JADX INFO: renamed from: o, reason: collision with other field name */
    private static short[] f142o;

    /* JADX INFO: renamed from: p, reason: collision with other field name */
    private static short[] f143p;
    private static short[] q;
    private static short[] r;
    private static short[] s;
    private static short[] t;
    private static short[] u;
    private static short[] v;

    /* JADX INFO: renamed from: q, reason: collision with other field name */
    private static int f144q;

    /* JADX INFO: renamed from: r, reason: collision with other field name */
    private static int f145r;

    /* JADX INFO: renamed from: s, reason: collision with other field name */
    private static int f146s;

    /* JADX INFO: renamed from: t, reason: collision with other field name */
    private static int f147t;

    /* JADX INFO: renamed from: u, reason: collision with other field name */
    private static int f148u;

    /* JADX INFO: renamed from: v, reason: collision with other field name */
    private static int f149v;
    private static int w;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static final int f150e;
    private static int x;
    private static int y;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static short[] f151b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static boolean f152a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static a f153a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static String f154b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static o f155a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static o f156b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static o f157c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public static o f158d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static o f159e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public static o f160f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public static o f161g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public static o f162h;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private static int[] f163e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private static int[] f164f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private static int[] f165g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    private static int[] f166h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    private static int[] f167i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    private static int[] f168j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    private static int[] f169k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    private static int[] f170l;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public static o f171i;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    private static int[] f172m;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    private static boolean f173h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    private static boolean f174i;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Image[] f175a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static Image[] f176b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static Image f177a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static Graphics f178a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static int[] f179a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static Image f180b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static Graphics f181b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static int[] f182b;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    private static boolean f183j;
    private static int z;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    private static int[] f184n;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String[] f185a;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    private static boolean f186k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    private static boolean f187l;
    private static int A;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    private static boolean f188m;
    private int C;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f189a;

    /* JADX INFO: renamed from: o, reason: collision with other field name */
    private static final int[] f190o;

    /* JADX INFO: renamed from: p, reason: collision with other field name */
    private static final int[] f191p;

    /* JADX INFO: renamed from: q, reason: collision with other field name */
    private static final int[] f192q;

    /* JADX INFO: renamed from: r, reason: collision with other field name */
    private static final int[] f193r;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static boolean f195b;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public static int f196f;
    private static int D;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static k[] f197b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static k[] f198a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static k f199a;
    private static int E;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static g[] f200a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static c f201a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static l f202a;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static boolean f203c;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public static int f204g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public static int f205h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public static int f206i;
    private static int F;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public static boolean f207d;
    private static int G;

    /* JADX INFO: renamed from: s, reason: collision with other field name */
    private static int[] f208s;

    /* JADX INFO: renamed from: t, reason: collision with other field name */
    private static int[] f209t;

    /* JADX INFO: renamed from: u, reason: collision with other field name */
    private static int[] f210u;

    /* JADX INFO: renamed from: v, reason: collision with other field name */
    private static int[] f211v;

    /* JADX INFO: renamed from: w, reason: collision with other field name */
    private static int[] f212w;

    /* JADX INFO: renamed from: w, reason: collision with other field name */
    private static short[] f213w;

    /* JADX INFO: renamed from: o, reason: collision with other field name */
    private static boolean f214o;

    /* JADX INFO: renamed from: p, reason: collision with other field name */
    private static boolean f215p;
    private static int H;
    private static int I;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private h f121a = null;
    private final h b = new h();
    private int j = 1;
    private int B = 0;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    private boolean f194n = false;

    /* JADX INFO: renamed from: q, reason: collision with other field name */
    private boolean f216q = false;

    /* JADX INFO: renamed from: r, reason: collision with other field name */
    private boolean f217r = false;

    /* JADX INFO: renamed from: s, reason: collision with other field name */
    private boolean f218s = false;
    private int J = -1;
    private int K = -1;

    /* JADX INFO: renamed from: t, reason: collision with other field name */
    private boolean f219t = false;

    public static int a() {
        int i2 = 0;
        if (a(f132d[0]) || (f196f == f132d[0] && g.a[2] > 0)) {
            i2 = 1;
        }
        if (a(f132d[1]) || (f196f == f132d[1] && g.a[2] > 0)) {
            i2 = 2;
        }
        return i2;
    }

    private static boolean b(int i2) {
        return f135f[(i2 << 2) + 1] > 0;
    }

    public static boolean a(int i2) {
        int i3 = i2 << 2;
        return f135f[i3 + 1] > 0 && f135f[i3 + 1] < 9999;
    }

    private static void a(int i2, short s2, short s3, short s4) {
        int i3 = i2 << 2;
        if (s2 > f135f[i3]) {
            f135f[i3] = s2;
        }
        if (s3 < f135f[i3 + 1]) {
            f135f[i3 + 1] = s3;
        }
        if (s4 > f135f[i3 + 2]) {
            f135f[i3 + 2] = s4;
        }
        if (s4 > f135f[i3 + 3]) {
            f135f[i3 + 3] = s4;
        }
    }

    private static void e(int i2) {
        if (f135f[(i2 << 2) + 1] == 0) {
            f135f[(i2 << 2) + 1] = 9999;
        }
    }

    private static void f(int i2) {
        int i3 = i2 << 2;
        if (f135f[i3 + 1] == 0 || f135f[i3 + 1] == 9999) {
            f135f[i3 + 1] = 300;
        }
    }

    private static boolean c(int i2) {
        for (int i3 = 0; i3 < f131c.length; i3 += 2) {
            if (i2 == f131c[i3]) {
                return true;
            }
        }
        return false;
    }

    private static int c() {
        int i2 = 0;
        for (int i3 = 0; i3 < 15; i3++) {
            i2 += f135f[i3 << 2];
        }
        return i2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m29a() {
        for (int i2 = 0; i2 < 15; i2++) {
            int i3 = i2 << 2;
            if (f135f[i3] < f133d[i2 * 3] || f135f[i3 + 1] > f134e[i2 * 3]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static final void m30a() {
        int i2 = 20520;
        int i3 = 0;
        int i4 = 0;
        while (i3 < 360) {
            int i5 = i4 / 57;
            i2 -= i5;
            i4 += i2 / 57;
            int i6 = i3;
            i3++;
            f151b[i6] = (short) i5;
        }
    }

    private void g(int i2) {
        String strA;
        String strA2;
        this.b.a();
        this.b.b(0);
        this.b.b(1);
        this.b.f62b = null;
        this.b.f61a = null;
        this.b.f60a = i2;
        this.b.a(9, -2);
        this.b.b(13, -2);
        switch (i2) {
            case 10:
                this.b.d(36);
                this.b.a(9, -3);
                this.b.b(13, -2);
                this.b.b(15, 2);
                this.b.b(16, 2);
                this.b.b(6, f145r);
                this.b.b(7, f146s);
                this.b.b(12, p.f248c - f147t);
                this.b.b(11, (p.f247b - (f148u << 1)) + 4);
                this.b.b(9, f148u - 2);
                this.b.a(3, 0);
                this.b.a(2, 32);
                this.b.b(14, p.m54a(-3) << 1);
                this.b.a(r.a(19), -1, 1);
                this.b.a(1, r.a(45), 0, 17, true);
                boolean z2 = false;
                for (int i3 = 0; i3 < 15; i3++) {
                    if (f135f[(i3 << 2) + 3] > 0) {
                        z2 = true;
                    }
                }
                if (z2) {
                    String[] strArr = new String[1];
                    for (int i4 = 0; i4 < 15; i4++) {
                        String string = f135f[(i4 << 2) + 3] > 0 ? new StringBuffer().append("").append((int) f135f[(i4 << 2) + 3]).toString() : "0";
                        if (c(i4)) {
                            strArr[0] = m32a(i4);
                            strA2 = r.a(16, strArr);
                        } else {
                            strArr[0] = m32a(i4);
                            strA2 = r.a(35, strArr);
                        }
                        int i5 = 89;
                        if (i4 == 0) {
                            i5 = -1;
                        }
                        this.b.a(new f(new StringBuffer().append(strA2).append("\n").append(string).toString(), i5, this.b, -1));
                    }
                } else {
                    this.b.a(new f(r.a(4), -1, this.b, -1));
                }
                break;
            case 17:
                this.b.d(37);
                this.b.a(9, -2);
                this.b.b(13, -2);
                this.b.a(5, 256);
                this.b.b(6, f144q);
                this.b.b(5, 128);
                this.b.a(18, 16742400);
                this.b.a("", -1, 1);
                this.b.a(0, r.a(50), 0, -2, true);
                this.b.a(1, r.a(46), 0, 9, false);
                if (b(1)) {
                    this.b.a(new f(r.a(17), -1, this.b, 18));
                    this.b.a(new f(r.a(36), -1, this.b, 20));
                } else {
                    this.b.a(new f(r.a(36), -1, this.b, 18));
                    k = 0;
                }
                this.b.a(new f(r.a(19), -1, this.b, 10));
                this.b.a(new f(r.a(18), -1, this.b, 22));
                if (g) {
                    this.b.a(new f(r.a(37), -1, this.b, 38));
                }
                this.b.m8a(o);
                break;
            case 18:
                this.b.a(0, r.a(50), 0, 7, true);
                this.b.a(1, r.a(45), 0, 17, true);
                a(this.b);
                break;
            case 20:
                this.b.d(37);
                this.b.a(9, -3);
                this.b.b(13, -2);
                this.b.b(11, (p.f247b - (f148u << 1)) + 4);
                this.b.b(9, f148u - 2);
                this.b.b(6, f145r);
                this.b.b(7, f146s);
                this.b.a(r.a(87), -1, 1);
                this.b.a(0, r.a(51), 0, 11, false);
                this.b.a(1, r.a(47), 0, 17, true);
                this.b.a(new f(r.a(2), -1, this.b, -1));
                break;
            case 22:
                this.b.d(36);
                this.b.a(9, -3);
                this.b.b(13, -2);
                this.b.b(15, 2);
                this.b.b(16, 2);
                this.b.b(6, f145r);
                this.b.b(7, f146s);
                this.b.b(12, p.f248c - f147t);
                this.b.b(11, (p.f247b - (f148u << 1)) + 4);
                this.b.b(9, f148u - 2);
                this.b.a(3, 0);
                this.b.a(2, 32);
                this.b.b(14, p.m54a(-3) << 1);
                this.b.a(r.a(18), -1, 1);
                this.b.a(1, r.a(45), 0, 17, true);
                this.b.a(new f(r.a(12), -1, this.b, -1));
                this.b.a(new f(r.a(13), 102, this.b, -1));
                this.b.a(new f(r.a(11), -1, this.b, -1));
                this.b.a(new f(r.a(14), 371, this.b, -1));
                this.b.a(new f(r.a(15), 372, this.b, -1));
                break;
            case 24:
                this.b.a(r.a(83), -1, 1);
                this.b.a(0, r.a(51), 0, 9, false);
                this.b.a(1, r.a(47), 0, 17, true);
                break;
            case 25:
                this.b.d(37);
                this.b.a(9, -3);
                this.b.b(13, -2);
                this.b.a(5, 256);
                this.b.b(15, 2);
                this.b.b(16, 2);
                this.b.b(11, (p.f247b - f149v) + 4);
                this.b.b(12, p.f247b - f149v);
                this.b.b(4, 64);
                this.b.b(3, 32);
                this.b.b(5, 128);
                this.b.a(18, 16742400);
                this.b.b(2, 0);
                this.b.a(r.a(86), -1, 1);
                this.b.a(0, r.a(50), 0, -2, true);
                this.b.a(1, r.a(49), 0, 30, true);
                this.b.a(new f(r.a(39), -1, this.b, 8));
                this.b.a(new f(r.a(38), -1, this.b, 28));
                this.b.a(new f(r.a(40), -1, this.b, 29));
                this.b.m8a(o);
                break;
            case 28:
                this.b.d(37);
                this.b.a(9, -3);
                this.b.b(13, -2);
                this.b.a(5, 256);
                this.b.b(15, 2);
                this.b.b(16, 2);
                this.b.b(11, (p.f247b - f149v) + 4);
                this.b.b(12, p.f248c - f149v);
                this.b.b(4, 64);
                this.b.b(3, 32);
                this.b.b(2, 0);
                this.b.a(r.a(88), -1, 1);
                this.b.a(0, r.a(51), 0, 37, false);
                this.b.a(1, r.a(47), 0, 25, true);
                this.b.a(new f(r.a(3), -1, this.b, -1));
                break;
            case 29:
                this.b.d(37);
                this.b.a(9, -3);
                this.b.b(13, -2);
                A = 18;
                this.b.a(5, 256);
                this.b.b(15, 2);
                this.b.b(16, 2);
                this.b.b(11, (p.f247b - f149v) + 4);
                this.b.b(12, p.f248c - f149v);
                this.b.b(4, 64);
                this.b.b(3, 32);
                this.b.b(2, 0);
                this.b.a(r.a(90), -1, 1);
                this.b.a(0, r.a(51), 0, 5, false);
                this.b.a(1, r.a(47), 0, 25, true);
                this.b.a(new f(r.a(3), -1, this.b, -1));
                break;
            case 30:
                this.b.d(37);
                this.b.a(9, -3);
                this.b.b(13, -2);
                A = 17;
                this.b.a(5, 256);
                this.b.b(15, 2);
                this.b.b(16, 2);
                this.b.b(11, (p.f247b - f149v) + 4);
                this.b.b(12, p.f248c - f149v);
                this.b.b(4, 64);
                this.b.b(3, 32);
                this.b.b(2, 0);
                this.b.a(r.a(83), -1, 1);
                this.b.a(0, r.a(51), 0, 5, false);
                this.b.a(1, r.a(47), 0, 25, true);
                this.b.a(new f(r.a(3), -1, this.b, -1));
                break;
            case 31:
                this.b.d(36);
                this.b.a(9, -3);
                this.b.b(13, -2);
                this.b.b(6, f145r);
                this.b.b(7, f146s);
                this.b.b(15, 2);
                this.b.b(16, 2);
                this.b.b(12, p.f248c - f147t);
                this.b.b(11, (p.f247b - (f148u << 1)) + 4);
                this.b.b(9, f148u - 2);
                this.b.a(r.a(89), -1, 1);
                if (this.f217r) {
                    this.b.a(0, r.a(48), 0, 33, true);
                } else if (this.f216q) {
                    this.b.a(0, r.a(48), 0, 32, true);
                } else {
                    this.b.a(0, r.a(48), 0, 18, true);
                }
                String[] strArr2 = {new StringBuffer().append("").append(p).toString()};
                this.b.a(new f(r.a(44, strArr2), -1, this.b, -1));
                strArr2[0] = new StringBuffer().append(f204g).append("/").append(G).toString();
                f fVar = new f(strArr2[0], 102, this.b, -1);
                if (e) {
                    fVar.a(2, 16);
                    fVar.a(strArr2[0], 102);
                }
                this.b.a(fVar);
                strArr2[0] = m43b(f127a / 1000);
                f fVar2 = new f(strArr2[0], 103, this.b, -1);
                if (e) {
                    fVar2.a(2, 16);
                    fVar2.a(strArr2[0], 103);
                }
                this.b.a(fVar2);
                if (this.f219t) {
                    f fVar3 = new f(r.a(42), -1, this.b, -1);
                    fVar3.a(1, 8);
                    fVar3.a(r.a(42), -1);
                    this.b.a(fVar3);
                }
                if (a(13) && !this.f216q && !c(f196f)) {
                    boolean z3 = false;
                    if (this.J > -1) {
                        short s2 = c[this.J];
                        z3 = true;
                        f fVar4 = new f(r.a(8), s2, this.b, -1);
                        if (e) {
                            fVar4.a(2, 0);
                        } else {
                            fVar4.a(2, 16);
                        }
                        fVar4.a(3, 64);
                        fVar4.a(1, 8);
                        fVar4.a(r.a(8), s2);
                        this.b.a(fVar4);
                    }
                    if (this.K > -1) {
                        short s3 = c[this.K];
                        z3 = true;
                        f fVar5 = new f(r.a(7), s3, this.b, -1);
                        if (e) {
                            fVar5.a(2, 0);
                        } else {
                            fVar5.a(2, 16);
                        }
                        fVar5.a(3, 64);
                        fVar5.a(1, 8);
                        fVar5.a(r.a(7), s3);
                        this.b.a(fVar5);
                    }
                    if (!z3) {
                        f fVar6 = new f(r.a(43), -1, this.b, -1);
                        fVar6.a(1, 8);
                        fVar6.a(r.a(43), -1);
                        this.b.a(fVar6);
                    }
                }
                this.f216q = false;
                this.f217r = false;
                this.J = -1;
                this.K = -1;
                this.f219t = false;
                a(this.b, false);
                break;
            case 32:
                this.b.d(36);
                this.b.a(9, -3);
                this.b.b(13, -2);
                this.b.b(6, f145r);
                this.b.b(7, f146s);
                this.b.b(15, 2);
                this.b.b(16, 2);
                this.b.b(12, p.f248c - f147t);
                this.b.b(11, (p.f247b - (f148u << 1)) + 4);
                this.b.b(9, f148u - 2);
                this.b.a(r.a(84), -1, 1);
                this.b.a(0, r.a(48), 0, 18, true);
                this.b.a(new f(r.a(5), -1, this.b, -1));
                break;
            case 33:
                this.b.d(36);
                this.b.a(9, -3);
                this.b.b(13, -2);
                this.b.b(6, f145r);
                this.b.b(7, f146s);
                this.b.b(15, 2);
                this.b.b(16, 2);
                this.b.b(12, p.f248c - f147t);
                this.b.b(11, (p.f247b - (f148u << 1)) + 4);
                this.b.b(9, f148u - 2);
                this.b.a(r.a(85), -1, 1);
                this.b.a(0, r.a(48), 0, 18, true);
                this.b.a(new f(r.a(6), -1, this.b, -1));
                break;
            case 34:
                this.b.a(9, -1);
                this.b.b(13, -1);
                this.b.b(15, 2);
                this.b.b(16, 2);
                this.b.b(11, (p.f247b - f149v) + 4);
                this.b.b(12, p.f248c - f149v);
                this.b.b(4, 64);
                this.b.b(3, 32);
                this.b.b(2, 0);
                this.b.a("", -1, 1);
                this.b.a(0, r.a(48), 0, 35, true);
                if (f187l) {
                    this.b.a(new f(f154b, -1, this.b, -1));
                    f187l = false;
                } else {
                    if (f185a != null) {
                        strA = r.a(f184n[0], f185a);
                        f185a = null;
                    } else {
                        strA = r.a(f184n[0]);
                    }
                    if (strA.endsWith("\n\n")) {
                        strA = strA.substring(0, strA.length() - 2);
                    } else if (strA.startsWith("\n\n")) {
                        strA = strA.substring(2, strA.length());
                    }
                    f154b = strA;
                    this.b.a(new f(strA, -1, this.b, -1));
                }
                break;
        }
        this.f121a = this.b;
        this.b.b();
        p.d(2);
        p.m52c();
    }

    private void b() {
        this.f121a = null;
        p.b();
        p.a(1, "", 1);
        p.d(2);
        p.m52c();
    }

    private static void a(h hVar, boolean z2) {
        boolean z3 = false;
        if (k != 14) {
            if (l < k) {
                z3 = true;
            }
            l = k;
            k++;
            if (m == 0 || z3) {
                m = 650;
            }
            n = 0;
            if (z2) {
                a(hVar);
            }
        }
    }

    private static void a(h hVar) {
        if (b(k)) {
            hVar.a(0, r.a(50), 0);
        } else {
            hVar.a(0, (String) null, 0);
        }
    }

    public static boolean a(h hVar, int i2, int i3, int i4, int i5, int i6) {
        p.b(true);
        Graphics graphicsM53a = p.m53a();
        int iM46a = p.f241a * p.m46a();
        DirectGraphics directGraphics = DirectUtils.getDirectGraphics(graphicsM53a);
        if ((hVar.f60a == 34 || hVar.f60a == 25 || hVar.f60a == 28 || hVar.f60a == 29 || hVar.f60a == 30) && i2 == 1) {
            int[] iArr = q.a;
            int[] iArr2 = q.b;
            iArr[0] = i3;
            iArr2[0] = i4;
            iArr[1] = i3 + i5;
            iArr2[1] = i4;
            iArr[2] = i3 + i5;
            iArr2[2] = i4 + i6;
            iArr[3] = i3;
            iArr2[3] = i4 + i6;
            directGraphics.fillPolygon(iArr, 0, iArr2, 0, 4, 1426063360);
            p.a(i3, i4, 311);
            p.a(i3 + i5, i4, 312);
            p.a(i3, i4 + i6, 309);
            p.a(i3 + i5, i4 + i6, 310);
            a(directGraphics);
            return false;
        }
        if (hVar.f60a != 18) {
            if (hVar.f60a == 25 || hVar.f60a == 28 || hVar.f60a == 29 || hVar.f60a == 30 || hVar.f60a == 15 || hVar.f60a == 34 || i2 != 1) {
                if (i2 == 1) {
                    a(directGraphics);
                }
                if (i2 == 4 || i2 == 2 || i2 == 9) {
                    return false;
                }
                if (hVar.f60a == 25 || hVar.f60a == 28 || hVar.f60a == 29 || hVar.f60a == 30 || hVar.f60a == 34 || i2 != 10) {
                    return true;
                }
                graphicsM53a.setClip(0, 0, p.f247b, p.f248c);
                int i7 = (f151b[(int) ((System.currentTimeMillis() >> 1) % 360)] * 5) / 360;
                p.a(((i3 - 5) - 4) + i7, i4 + (i6 >> 1), 2, 10);
                p.a((((i3 + i5) + 5) + 4) - i7, i4 + (i6 >> 1), 326, 6);
                return false;
            }
            a(graphicsM53a);
            int i8 = p.f247b >> 1;
            int i9 = p.f248c >> 1;
            if (hVar.f60a == 17) {
                int iM65b = p.m65b(332, 0);
                int i10 = iM65b >> 16;
                short s2 = (short) iM65b;
                int iM65b2 = p.m65b(332, 1);
                int i11 = iM65b2 >> 16;
                short s3 = (short) iM65b2;
                int i12 = i8 - 117;
                int i13 = i9 - 157;
                int i14 = (i8 + i11) - i12;
                graphicsM53a.setColor(6570800);
                graphicsM53a.fillRect(i8 + i10, i9 + s2, i11 - i10, s3 - s2);
                p.a(i8, i9, 332);
                graphicsM53a.setColor(5580559);
                graphicsM53a.drawRect(i12 + 2, i13 + 2, i14 - 4, 296);
                graphicsM53a.drawRect(i12 + 3, i13 + 3, i14 - 6, 294);
                graphicsM53a.setColor(3610889);
                graphicsM53a.drawRect(i12, i13, i14, 300);
                graphicsM53a.drawRect(i12 + 1, i13 + 1, i14 - 2, 298);
                p.a(((i8 + i14) - 117) + 2, i13 - 2, 12, 24, 6);
                p.a(((i8 + i14) - 117) + 2, ((i9 + 300) - 157) + 2, 12, 40);
                p.a(i12 - 5, i9 - 75, 15, 6);
                p.a(i12 - 5, i9 + 75, 15, 6);
            } else {
                a(i8, i9, graphicsM53a);
            }
            a(directGraphics);
            return false;
        }
        if (i2 != 1) {
            return false;
        }
        a(graphicsM53a);
        int i15 = p.f247b >> 1;
        int i16 = p.f248c >> 1;
        int iM65b3 = ((short) p.m65b(331, 2)) + i16;
        int iM65b4 = ((short) p.m65b(331, 3)) + i16;
        p.a(-3, 3);
        int iM54a = 10 + (p.m54a(p.f()) * 3);
        if (iM54a > iM65b3) {
            iM65b3 = iM54a + 2;
        }
        a(i15, i16, graphicsM53a);
        if (k != 0) {
            p.a(3, i16, 326, 6);
        }
        if (k != 14) {
            p.a(p.f247b - 3, i16, 2, 10);
        }
        int i17 = 0;
        int i18 = 0;
        if (m < n) {
            int i19 = m + iM46a;
            m = i19;
            if (i19 > n) {
                m = n;
            }
            i17 = k;
            i18 = l;
        } else if (m > n) {
            int i20 = m - iM46a;
            m = i20;
            if (i20 < n) {
                m = n;
            }
            i17 = l;
            i18 = k;
        }
        if (m > 400 && m < 650) {
            int i21 = ((m - 400) << 1) / 250;
            a(i15, i16, i17, iM65b3, iM65b4);
            p.b(i15, i16, 442, i21);
        } else if (m > 400 || m <= 0) {
            a(i15, i16, k, iM65b3, iM65b4);
        } else {
            int i22 = ((i15 - 119) - 239) + 22;
            int i23 = (i15 + 120) - 30;
            int i24 = (i15 - 119) + 22;
            int i25 = (i23 - 25) - i22;
            int i26 = i23 - i24;
            int i27 = ((m * i25) / 400) + i22;
            int i28 = ((m * i26) / 400) + i24;
            int i29 = (i16 - 158) - 3;
            graphicsM53a.setClip(0, 0, i27 + 3, p.f248c);
            a(i15, i16, i17, iM65b3, iM65b4);
            graphicsM53a.setClip(i28 - 2, 0, (p.f247b - i28) + 2, p.f248c);
            a(i15, i16, i18, iM65b3, iM65b4);
            graphicsM53a.setClip(0, 0, p.f247b, p.f248c);
            p.a(i27, i29, 377);
            graphicsM53a.setColor(15394508);
            int i30 = ((i28 - i27) - 12) - 13;
            graphicsM53a.fillRect(i27 + 12, i29, i30, 295);
            graphicsM53a.setColor(0);
            graphicsM53a.fillRect(i27 + 12, i29, i30, 1);
            graphicsM53a.fillRect(i27 + 12, ((i29 + 307) - 1) - 12, i30, 1);
            p.a(i27 + 12 + i30, i29, 378);
            p.a(i15, i16, 376);
        }
        p.a(-3, 3);
        p.b(0, 16742400);
        p.b(1, 0);
        p.a(9, 9, 102);
        String string = new StringBuffer().append(c()).append("/").append(450).toString();
        p.a(string, 0, string.length(), 41, 10, 20);
        a(directGraphics);
        return false;
    }

    private static void a(Graphics graphics) {
        graphics.setColor(4135425);
        graphics.fillRect(0, 0, p.f247b >> 1, p.f248c);
        graphics.setColor(6170113);
        graphics.fillRect(p.f247b >> 1, 0, p.f247b >> 1, p.f248c);
        p.a(0, 0, 4);
        p.a(0, 0, 74);
        p.a(0, 0, 75);
        p.a(0, p.f248c, 3);
    }

    private static int d(int i2) {
        int i3 = -1;
        int i4 = i2 << 2;
        if (f135f[i4] >= f133d[i2 * 3]) {
            i3 = 2;
        } else if (f135f[i4] >= f133d[(i2 * 3) + 1]) {
            i3 = 1;
        } else if (f135f[i4] >= f133d[(i2 * 3) + 2]) {
            i3 = 0;
        }
        return i3;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    private static int m31e(int i2) {
        int i3 = -1;
        int i4 = i2 << 2;
        if (f135f[i4 + 1] <= f134e[i2 * 3]) {
            i3 = 2;
        } else if (f135f[i4 + 1] <= f134e[(i2 * 3) + 1]) {
            i3 = 1;
        } else if (f135f[i4 + 1] <= f134e[(i2 * 3) + 2]) {
            i3 = 0;
        }
        return i3;
    }

    private static void a(int i2, int i3, int i4, int i5, int i6) {
        int iM39b = m39b(i4);
        if (iM39b == 0) {
            p.a(i2, i3, 8);
        } else if (iM39b == 2) {
            p.a(i2, i3, 380);
        }
        p.a(i2, i3, f136g[i4]);
        String[] strArr = new String[1];
        p.a(-3, 1);
        p.b(0, 0);
        if (b(i4)) {
            int iM54a = p.m54a(-3) + 1;
            int iM54a2 = p.m54a(-3) + 23 + 3;
            strArr[0] = "9999";
            String strA = r.a(44, strArr);
            int iA = p.a(-3, strA, 0, strA.length());
            strArr[0] = Integer.toString(0);
            int i7 = i4 << 2;
            if (f135f[i7 + 2] > 0) {
                strArr[0] = new StringBuffer().append("").append((int) f135f[i7 + 2]).toString();
            }
            int i8 = ((p.f247b >> 1) - (iA >> 1)) - 6;
            int iA2 = p.a(-3, "00/00", 0, "00/00".length()) + 23 + 11;
            String strA2 = r.a(44, strArr);
            if (e) {
                p.a(strA2, 0, strA2.length(), i8 + iA, i6, 24);
            } else {
                p.a(strA2, 0, strA2.length(), i8, i6, 20);
            }
            if (!c(i4)) {
                strArr[0] = new StringBuffer().append("").append((int) f135f[i7]).append("/").append(30).toString();
                String str = strArr[0];
                if (e) {
                    p.a(i8 + iA2, i6 + iM54a, 102, 20);
                    p.a(str, 0, str.length(), (i8 - 11) + iA2, i6 + iM54a + 11, 10);
                } else {
                    p.a(i8, i6 + iM54a, 102, 20);
                    p.a(str, 0, str.length(), i8 + 23 + 11, i6 + iM54a + 11, 6);
                }
            }
            if (a(13) && !c(i4)) {
                int iD = d(i4);
                int i9 = iD;
                if (iD > -1) {
                    i9 = c[i9];
                }
                int iM31e = m31e(i4);
                int i10 = iM31e;
                if (iM31e > -1) {
                    i10 = c[i10];
                }
                strArr[0] = m43b((int) f135f[i7 + 1]);
                String str2 = strArr[0];
                if (e) {
                    p.a(i8 + iA2, i6 + iM54a2, 103, 20);
                    p.a(str2, 0, str2.length(), (i8 - 11) + iA2, i6 + iM54a2 + 11, 10);
                } else {
                    p.a(i8, i6 + iM54a2, 103, 20);
                    p.a(str2, 0, str2.length(), i8 + 23 + 11, i6 + iM54a2 + 11, 6);
                }
                int iA3 = p.a(-3, "00:00", 0, "00:00".length()) + 23 + 11;
                if (e) {
                    if (i9 > -1) {
                        p.a(i8, i6 + iM54a, i9, 24);
                    }
                    if (i10 > -1) {
                        p.a(i8, i6 + iM54a2, i10, 12);
                    }
                } else {
                    if (i9 > -1) {
                        p.a(i8 + iA3 + 11, i6 + iM54a, i9, 20);
                    }
                    if (i10 > -1) {
                        p.a(i8 + iA3 + 11, i6 + iM54a2, i10, 20);
                    }
                }
            }
        } else {
            p.a(i2, i3, 149);
            if (c(i4)) {
                int i11 = 0;
                for (int i12 = 0; i12 < f131c.length; i12 += 2) {
                    if (i4 == f131c[i12]) {
                        i11 = f131c[i12 + 1];
                    }
                }
                strArr[0] = new StringBuffer().append("").append(i11).toString();
                String strA3 = r.a(0, strArr);
                int iA4 = p.a(-3, strA3, 0, strA3.length()) + 23 + 5;
                int i13 = (p.f247b >> 1) - (iA4 >> 1);
                int i14 = i13 + iA4;
                if (e) {
                    p.a(i14, i6, 102, 24);
                    p.a(strA3, 0, strA3.length(), i13, i6, 20);
                } else {
                    p.a(i13, i6, 102, 20);
                    p.a(strA3, 0, strA3.length(), i13 + 23 + 5, i6, 20);
                }
            }
        }
        p.a(-2, 3);
        p.b(0, 16742400);
        p.b(1, 0);
        if (c(i4)) {
            strArr[0] = m32a(i4);
            String strA4 = r.a(16, strArr);
            p.a(strA4, 0, strA4.length(), i2, i5 - p.m54a(p.f()), 33);
        } else {
            strArr[0] = m32a(i4);
            String strA5 = r.a(35, strArr);
            p.a(strA5, 0, strA5.length(), i2, i5 - p.m54a(p.f()), 33);
        }
        String strA6 = r.a(h[i4]);
        p.a(strA6, 0, strA6.length(), i2, i5, 33);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static String m32a(int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < f131c.length && i2 >= f131c[i4]; i4 += 2) {
            i3++;
        }
        return c(i2) ? new StringBuffer().append("").append(i3).toString() : new StringBuffer().append("").append((i2 + 1) - i3).toString();
    }

    private static void a(int i2, int i3, Graphics graphics) {
        p.a(i2, i3, 331);
        int iM65b = p.m65b(331, 0);
        int i4 = iM65b >> 16;
        short s2 = (short) iM65b;
        int iM65b2 = p.m65b(331, 1);
        int i5 = iM65b2 >> 16;
        short s3 = (short) iM65b2;
        graphics.setColor(16512995);
        graphics.fillRect(i2 + i5, i3 + s3, i4 - i5, s2 - s3);
        graphics.setColor(0);
        graphics.fillRect((i2 + i5) - 2, i3 + s3, 4, s2 - s3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static final void m33a(int i2) {
        if (z < 5) {
            f184n[z] = i2;
            z++;
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private void m34c() {
        if (f183j || z <= 0) {
            return;
        }
        g(34);
        f186k = true;
        f183j = true;
        for (int i2 = 0; i2 < 4; i2++) {
            f184n[i2] = f184n[i2 + 1];
        }
        z--;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final void m35b(int i2) {
        if (this.f121a == null) {
            if (this.j == 2) {
                e();
                return;
            }
            if (this.j == 3 || this.j != 4) {
                return;
            }
            if (f) {
                if (f123a[f122a] == i2 && (g.a[1] == 0 || g.a[1] == 1)) {
                    byte b = (byte) (f122a + 1);
                    f122a = b;
                    if (b == f123a.length) {
                        g.a[0] = 2;
                        f122a = (byte) 0;
                        f204g = 30;
                    }
                } else {
                    f122a = (byte) 0;
                }
            }
            switch (i2) {
                case 5:
                    f195b = true;
                    break;
                case 20:
                    if (g.a[1] == 0 && g.a[0] != 3) {
                        f201a.f();
                        break;
                    }
                    break;
            }
        }
        h hVar = this.f121a;
        if (hVar.f60a == 18) {
            if (f) {
                if (f123a[f122a] == i2) {
                    byte b2 = (byte) (f122a + 1);
                    f122a = b2;
                    if (b2 == f123a.length) {
                        for (int i3 = 0; i3 < 15; i3++) {
                            f(i3);
                        }
                        f122a = (byte) 0;
                        a(hVar);
                        m41d();
                    }
                } else if (f124b[f122a] == i2) {
                    byte b3 = (byte) (f122a + 1);
                    f122a = b3;
                    if (b3 == f124b.length) {
                        for (int i4 = 0; i4 < 15; i4++) {
                            f(i4);
                            a(i4, (short) 30, (short) 1, (short) 9999);
                        }
                        f122a = (byte) 0;
                        a(hVar);
                        m41d();
                    }
                } else {
                    f122a = (byte) 0;
                }
            }
            switch (i2) {
                case 3:
                    if (k != 0) {
                        boolean z2 = l > k;
                        l = k;
                        k--;
                        if (m == 650 || z2) {
                            m = 0;
                        }
                        n = 650;
                        a(hVar);
                    }
                    break;
                case 4:
                    a(hVar, true);
                    break;
            }
        }
        this.f121a.c(i2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final int m36a(int i2) {
        if (f173h) {
            p.a();
        }
        if (f174i) {
            p.m68c(28, -1);
            f174i = false;
        }
        if (this.f121a != null) {
            this.f121a.b();
            this.f121a.m13c();
            return 0;
        }
        if (this.j == 2 || this.j != 4) {
            return 0;
        }
        if (f195b) {
            g(25);
            p.m69d();
            return 0;
        }
        if (f187l) {
            g(34);
            f186k = true;
            f183j = true;
            return 0;
        }
        f128b += p.f241a;
        f152a = false;
        if (g.a[0] == 0) {
            f201a.f92b = (byte) 0;
            if (g.a[1] != 3) {
                f127a += p.f241a;
            }
            if (g.a[1] == 0) {
                boolean z2 = false;
                if (p.m51a(3)) {
                    f201a.b();
                    z2 = true;
                }
                if (p.m51a(4)) {
                    f201a.c();
                    z2 = true;
                }
                if (p.m51a(15) || p.m51a(12) || p.m51a(1) || p.m51a(7)) {
                    f201a.a(false);
                    z2 = true;
                }
                if (z2) {
                    if (c.f7c != 1) {
                        c.f7c = 0;
                    }
                    c.f6b = 3000;
                }
            } else if (g.a[1] == 1) {
                if (p.m51a(1)) {
                    f202a.c();
                }
                if (p.m51a(2)) {
                    f202a.e();
                }
                if (p.m51a(15) || p.m51a(7)) {
                    f202a.f();
                }
            }
            int i3 = g.a[4];
            i();
            if (g.a[4] == 0 && i3 != 0) {
                f201a.g();
            }
            if (f201a.c.f < f199a.j && g.a[0] == 0) {
                g.a[0] = 1;
            }
            if (f204g == G && c(f196f)) {
                g.a[0] = 2;
            }
            g.a[4] = (int) f201a.f12c;
            g.a[5] = (int) f201a.f10a;
            g.a[6] = (int) f201a.f11b;
            g.a[3] = f201a.f34d;
            int i4 = p.f241a;
            if (H > 0) {
                H -= i4;
                int i5 = I - i4;
                I = i5;
                if (i5 <= 0) {
                    I = Math.abs((f126a.nextInt() % 200) + 300);
                    f214o = true;
                }
                if (H <= 0) {
                    H = 0;
                    I = 0;
                    f214o = false;
                    f215p = !f215p;
                }
                for (int i6 = 0; i6 < u.length; i6++) {
                    if (p.m62a((int) u[i6]) != null) {
                        if ((!f215p || f214o) && (f215p || !f214o)) {
                            if (f175a[i6] != null) {
                                p.a(u[i6], f175a[i6]);
                            }
                        } else if (f176b[i6] != null) {
                            p.a(u[i6], f176b[i6]);
                        }
                    }
                }
            }
        } else if (g.a[0] == 1) {
            p.m68c(33, 1);
            g.a[0] = 3;
            f129c = 3000;
            d = f201a.c.f;
        } else if (g.a[0] == 2) {
            p.m68c(34, 1);
            g.a[0] = 4;
            f129c = 3000;
            f201a.g();
            if (c(f196f)) {
                f201a.f17a = false;
            }
            f155a.a(20, f201a.c.c, f201a.c.f, 740, 0, 1840, 230);
        } else if (g.a[0] == 3) {
            f129c -= p.f241a;
            f201a.e();
            if (f129c <= 0) {
                f201a.a(f205h, f206i);
                f203c = true;
                g.a[0] = 0;
                f201a.a = -16777216;
                p.m68c(d(), -1);
            }
        } else if (g.a[0] == 4) {
            f129c -= p.f241a;
            f201a.a(true);
            i();
            if (f129c <= 0) {
                int iM31e = m31e(f196f);
                int iD = d(f196f);
                short s2 = f135f[(f196f << 2) + 3];
                boolean zA = a(13);
                boolean zM29a = m29a();
                short s3 = (short) (f127a / 1000);
                short s4 = s3;
                if (s3 < 1) {
                    s4 = 1;
                }
                int i7 = (int) (((f204g * 10000) * f130a[f196f]) / s4);
                int i8 = i7;
                if (i7 > 32767) {
                    i8 = 32767;
                }
                p = (short) i8;
                a(f196f, (short) f204g, s4, (short) p);
                if (!c(f196f)) {
                    int i9 = f196f + 1;
                    int i10 = i9;
                    if (c(i9)) {
                        i10++;
                    }
                    if (i10 <= 14 && !b(i10)) {
                        e(i10);
                    }
                }
                int i11 = 0;
                for (int i12 = 0; i12 < f131c.length; i12 += 2) {
                    if (c() >= f131c[i12 + 1]) {
                        int i13 = f131c[i12];
                        if (!b(i13)) {
                            e(i13);
                            i11 = (i12 >> 1) + 1;
                        }
                    }
                }
                if (!zA && a(13)) {
                    this.f216q = true;
                }
                if (!zM29a && m29a()) {
                    this.f217r = true;
                }
                int iM31e2 = m31e(f196f);
                if (iM31e2 > iM31e) {
                    this.J = iM31e2;
                }
                int iD2 = d(f196f);
                if (iD2 > iD) {
                    this.K = iD2;
                }
                if (f135f[(f196f << 2) + 3] > s2) {
                    this.f219t = true;
                }
                m41d();
                if (i11 > 0) {
                    this.f218s = true;
                    f185a = new String[]{new StringBuffer().append("").append(i11).toString()};
                    m33a(1);
                } else {
                    j();
                }
            }
        }
        m34c();
        return 0;
    }

    public final int a(int i2, int i3) {
        Graphics graphicsM53a = p.m53a();
        if (this.j == 2) {
            if (this.C < 0) {
                b(graphicsM53a);
                e();
                return 0;
            }
            graphicsM53a.setColor(f193r[this.C]);
            graphicsM53a.fillRect(0, 0, p.f247b, p.f248c);
            int i4 = f191p[this.C];
            p.a(((p.f247b - p.m64a(i4, 0)) / 2) + p.m64a(i4, 2), ((p.f248c - p.m64a(i4, 1)) / 2) + p.m64a(i4, 3), i4);
            if (System.currentTimeMillis() - this.f189a <= f192q[this.C]) {
                return 0;
            }
            e();
            return 0;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                return 0;
            }
            b(graphicsM53a);
            return 0;
        }
        if (this.j == 4) {
            p.b(true);
            Graphics graphicsM53a2 = p.m53a();
            DirectGraphics directGraphics = DirectUtils.getDirectGraphics(graphicsM53a2);
            graphicsM53a2.setClip(0, 0, x, y);
            int iM39b = m39b(f196f);
            short[] sArr = i;
            short[] sArr2 = f137j;
            short[] sArr3 = f138k;
            short[] sArr4 = f139l;
            int i5 = 5413606;
            int i6 = 7460351;
            if (iM39b == 1) {
                sArr = f140m;
                sArr2 = f141n;
                sArr3 = f142o;
                sArr4 = f143p;
                i5 = 7263689;
                i6 = 10485759;
            } else if (iM39b == 2) {
                sArr = q;
                sArr2 = r;
                sArr3 = s;
                sArr4 = t;
                i5 = 7737588;
                i6 = 131610;
            }
            if (c(f196f)) {
                i5 = 11796669;
                i6 = 16616467;
            }
            int i7 = i5;
            int i8 = i6;
            int i9 = p.f247b;
            int i10 = p.f248c;
            int i11 = p.f248c / 40;
            int i12 = (i7 >> 16) & 255;
            int i13 = (i7 >> 8) & 255;
            int i14 = i7 & 255;
            int i15 = 65536 / i10;
            int i16 = (((i8 >> 16) & 255) - i12) * i15 * i11;
            int i17 = (((i8 >> 8) & 255) - i13) * i15 * i11;
            int i18 = ((i8 & 255) - i14) * i15 * i11;
            int i19 = i12 << 16;
            int i20 = i13 << 16;
            int i21 = i14 << 16;
            int i22 = 0;
            while (true) {
                int i23 = i22;
                if (i23 >= i10) {
                    break;
                }
                a(((i19 >> 16) << 16) + ((i20 >> 16) << 8) + (i21 >> 16), graphicsM53a2);
                graphicsM53a2.fillRect(0, i23 + 0, i9, i11);
                i19 += i16;
                i20 += i17;
                i21 += i18;
                i22 = i23 + i11;
            }
            f126a.setSeed(f196f + 1);
            if (iM39b == 2) {
                a(sArr4, 5, 100, 600, 100, -80, 50, 2, -1, graphicsM53a2);
                a(sArr3, 20, 100, p.m64a((int) sArr3[0], 0), 0, -50, 0, 3, 1380668, graphicsM53a2);
                a(sArr2, 50, 100, p.m64a((int) sArr2[0], 0), 0, -30, 0, 3, 131610, graphicsM53a2);
            } else {
                a(sArr3, 20, 100, 200, 140, -200, 200, 5, -1, graphicsM53a2);
                a(sArr2, 50, 100, 100, 70, -70, 300, 5, -1, graphicsM53a2);
                a(sArr, 80, 100, 150, 100, -70, 300, 5, -1, graphicsM53a2);
            }
            f126a.setSeed(System.currentTimeMillis());
            k.a(f199a, graphicsM53a2, directGraphics);
            graphicsM53a2.setClip(0, 0, p.f247b, p.f248c);
            p.a(-3, 1);
            p.b(0, 0);
            p.a(0, 0, 102);
            int iA = 32 + a(32, 7, f204g, 4, false);
            p.a(iA, 7, 101);
            a(iA + 9, 7, G, 4, false);
            p.a(p.f247b, 0, 103);
            int i24 = f127a / 1000;
            int i25 = i24 / 60;
            int i26 = i24 % 60;
            int i27 = ((p.f247b - 25) - 6) - 1;
            int iA2 = i27 - a(i27, 7, i26, 8, true);
            p.a(iA2, 7, 100, 24);
            a(iA2 - 5, 7, i25, 8, false);
            f214o = false;
        }
        if (this.f121a == null) {
            return 0;
        }
        this.f121a.m14d();
        return 0;
    }

    public static void a(String str, int i2, int i3, int i4, int i5) {
        if (i2 == 1) {
            p.a(i3, i4, (i5 | 16) == 16 ? 151 : 150, i5);
            return;
        }
        p.a(-3, 3);
        p.b(0, 16742400);
        p.b(1, 0);
        p.a(str, 0, str.length(), i3, i4, i5);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static int m37b() {
        return p.m54a(-3) + 4;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public final void m38c(int i2) {
        if (i2 == 1) {
            p.e(9);
            p.e(14);
            p.e(15);
            p.e(37);
            p.e(36);
            p.e(-1);
            p.e(-2);
            p.e(-3);
            p.a(0);
        }
        if (i2 == 3 && this.j == 4) {
            f195b = true;
            if (f183j) {
                f187l = true;
                f183j = false;
                b();
            } else {
                if (f187l) {
                    return;
                }
                f154b = null;
            }
        }
    }

    public final int b(int i2, int i3) {
        if (i2 != 17 && i2 != 25) {
            o = 0;
        }
        switch (i2) {
            case 0:
                p.a(2);
                return 0;
            case 1:
                if (i3 >= 0 && i3 < f190o.length) {
                    if (i3 == 0) {
                        this.C = -1;
                        this.j = 2;
                    }
                    p.e(f190o[i3]);
                    return i3 + 1;
                }
                if (i3 != f190o.length) {
                    return 0;
                }
                f();
                if (p.m67c()) {
                    p.g(0);
                }
                byte[] bArrA = p.a("game");
                int i4 = 0;
                if (bArrA == null) {
                    for (int i5 = 0; i5 < f135f.length; i5++) {
                        f135f[i5] = 0;
                    }
                    e(0);
                    return 0;
                }
                for (int i6 = 0; i6 < f135f.length; i6++) {
                    int i7 = i4;
                    int i8 = i4 + 1;
                    i4 = i8 + 1;
                    f135f[i6] = (short) (((bArrA[i7] & 255) << 8) | (bArrA[i8] & 255));
                }
                if (a(13)) {
                    return 0;
                }
                for (int i9 = 14; i9 >= 0; i9--) {
                    if (b(i9) && !c(i9)) {
                        k = i9;
                        return 0;
                    }
                }
                return 0;
            case 2:
                if (i3 == 0) {
                    return 1;
                }
                if (i3 == 1) {
                    return 2;
                }
                if (i3 != 2) {
                    return 0;
                }
                if (this.f121a != null && this.f121a.f60a != 14) {
                    g(19);
                    return 0;
                }
                p.a(true);
                p.a(1);
                return 0;
            case 3:
            case 4:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            default:
                return 0;
            case 5:
                if (i3 == 0) {
                    p.m69d();
                    f();
                    return 1;
                }
                if (i3 != 1) {
                    return 0;
                }
                this.j = 3;
                g(A);
                p.m68c(28, -1);
                return 0;
            case 6:
            case 15:
                if (i3 != 0) {
                    if (i3 != 1) {
                        return 0;
                    }
                    if (!this.f194n) {
                        this.f194n = true;
                        f195b = false;
                        g();
                    }
                    this.j = 4;
                    b();
                    if (f195b) {
                        return 0;
                    }
                    p.m68c(d(), -1);
                    return 0;
                }
                p.m69d();
                p.f(10);
                p.f(13);
                p.e((int) v[f196f]);
                p.e((int) v[15]);
                p.e(2);
                p.e(1);
                p.e(6);
                p.e(5);
                p.e(24);
                p.e(0);
                p.e(3);
                p.e(26);
                p.e(20);
                p.e(19);
                p.e(16);
                p.e(25);
                p.e(27);
                p.e(21);
                p.e(23);
                p.e(22);
                int iM39b = m39b(f196f);
                if (iM39b == 0) {
                    p.e(12);
                    p.e(17);
                    p.e(18);
                }
                if (iM39b == 1) {
                    p.e(11);
                    p.e(17);
                    p.e(18);
                }
                if (iM39b == 2) {
                    p.e(8);
                    p.e(4);
                    p.e(17);
                }
                Image imageCreateImage = Image.createImage(c.f5b[0] * 3, c.f5b[0] * 3);
                f177a = imageCreateImage;
                f178a = imageCreateImage.getGraphics();
                f179a = new int[f177a.getWidth() * f177a.getHeight()];
                Image imageCreateImage2 = Image.createImage(112, 26);
                f180b = imageCreateImage2;
                f181b = imageCreateImage2.getGraphics();
                f182b = new int[f180b.getWidth() * f180b.getHeight()];
                return 1;
            case 11:
                for (int i10 = 0; i10 < f135f.length; i10++) {
                    if ((i10 + 1) % 4 != 0) {
                        f135f[i10] = 0;
                    }
                }
                e(0);
                k = 0;
                m41d();
                this.f194n = false;
                g(18);
                return 0;
            case 21:
            case 22:
                o = this.b.m7a();
                g(i2);
                return 0;
            case 27:
                return 0;
            case 36:
                if (i3 == 0) {
                    p.f(f190o[f190o.length - 1]);
                    return 1;
                }
                if (i3 != 1) {
                    return 0;
                }
                this.j = 3;
                p.m68c(28, -1);
                g(17);
                return 0;
        }
    }

    private static int d() {
        int i2 = 31;
        if (m39b(f196f) == 1) {
            i2 = 30;
        }
        if (m39b(f196f) == 0) {
            i2 = 29;
        }
        if (f196f == 4 || f196f == 9 || f196f == 14) {
            i2 = 35;
        }
        if (f196f == 3 || f196f == 8 || f196f == 13) {
            i2 = 32;
        }
        return i2;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static int m39b(int i2) {
        int i3 = 2;
        if (i2 <= 9) {
            i3 = 1;
        }
        if (i2 <= 4) {
            i3 = 0;
        }
        return i3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x00f3  */
    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public final void m40d(int i2) {
        if (i2 != 17 && i2 != 25) {
            o = 0;
        }
        switch (i2) {
            case 2:
            case 5:
            case 6:
            case 11:
            case 15:
            case 21:
            case 22:
            case 27:
                p.a(i2);
                break;
            case 7:
                if (b(k)) {
                    m = n;
                    this.f194n = false;
                    f196f = k;
                    p.a(6);
                }
                break;
            case 8:
                f195b = false;
                b();
                if (!f195b) {
                    p.m68c(d(), -1);
                }
                break;
            case 9:
                p.a();
                break;
            case 10:
            case 20:
            case 28:
            case 29:
            case 30:
                o = this.b.m7a();
                g(i2);
                break;
            case 17:
            case 18:
            case 19:
            case 23:
            case 24:
            case 25:
            case 26:
            case 31:
            case 32:
            case 33:
                g(i2);
                break;
            case 35:
                f183j = false;
                b();
                if (this.f218s) {
                    this.f218s = false;
                    j();
                }
                break;
            case 37:
                h();
                if (b(k)) {
                    m = n;
                    this.f194n = false;
                    f196f = k;
                    p.a(6);
                }
                break;
            case 38:
                try {
                    f174i = true;
                    p.m69d();
                    if (p.f271a.platformRequest(f125a)) {
                        f173h = true;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    private static void m41d() {
        byte[] bArr = new byte[f135f.length << 1];
        for (int i2 = 0; i2 < f135f.length; i2++) {
            bArr[i2 << 1] = (byte) (f135f[i2] >> 8);
            bArr[(i2 << 1) + 1] = (byte) f135f[i2];
        }
        p.a("game", bArr);
    }

    private void b(Graphics graphics) {
        if (!f188m) {
            graphics.setColor(16777215);
            graphics.fillRect(0, 0, p.f247b, p.f248c);
            return;
        }
        graphics.setColor(7352325);
        graphics.fillRect(0, 0, p.f247b, p.f248c);
        graphics.setColor(0);
        graphics.fillRect((p.f247b - 60) / 2, (p.f248c - 10) / 2, 60, 10);
        graphics.setColor(4660480);
        graphics.fillRect(((p.f247b - 60) / 2) + 1, ((p.f248c - 10) / 2) + 1, 58, 8);
        graphics.setColor(11460924);
        graphics.fillRect(((p.f247b - 60) / 2) + 1, ((p.f248c - 10) / 2) + 1, ((60 * this.B) / 20) - 2, 8);
        this.B++;
        if (this.B > 20) {
            this.B = 0;
        }
    }

    private void e() {
        if (this.C + 1 >= f190o.length) {
            p.a(36);
            return;
        }
        if (p.m56b(f190o[this.C + 1])) {
            f188m = true;
            this.C++;
            this.f189a = System.currentTimeMillis();
            if (this.C - 1 > -1) {
                p.f(f190o[this.C - 1]);
            }
        }
    }

    private static void f() {
        f177a = null;
        f178a = null;
        f179a = null;
        f180b = null;
        f181b = null;
        f182b = null;
        q.a = null;
        q.b = null;
        f199a = null;
        k.f106a = null;
        f201a = null;
        f200a = null;
        f202a = null;
        f175a = null;
        f176b = null;
        p.f(2);
        p.f(1);
        p.f(6);
        p.f(5);
        p.f(24);
        p.f(0);
        p.f(3);
        p.f(26);
        p.f(20);
        p.f(19);
        p.f(16);
        p.f(25);
        p.f(22);
        p.f(27);
        p.f(21);
        p.f(23);
        int iM39b = m39b(f196f);
        if (iM39b == 0) {
            p.f(12);
            p.f(17);
            p.f(18);
        }
        if (iM39b == 1) {
            p.f(11);
            p.f(17);
            p.f(18);
        }
        if (iM39b == 2) {
            p.f(8);
            p.f(4);
        }
        p.e(10);
        p.e(13);
    }

    private static void g() {
        p.b(2);
        p.c(150 / p.m46a());
        for (int i2 = 0; i2 < 5; i2++) {
            f184n[i2] = -1;
        }
        z = 0;
        f183j = false;
        f187l = false;
        f207d = m29a();
        k.p = 90;
        k.q = 140;
        f127a = 0;
        f128b = 0;
        f204g = 0;
        p = 0;
        f183j = false;
        f152a = false;
        f186k = false;
        k.f103g.c = p.f247b << 15;
        k.f103g.f = p.f248c << 15;
        byte[] bArr = (byte[]) p.m55a((int) v[15]);
        f198a = new k[k.m25a(bArr, 8)];
        int i3 = 8 + 6 + 1;
        byte b = bArr[14];
        short s2 = 0;
        int i4 = 0;
        while (b != 127) {
            short sM25a = k.m25a(bArr, i3);
            int i5 = i3 + 2;
            switch (b) {
                case 4:
                    q qVar = new q();
                    qVar.a(s2);
                    qVar.a(bArr, i5);
                    if (qVar.f282a > i4) {
                        i4 = qVar.f282a;
                    }
                    short s3 = s2;
                    s2 = (short) (s2 + 1);
                    f198a[s3] = qVar;
                    break;
            }
            int i6 = i5 + sM25a;
            i3 = i6 + 1;
            b = bArr[i6];
        }
        int i7 = i4;
        byte[] bArr2 = (byte[]) p.m55a((int) v[f196f]);
        if (bArr2 == null) {
            return;
        }
        int iM25a = k.m25a(bArr2, 8);
        D = iM25a;
        f197b = new k[iM25a];
        int iM25a2 = k.m25a(bArr2, 12);
        E = iM25a2;
        f200a = new g[iM25a2];
        int i8 = 8 + 6 + 1;
        byte b2 = bArr2[14];
        short s4 = 0;
        int i9 = 0;
        G = 0;
        while (b2 != 127) {
            short sM25a2 = k.m25a(bArr2, i8);
            int i10 = i8 + 2;
            switch (b2) {
                case 4:
                    q qVar2 = new q();
                    qVar2.a(s4);
                    qVar2.a(bArr2, i10);
                    if (qVar2.f282a > i7) {
                        i7 = qVar2.f282a;
                    }
                    short s5 = s4;
                    s4 = (short) (s4 + 1);
                    f197b[s5] = qVar2;
                    break;
                case 5:
                case 7:
                default:
                    f197b[s4] = new k();
                    f197b[s4].a(s4);
                    short s6 = s4;
                    s4 = (short) (s4 + 1);
                    f197b[s6].a(bArr2, i10);
                    break;
                case 6:
                    g gVar = new g();
                    gVar.a(s4);
                    gVar.a(bArr2, i10);
                    short s7 = s4;
                    s4 = (short) (s4 + 1);
                    f197b[s7] = gVar;
                    int i11 = i9;
                    i9++;
                    f200a[i11] = gVar;
                    break;
                case 8:
                    c cVar = new c(true);
                    f201a = cVar;
                    cVar.a(s4);
                    f201a.a(bArr2, i10);
                    f201a.mo24a();
                    short s8 = s4;
                    s4 = (short) (s4 + 1);
                    f197b[s8] = f201a;
                    f205h = f201a.c.c;
                    f206i = f201a.c.f;
                    break;
                case 9:
                    f197b[s4] = new s();
                    f197b[s4].a(s4);
                    f197b[s4].a(bArr2, i10);
                    short s9 = s4;
                    s4 = (short) (s4 + 1);
                    f197b[s9].mo24a();
                    break;
                case 10:
                    i iVar = new i();
                    iVar.a(s4);
                    iVar.a(bArr2, i10);
                    iVar.mo24a();
                    if (iVar.a > i7) {
                        i7 = iVar.a;
                    }
                    short s10 = s4;
                    s4 = (short) (s4 + 1);
                    f197b[s10] = iVar;
                    break;
                case 11:
                    l lVar = new l();
                    lVar.a(s4);
                    lVar.a(bArr2, i10);
                    lVar.mo24a();
                    short s11 = s4;
                    s4 = (short) (s4 + 1);
                    f197b[s11] = lVar;
                    break;
                case 12:
                    e eVar = new e();
                    eVar.a(s4);
                    eVar.a(bArr2, i10);
                    eVar.mo24a();
                    short s12 = s4;
                    s4 = (short) (s4 + 1);
                    f197b[s12] = eVar;
                    break;
                case 13:
                    a aVar = new a();
                    aVar.a(s4);
                    aVar.a(bArr2, i10);
                    aVar.mo24a();
                    short s13 = s4;
                    s4 = (short) (s4 + 1);
                    f197b[s13] = aVar;
                    G++;
                    break;
                case 14:
                    c cVar2 = new c(false);
                    cVar2.a(s4);
                    cVar2.a(bArr2, i10);
                    cVar2.mo24a();
                    short s14 = s4;
                    s4 = (short) (s4 + 1);
                    f197b[s14] = cVar2;
                    break;
                case 15:
                    m mVar = new m();
                    mVar.a(s4);
                    mVar.a(bArr2, i10);
                    mVar.mo24a();
                    short s15 = s4;
                    s4 = (short) (s4 + 1);
                    f197b[s15] = mVar;
                    G++;
                    break;
            }
            int i12 = i10 + sM25a2;
            i8 = i12 + 1;
            b2 = bArr2[i12];
        }
        k.a(f197b);
        f199a = f197b[0];
        f197b = null;
        a aVar2 = new a();
        f153a = aVar2;
        short s16 = (short) (s4 + 1);
        aVar2.a(s4);
        a aVar3 = f153a;
        aVar3.b(f199a);
        aVar3.c.a = 65536;
        aVar3.c.b = 0;
        aVar3.c.c = Integer.MAX_VALUE;
        aVar3.c.d = 0;
        aVar3.c.e = 65536;
        aVar3.c.f = Integer.MAX_VALUE;
        aVar3.b.a(aVar3.c);
        aVar3.mo24a();
        short s17 = (short) (s16 + 1);
        f157c.a(s16);
        f157c.c(f199a);
        short s18 = (short) (s17 + 1);
        f156b.a(s17);
        f156b.c(f199a);
        short s19 = (short) (s18 + 1);
        f159e.a(s18);
        f159e.c(f199a);
        short s20 = (short) (s19 + 1);
        f160f.a(s19);
        f160f.c(f199a);
        short s21 = (short) (s20 + 1);
        f161g.a(s20);
        f161g.c(f199a);
        short s22 = (short) (s21 + 1);
        f155a.a(s21);
        f155a.c(f199a);
        short s23 = (short) (s22 + 1);
        f158d.a(s22);
        f158d.c(f199a);
        f162h.a(s23);
        f162h.c(f199a);
        f171i.a((short) (s23 + 1));
        f171i.c(f199a);
        int i13 = i7;
        q.a = new int[i13];
        q.b = new int[i13];
        int[] iArr = new int[73];
        g.a = iArr;
        iArr[1] = 0;
        g.a[0] = 0;
        g.a[2] = 0;
        g.a[7] = 0;
        p.f(v[f196f]);
        p.f(v[15]);
        k.f106a = f201a;
        k.m();
        F = k.f101f.f;
        H = 0;
        I = 0;
        f214o = false;
        f215p = false;
        try {
            f175a = new Image[u.length];
            f176b = new Image[u.length];
            for (int i14 = 0; i14 < u.length; i14++) {
                if (p.m62a((int) u[i14]) != null) {
                    f175a[i14] = p.m62a((int) u[i14]);
                    f176b[i14] = Image.createImage(f175a[i14]);
                    int[] iArr2 = new int[f176b[i14].getWidth() * f176b[i14].getHeight()];
                    f176b[i14].getRGB(iArr2, 0, f176b[i14].getWidth(), 0, 0, f176b[i14].getWidth(), f176b[i14].getHeight());
                    for (int i15 = 0; i15 < iArr2.length; i15++) {
                        int i16 = iArr2[i15] >>> 24;
                        int i17 = (iArr2[i15] >> 16) & 255;
                        int i18 = (iArr2[i15] >> 8) & 255;
                        int i19 = iArr2[i15] & 255;
                        iArr2[i15] = (i16 << 24) + (((i18 + i19) >> 1) << 16) + (((i17 + i19) >> 1) << 8) + ((i17 + i18) >> 1);
                    }
                    f176b[i14] = Image.createRGBImage(iArr2, f176b[i14].getWidth(), f176b[i14].getHeight(), true);
                }
            }
        } catch (Exception unused) {
        }
        f156b.f225a = -1;
        f157c.f225a = -1;
        f159e.f225a = -1;
        f160f.f225a = -1;
        f161g.f225a = -1;
        f155a.f225a = -1;
        f158d.f225a = -1;
        f162h.f225a = -1;
        f171i.f225a = -1;
        f201a.a = -16777216;
        boolean z2 = true;
        for (int i20 = 0; i20 < f131c.length; i20 += 2) {
            if (a(f131c[i20])) {
                z2 = false;
            }
        }
        if (z2 && c(f196f)) {
            m33a(11);
        }
        c.f7c = 0;
        c.f6b = 3000;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static int m42c(int i2) {
        if ((f215p && !f214o) || (!f215p && f214o)) {
            int i3 = (i2 >> 16) & 255;
            int i4 = (i2 >> 8) & 255;
            int i5 = i2 & 255;
            int i6 = (i4 + i5) >> 1;
            int i7 = (i3 + i5) >> 1;
            i2 = ((i2 >>> 24) << 24) + (i6 << 16) + (i7 << 8) + ((i3 + i4) >> 1);
        }
        return i2;
    }

    private static void a(int i2, Graphics graphics) {
        if ((f215p && !f214o) || (!f215p && f214o)) {
            int i3 = (i2 >> 16) & 255;
            int i4 = (i2 >> 8) & 255;
            int i5 = i2 & 255;
            int i6 = (i4 + i5) >> 1;
            int i7 = (i3 + i5) >> 1;
            i2 = (i6 << 16) + (i7 << 8) + ((i3 + i4) >> 1);
        }
        graphics.setColor(i2);
    }

    private static void a(short[] sArr, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, Graphics graphics) {
        f208s[0] = 0;
        f209t[0] = i6 + (i7 != 0 ? f126a.nextInt() % i7 : 0);
        for (int i10 = 1; i10 < i8 + 1; i10++) {
            f208s[i10] = f208s[i10 - 1] + (i5 != 0 ? Math.abs(f126a.nextInt() % i5) : 0) + i4;
            int iNextInt = 0;
            if (i7 != 0) {
                iNextInt = f126a.nextInt() % i7;
            }
            f209t[i10] = i6 + iNextInt;
            f210u[i10] = Math.abs(f126a.nextInt() % sArr.length);
        }
        int i11 = f208s[i8];
        int i12 = i11 - (((((((k.f101f.c >> 16) + 33000) * k.f103g.a) >> 16) * i2) / 100) % i11);
        int i13 = ((((((k.f101f.f - F) >> 16) * k.f103g.a) >> 16) * i2) / 100) + p.f248c;
        for (int i14 = 0; i14 < i8; i14++) {
            if (i14 < 2) {
                p.a(i12 + f208s[i14], i13 + f209t[i14], sArr[f210u[i14]]);
            }
            if (i14 > 2) {
                p.a((i12 + f208s[i14]) - (i11 << 1), i13 + f209t[i14], sArr[f210u[i14]]);
            }
            p.a((i12 + f208s[i14]) - i11, i13 + f209t[i14], sArr[f210u[i14]]);
        }
        if (i9 != -1) {
            a(i9, graphics);
            graphics.fillRect(0, i13 + f209t[0], p.f247b, p.f248c - (i13 + f209t[0]));
        }
    }

    private static void a(DirectGraphics directGraphics) {
        int iC = p.c();
        int i2 = p.f247b;
        int i3 = p.f248c - iC;
        int[] iArr = f211v;
        int[] iArr2 = f212w;
        iArr[0] = 0;
        iArr2[0] = i3;
        iArr[1] = i2 + 0;
        iArr2[1] = i3;
        iArr[2] = i2 + 0;
        iArr2[2] = i3 + iC;
        iArr[3] = 0;
        iArr2[3] = i3 + iC;
        directGraphics.fillPolygon(iArr, 0, iArr2, 0, 4, 1426063360);
    }

    private static int a(int i2, int i3, int i4, int i5, boolean z2) {
        int iM64a = 0;
        boolean z3 = i4 < 10 && z2;
        int i6 = i5 == 4 ? 0 : 1;
        for (int i7 = i6; i7 < 2; i7++) {
            if (i4 == 0) {
                if (i7 == 1) {
                    p.a(i2, 7, f213w[0], 24);
                }
                iM64a += p.m64a((int) f213w[0], 0);
            } else {
                while (i4 != 0) {
                    short s2 = f213w[i4 % 10];
                    if (i7 == 1) {
                        p.a(i2 - iM64a, 7, s2, 24);
                    }
                    i4 /= 10;
                    iM64a += p.m64a((int) s2, 0);
                }
            }
            if (i7 == 0) {
                i2 += iM64a;
                iM64a = 0;
                i4 = i4;
            }
        }
        if (z3) {
            p.a(i2 - iM64a, 7, f213w[0], 24);
            iM64a += p.m64a((int) f213w[0], 0);
        }
        return iM64a;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private static String m43b(int i2) {
        int i3 = i2 / 60;
        int i4 = i2 % 60;
        return i4 < 10 ? new StringBuffer().append(i3).append(":").append("0").append(i4).toString() : new StringBuffer().append(i3).append(":").append(i4).toString();
    }

    private static void h() {
        for (int i2 = 0; i2 < u.length; i2++) {
            if (p.m62a((int) u[i2]) != null && f175a[i2] != null) {
                p.a(u[i2], f175a[i2]);
            }
        }
    }

    private static void i() {
        if (f186k) {
            g.a(f200a);
            f186k = false;
            return;
        }
        f199a.l();
        k kVarM19a = f199a;
        while (true) {
            k kVar = kVarM19a;
            if (kVar == null) {
                break;
            }
            kVar.d();
            kVarM19a = kVar.m19a(f199a);
        }
        g.a(f200a, f201a);
        int i2 = g.a[7];
        g.a(f200a);
        if (g.a[7] != i2) {
            f214o = false;
            H = 2000;
            I = 0;
        }
        k kVarM19a2 = f199a;
        while (true) {
            k kVar2 = kVarM19a2;
            if (kVar2 == null) {
                break;
            }
            kVar2.a(f199a);
            kVarM19a2 = kVar2.m19a(f199a);
        }
        if (!f203c) {
            k.b(false);
            return;
        }
        k.n = 0;
        k.o = 0;
        k.b(true);
        f203c = false;
    }

    private void j() {
        h();
        this.f194n = false;
        p.a(5);
        A = 31;
        g.a[0] = 0;
    }

    static {
        boolean zEquals = r.a(91).equals("1");
        e = zEquals;
        p.f228a = zEquals;
        f123a = new byte[]{10, 10, 10};
        f124b = new byte[]{11, 11, 11};
        String appProperty = p.f271a.getAppProperty("Cheats");
        if (appProperty == null || !appProperty.equals("On")) {
            f = false;
        } else {
            f = true;
        }
        String appProperty2 = p.f271a.getAppProperty("more_games_status");
        if (appProperty2 == null || !(appProperty2.equals("on") || appProperty2.equals("On"))) {
            g = false;
        } else {
            g = true;
        }
        f125a = p.f271a.getAppProperty("more_games_url");
        c = new short[]{314, 315, 389};
        f126a = new Random(System.currentTimeMillis());
        k = 0;
        l = 0;
        m = 0;
        n = 0;
        o = 0;
        f130a = new float[]{0.937f, 0.969f, 0.659f, 0.937f, 1.412f, 0.969f, 2.121f, 1.298f, 1.298f, 1.011f, 1.298f, 1.921f, 1.298f, 0.712f, 1.195f};
        f131c = new int[]{4, 60, 9, 200, 14, 400};
        f132d = new int[]{3, 8};
        f133d = new short[]{30, 29, 26, 30, 28, 26, 30, 25, 21, 30, 25, 20, 30, 30, 30, 30, 28, 25, 30, 28, 22, 30, 27, 20, 30, 27, 24, 30, 30, 30, 30, 29, 27, 30, 28, 19, 30, 25, 20, 30, 25, 20, 30, 30, 30};
        f134e = new short[]{30, 40, 50, 36, 45, 55, 35, 40, 48, 32, 42, 50, 9999, 9999, 9999, 34, 45, 60, 75, 85, 95, 42, 46, 55, 45, 55, 65, 9999, 9999, 9999, 45, 50, 58, 60, 70, 80, 48, 54, 60, 24, 34, 44, 9999, 9999, 9999};
        f135f = new short[60];
        f136g = new short[]{359, 363, 364, 365, 328, 366, 367, 368, 369, 329, 370, 360, 361, 362, 330};
        h = new short[]{20, 24, 25, 26, 32, 27, 28, 29, 30, 33, 31, 21, 22, 23, 34};
        i = new short[]{388};
        f137j = new short[]{251};
        f138k = new short[]{252};
        f139l = new short[0];
        f140m = new short[]{373};
        f141n = new short[]{161};
        f142o = new short[]{159, 160};
        f143p = new short[0];
        q = new short[]{352};
        r = new short[]{113};
        s = new short[]{114};
        t = new short[]{353};
        u = new short[]{388, 373, 145, 313, 265, 157, 174, 55, 345, 243, 78, 317, 176, 267};
        v = new short[]{39, 40, 41, 42, 51, 43, 44, 45, 46, 52, 47, 48, 49, 50, 53, 54};
        w = 0;
        f150e = 0;
        x = p.f247b;
        y = p.f248c;
        f144q = 129;
        f145r = 40;
        f146s = 5;
        f147t = 56;
        f148u = 20;
        f149v = 40;
        f151b = new short[360];
        m30a();
        f163e = new int[]{536};
        f164f = new int[]{526, 516, 531, 521};
        f165g = new int[]{390, 420};
        f166h = new int[]{420, 426};
        f167i = new int[]{414, 396, 420};
        f168j = new int[]{420, 426, 402, 408};
        f169k = new int[]{420, 426};
        f170l = new int[]{390, 414, 396};
        f157c = new o(150, 0, 80, 0, 0, 0, 1, f163e, 4000, 7);
        f156b = new o(20, 0, -200, 0, 0, 0, 0, f164f, 800, 7);
        f159e = new o(10, 0, 0, 0, 0, 30, 2, f165g, 800, -1);
        f160f = new o(50, 0, 0, 0, 0, 85, 3, f166h, 540, -2);
        f161g = new o(50, 0, 0, 0, 0, 35, 4, f167i, 1840, -3);
        f155a = new o(20, 0, 0, 0, 0, 35, 4, f168j, 1840, -4);
        f158d = new o(10, 0, 0, 0, 0, 0, 6, f169k, 1000, -5);
        f162h = new o(24, 0, 0, 0, 0, 35, 4, f170l, 2040, -6);
        f172m = new int[]{437, 432};
        f171i = new o(150, 0, 0, 0, 0, 0, 7, f172m, 2000, 15);
        f173h = false;
        f174i = false;
        f184n = new int[5];
        f185a = null;
        f187l = false;
        A = 17;
        f188m = false;
        f190o = new int[]{7};
        f191p = new int[]{1};
        f192q = new int[]{3000};
        f193r = new int[]{16777215};
        f203c = false;
        f208s = new int[10];
        f209t = new int[10];
        f210u = new int[10];
        f211v = new int[4];
        f212w = new int[4];
        f213w = new short[]{90, 91, 92, 93, 94, 95, 96, 97, 98, 99};
    }
}
