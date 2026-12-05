/*
ESERCIZIO 7:
Riconoscere, in un file di testo, le sequenze di caratteri che rappresentano un numero in uno dei seguenti formati:

    numero intero: stringa di cifre decimali, eventualmente preceduta dal segno (+/-)
    numero frazionario: coppia di stringhe di cifre separate da un punto, eventualmente preceduta dal segno; una delle due stringhe, ma non entrambe, può essere vuota.
    floating point: numero intero o frazionario, seguito da “e”, oppure “E”, seguito da un numero intero.

Per ciascuna sequenza riconosciuta, stampare in uscita: la sequenza stessa, il tipo di numero rappresentato, il numero di cifre usate nella rappresentazione.
*/

%{
#include<stdio.h>
// conta il numero di cifre [0-9] all'interno di una stringa
int numeroCifre(const char* stringa){
   int val = 0;
   for(int i=0; stringa[i] !='\0'; i++){
      if(stringa[i] >= '0' && stringa[i]<='9') val++;
   }
   return val;
}
%}

/* MACRO*/

segno  [+-]?

cifre  [0-9]+

intero {segno}{cifre}

frazionario {segno}({cifre}\.{cifre}|\.{cifre}|{cifre}\.)

/* dopo la eE ci va esclusivamente un intero, non si accetta numeri frazionari: 12e1.2 -> 12e1 ed .2*/
floating_point    ({intero}|{frazionario})[eE]{intero}

%%

{floating_point} {printf("Trovato %s\nTipo: floating point\nNumCifre: %d\n\n", yytext, numeroCifre(yytext));}

{frazionario} {printf("Trovato %s\nTipo: frazionario\nNumCifre: %d\n\n", yytext, numeroCifre(yytext));}

{intero} {printf("Trovato %s\nTipo: intero\nNumCifre: %d\n\n", yytext, numeroCifre(yytext));}

.|\n ;

%%

void yyerror(const char *str)
{fprintf(stderr,"errore: %s\n",str);}

int yywrap() { return 1; }

int main() {
    yylex();
    return 0;
}

