/*
ESERCIZIO 4
Selezionare, in un file di testo, le stringhe di caratteri che rappresentano un numero in notazione romana. Solo i numeri romani devono essere stampati in uscita, ciascuno seguito dal suo valore decimale tra parentesi (es. XIV (14)) e separati da uno spazio; la restante parte del testo viene eliminata. Si considerino solo parole intere, scritte in lettere maiuscole, che rappresentino numeri compresi tra 1 e 3999 (quindi, ad esempio, le parole “di” e “mi” non vanno riconosciute).
*/
%{
#include <stdio.h>
#include <string.h>

// convertire lettera romana in valore decimale
int romanLetterToDecimal(char c) {
    switch (c) {
        case 'I': return 1;
        case 'V': return 5;
        case 'X': return 10;
        case 'L': return 50;
        case 'C': return 100;
        case 'D': return 500;
        case 'M': return 1000;
        default: return 0;
    }
}

// converte stringa (numero romano) in valore decimale 
/* 
Esempio de 2 possibili casi:
XXV = 10 + 10 + 5
XXIX = 10 + 10 - 1 + 10
*/
int romanStringToDecimal(const char *s){
    int totale = 0;
    int len = strlen(s);

    for (int i = 0; i < len; i++) {
        int v1 = romanLetterToDecimal(s[i]);
        //se non si è nell'ultimo carattere, si verifica se il carattere corrente sia >= o < rispetto al carattere successivo
        if (i + 1 < len) {
            int v2 = romanLetterToDecimal(s[i+1]);
            if (v1 >= v2) {
                totale += v1;
            } else {
                totale += (v2 - v1);
                i++; // Salta il carattere successivo già elaborato 
            }
        } else {
            totale += v1;
        }
    }
    return totale;
}
%}

unita     I|II|III|IV|V|VI|VII|VIII|IX
decine    (X|XX|XXX|XL|L|LX|LXX|LXXX|XC)({unita})?
centinaia (C|CC|CCC|CD|D|DC|DCC|DCCC|CM)({decine}|{unita})?
migliaia  (M|MM|MMM)({centinaia}|{decine}|{unita})?

/* Un numero romano completo è uno tra migliaia, centinaia, decine o unita  */
romano    {migliaia}|{centinaia}|{decine}|{unita}
	
%%

{romano}	{ printf("%s (%d)\n", yytext,romanStringToDecimal(yytext));} 	
[a-zA-Z0-9_]+   ;   /* "XX." viene riconosciuto. "XXa", "XX1", "XXZ", "XX_" non vengono riconosciuti */
.|\n		; 				

%%

void yyerror(const char *str)
{ fprintf(stderr,"errore: %s\n",str);}

int yywrap() { return 1;}     
  
int main() {
    yylex();
    return 0;
}
