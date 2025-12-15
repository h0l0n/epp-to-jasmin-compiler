.class public bucles_y_condicionales
.super java/lang/Object

.method public <init>()V
    aload_0
    invokespecial java/lang/Object/<init>()V
    return
.end method

.method public static main([Ljava/lang/String;)V
    .limit stack 64
    .limit locals 64

getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "===== START TEST SUITE ====="
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "\n--- [1] SETUP ---"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

ldc 5
istore 0 	 ; a

ldc 3
istore 1 	 ; b

getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "a,b inicializados"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 0
invokevirtual java/io/PrintStream/println(I)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 1
invokevirtual java/io/PrintStream/println(I)V

getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "\n--- [2] IF SIMPLE (a > b) ---"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

iload 0
iload 1
if_icmpgt ICMP_TRUE1
    iconst_0
    goto ICMP_END1

ICMP_TRUE1:
    iconst_1

ICMP_END1:

ifeq IF_END0
getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "(a > b) == true"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 0
invokevirtual java/io/PrintStream/println(I)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 1
invokevirtual java/io/PrintStream/println(I)V


IF_END0:

getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "\n--- [3] IF-ELSE (a < b) ---"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

iload 0
iload 1
if_icmplt ICMP_TRUE3
    iconst_0
    goto ICMP_END3

ICMP_TRUE3:
    iconst_1

ICMP_END3:

ifeq IF_FALSE2
getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "THEN (NO deberia salir)"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 0
invokevirtual java/io/PrintStream/println(I)V


goto IF_END2

IF_FALSE2:
getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "ELSE (deberia salir)"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 1
invokevirtual java/io/PrintStream/println(I)V



IF_END2:

getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "\n--- [4] NESTED IF ---"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

iload 0
iload 1
if_icmpgt ICMP_TRUE5
    iconst_0
    goto ICMP_END5

ICMP_TRUE5:
    iconst_1

ICMP_END5:

ifeq IF_END4
getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "Primer IF OK"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

iload 1
iload 0
if_icmplt ICMP_TRUE7
    iconst_0
    goto ICMP_END7

ICMP_TRUE7:
    iconst_1

ICMP_END7:

ifeq IF_END6
getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "Segundo IF OK"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V


IF_END6:


IF_END4:

getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "\n--- [5] WHILE (3 iteraciones) ---"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

ldc 0
istore 2 	 ; i

WHILE_START8:
    iload 2
ldc 3
if_icmplt ICMP_TRUE9
    iconst_0
    goto ICMP_END9

ICMP_TRUE9:
    iconst_1

ICMP_END9:

    ifeq WHILE_END8
    getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "WHILE tick (i):"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 2
invokevirtual java/io/PrintStream/println(I)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 2
ldc 10
iadd

invokevirtual java/io/PrintStream/println(I)V

iload 2
ldc 1
iadd

istore 2 	 ; i


    goto WHILE_START8
WHILE_END8:

getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "WHILE terminado"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "\n--- [6] WHILE + IF (even/odd) ---"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

ldc 0
istore 3 	 ; j

WHILE_START10:
    iload 3
ldc 6
if_icmplt ICMP_TRUE11
    iconst_0
    goto ICMP_END11

ICMP_TRUE11:
    iconst_1

ICMP_END11:

    ifeq WHILE_END10
    iload 3
ldc 2
idiv

ldc 2
imul

iload 3
if_icmpeq ICMP_TRUE13
    iconst_0
    goto ICMP_END13

ICMP_TRUE13:
    iconst_1

ICMP_END13:

ifeq IF_FALSE12
getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "EVEN j:"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 3
invokevirtual java/io/PrintStream/println(I)V


goto IF_END12

IF_FALSE12:
getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "ODD j:"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 3
invokevirtual java/io/PrintStream/println(I)V



IF_END12:

iload 3
ldc 1
iadd

istore 3 	 ; j


    goto WHILE_START10
WHILE_END10:

getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "WHILE even/odd terminado"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "\n--- [7] FOR (k=0..3) ---"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

; declaracion
ldc 0
istore 4 	 ; k

FOR_START14:
; comparacion
iload 4
ldc 4
if_icmplt ICMP_TRUE15
    iconst_0
    goto ICMP_END15

ICMP_TRUE15:
    iconst_1

ICMP_END15:

ifeq FOR_END14

; bloque
getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "FOR tick (k):"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 4
invokevirtual java/io/PrintStream/println(I)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 4
ldc 10
imul

invokevirtual java/io/PrintStream/println(I)V


iload 4
ldc 1
iadd

istore 4 	 ; k

goto FOR_START14
FOR_END14:

getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "FOR terminado"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "\n--- [8] FOR + IF (m==2) ---"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

; declaracion
ldc 0
istore 5 	 ; m

FOR_START16:
; comparacion
iload 5
ldc 5
if_icmplt ICMP_TRUE17
    iconst_0
    goto ICMP_END17

ICMP_TRUE17:
    iconst_1

ICMP_END17:

ifeq FOR_END16

; bloque
getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "m:"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 5
invokevirtual java/io/PrintStream/println(I)V

iload 5
ldc 2
if_icmpeq ICMP_TRUE19
    iconst_0
    goto ICMP_END19

ICMP_TRUE19:
    iconst_1

ICMP_END19:

ifeq IF_FALSE18
getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "m==2 (rama THEN), m+100:"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V


goto IF_END18

IF_FALSE18:
getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "m!=2 (rama ELSE), m+1:"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V



IF_END18:


iload 5
ldc 1
iadd

istore 5 	 ; m

goto FOR_START16
FOR_END16:

getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "FOR+IF terminado"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "\n--- [9] IF + WHILE ---"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

ldc 0
istore 6 	 ; t

iload 6
ldc 0
if_icmpeq ICMP_TRUE21
    iconst_0
    goto ICMP_END21

ICMP_TRUE21:
    iconst_1

ICMP_END21:

ifeq IF_FALSE20
getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "Dentro del IF (t==0)"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

WHILE_START22:
    iload 6
ldc 3
if_icmplt ICMP_TRUE23
    iconst_0
    goto ICMP_END23

ICMP_TRUE23:
    iconst_1

ICMP_END23:

    ifeq WHILE_END22
    getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "tick t:"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 6
invokevirtual java/io/PrintStream/println(I)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 6
ldc 3
imul

invokevirtual java/io/PrintStream/println(I)V

iload 6
ldc 1
iadd

istore 6 	 ; t


    goto WHILE_START22
WHILE_END22:


goto IF_END20

IF_FALSE20:
getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "ELSE inesperado (no deberia salir)"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 6
invokevirtual java/io/PrintStream/println(I)V



IF_END20:

getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "IF+WHILE terminado"
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V

getstatic java/lang/System/out Ljava/io/PrintStream;
ldc "\n===== END TEST SUITE ====="
invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V



    return
.end method
