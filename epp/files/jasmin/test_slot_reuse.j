.class public test_slot_reuse
.super java/lang/Object

.method public <init>()V
    aload_0
    invokespecial java/lang/Object/<init>()V
    return
.end method

.method public static main([Ljava/lang/String;)V
    .limit stack 64
    .limit locals 5

ldc 100
istore 0 	 ; global1

ldc 200
istore 1 	 ; global2

ldc 1
ldc 1
if_icmpeq ICMP_TRUE1
    iconst_0
    goto ICMP_END1

ICMP_TRUE1:
    iconst_1

ICMP_END1:

ifeq IF_END0
ldc 10
istore 2 	 ; temp1

ldc 20
istore 3 	 ; temp2

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 2
invokevirtual java/io/PrintStream/println(I)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 3
invokevirtual java/io/PrintStream/println(I)V


IF_END0:

ldc 1
ldc 1
if_icmpeq ICMP_TRUE3
    iconst_0
    goto ICMP_END3

ICMP_TRUE3:
    iconst_1

ICMP_END3:

ifeq IF_END2
ldc 30
istore 2 	 ; temp3

ldc 40
istore 3 	 ; temp4

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 2
invokevirtual java/io/PrintStream/println(I)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 3
invokevirtual java/io/PrintStream/println(I)V


IF_END2:

ldc 1
ldc 1
if_icmpeq ICMP_TRUE5
    iconst_0
    goto ICMP_END5

ICMP_TRUE5:
    iconst_1

ICMP_END5:

ifeq IF_END4
ldc 50
istore 2 	 ; temp5

ldc 60
istore 3 	 ; temp6

ldc 70
istore 4 	 ; temp7

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 2
invokevirtual java/io/PrintStream/println(I)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 3
invokevirtual java/io/PrintStream/println(I)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 4
invokevirtual java/io/PrintStream/println(I)V


IF_END4:

; declaracion
ldc 0
istore 2 	 ; i

FOR_START6:
; comparacion
iload 2
ldc 3
if_icmplt ICMP_TRUE7
    iconst_0
    goto ICMP_END7

ICMP_TRUE7:
    iconst_1

ICMP_END7:

ifeq FOR_END6

; bloque
getstatic java/lang/System/out Ljava/io/PrintStream;
iload 2
invokevirtual java/io/PrintStream/println(I)V


iload 2
ldc 1
iadd
istore 2 	 ; i

goto FOR_START6
FOR_END6:

ldc 1
ldc 1
if_icmpeq ICMP_TRUE9
    iconst_0
    goto ICMP_END9

ICMP_TRUE9:
    iconst_1

ICMP_END9:

ifeq IF_END8
ldc 999
istore 2 	 ; final

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 2
invokevirtual java/io/PrintStream/println(I)V


IF_END8:

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 0
invokevirtual java/io/PrintStream/println(I)V

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 1
invokevirtual java/io/PrintStream/println(I)V



    return
.end method
