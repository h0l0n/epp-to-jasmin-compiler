.class public declaraciones
.super java/lang/Object

.method public <init>()V
    aload_0
    invokespecial java/lang/Object/<init>()V
    return
.end method

.method public static main([Ljava/lang/String;)V
    .limit stack 64
    .limit locals 28

ldc 20
istore 0 	 ; entero

ldc 3.14
fstore 1 	 ; flotante

iconst_1
istore 2 	 ; booleano

ldc "Hola mundo"
astore 3 	 ; cadena

ldc 24
istore 0 	 ; entero

ldc 6.28
fstore 1 	 ; flotante

iconst_0
istore 2 	 ; booleano

ldc "Adios mundo"
astore 3 	 ; cadena

ldc 5
ldc 6
iadd
istore 4 	 ; sumaEntero

ldc 5
ldc 6
isub
istore 5 	 ; restaEntero

ldc 5
ldc 6
imul
istore 6 	 ; multEntero

ldc 5
ldc 6
idiv
istore 7 	 ; divEntero

ldc 5.2
ldc 6.4
fadd
fstore 8 	 ; sumaFlotante

ldc 5.2
ldc 6.4
fsub
fstore 9 	 ; restaFlotante

ldc 5.2
ldc 6.4
fmul
fstore 10 	 ; multFlotante

ldc 5.2
ldc 6.4
fdiv
fstore 11 	 ; divFlotante

ldc 3
ldc 4
iadd
istore 0 	 ; entero

ldc 1.5
ldc 2.5
fadd
fstore 1 	 ; flotante

iload 0
ldc 10
iadd
istore 12 	 ; sumaEnteroVars

iload 0
ldc 2
isub
istore 13 	 ; restaEnteroVars

iload 0
ldc 2
imul
istore 14 	 ; multEnteroVars

iload 0
ldc 2
idiv
istore 15 	 ; divEnteroVars

fload 1
ldc 1.5
fadd
fstore 16 	 ; sumaFlotanteVars

fload 1
ldc 1.5
fsub
fstore 17 	 ; restaFlotanteVars

fload 1
ldc 2.5
fmul
fstore 18 	 ; multFlotanteVars

fload 1
ldc 2.5
fdiv
fstore 19 	 ; divFlotanteVars

iload 4
ldc 1
iadd
istore 4 	 ; sumaEntero

iload 0
iload 12
isub
istore 5 	 ; restaEntero

iload 12
ldc 2
imul
istore 6 	 ; multEntero

iload 12
ldc 2
idiv
istore 7 	 ; divEntero

fload 8
ldc 1.5
fadd
fstore 8 	 ; sumaFlotante

fload 1
fload 16
fsub
fstore 9 	 ; restaFlotante

fload 16
ldc 2.5
fmul
fstore 10 	 ; multFlotante

fload 16
ldc 2.5
fdiv
fstore 11 	 ; divFlotante

ldc 5
ldc 3
iadd
ldc 2
imul
istore 20 	 ; exprParEntero1

ldc 5
ldc 3
ldc 2
iadd
imul
istore 21 	 ; exprParEntero2

ldc 5
ldc 3
iadd
ldc 2
ldc 1
iadd
imul
istore 22 	 ; exprParEntero3

ldc 1.5
ldc 2.5
fadd
ldc 2.5
fdiv
fstore 23 	 ; exprParFlotante1

ldc 5.2
ldc 1.5
ldc 2.5
fadd
fmul
fstore 24 	 ; exprParFlotante2

ldc 5.2
ldc 1.5
fsub
ldc 2.5
ldc 1.5
fadd
fmul
fstore 25 	 ; exprParFlotante3

iload 0
ldc 1
iadd
ldc 2
imul
istore 0 	 ; entero

iload 12
iload 0
iadd
ldc 2
idiv
istore 12 	 ; sumaEnteroVars

fload 1
ldc 1.5
fsub
ldc 2.5
fdiv
fstore 1 	 ; flotante

fload 16
fload 1
fadd
ldc 2.5
fdiv
fstore 16 	 ; sumaFlotanteVars

iload 2
istore 26 	 ; otraBool

iload 26
istore 2 	 ; booleano

aload 3
astore 27 	 ; otraCadena

aload 27
astore 3 	 ; cadena



    return
.end method
