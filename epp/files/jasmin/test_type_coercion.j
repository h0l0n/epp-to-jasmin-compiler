.class public test_type_coercion
.super java/lang/Object

.method public <init>()V
    aload_0
    invokespecial java/lang/Object/<init>()V
    return
.end method

.method public static main([Ljava/lang/String;)V
    .limit stack 64
    .limit locals 64

ldc 5
ldc 3
iadd
istore 0 	 ; a

getstatic java/lang/System/out Ljava/io/PrintStream;
iload 0
invokevirtual java/io/PrintStream/println(I)V

ldc 2.5
ldc 1.5
fadd
fstore 1 	 ; b

getstatic java/lang/System/out Ljava/io/PrintStream;
fload 1
invokevirtual java/io/PrintStream/println(F)V

ldc 5
i2f  ; convert int to float
ldc 2.5
fadd
fstore 2 	 ; c

getstatic java/lang/System/out Ljava/io/PrintStream;
fload 2
invokevirtual java/io/PrintStream/println(F)V

ldc 3.5
ldc 2
i2f  ; convert int to float
fadd
fstore 3 	 ; d

getstatic java/lang/System/out Ljava/io/PrintStream;
fload 3
invokevirtual java/io/PrintStream/println(F)V

ldc 10
i2f  ; convert int to float
ldc 2.5
fmul
fstore 4 	 ; e

getstatic java/lang/System/out Ljava/io/PrintStream;
fload 4
invokevirtual java/io/PrintStream/println(F)V

ldc 7.5
ldc 2
i2f  ; convert int to float
fdiv
fstore 5 	 ; f

getstatic java/lang/System/out Ljava/io/PrintStream;
fload 5
invokevirtual java/io/PrintStream/println(F)V



    return
.end method
