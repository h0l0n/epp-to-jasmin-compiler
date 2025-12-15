.class public test_shadowing
.super java/lang/Object

.method public <init>()V
    aload_0
    invokespecial java/lang/Object/<init>()V
    return
.end method

.method public static main([Ljava/lang/String;)V
    .limit stack 64
    .limit locals 64

ldc 10
istore 0 	 ; x

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 0
invokevirtual java/io/PrintStream/println(I)V

ldc 1
ldc 1
if_icmpeq ICMP_TRUE1
    iconst_0
    goto ICMP_END1

ICMP_TRUE1:
    iconst_1

ICMP_END1:

ifeq IF_END0
ldc 999
istore 1 	 ; x

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 1
invokevirtual java/io/PrintStream/println(I)V


IF_END0:

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 0
invokevirtual java/io/PrintStream/println(I)V



    return
.end method
