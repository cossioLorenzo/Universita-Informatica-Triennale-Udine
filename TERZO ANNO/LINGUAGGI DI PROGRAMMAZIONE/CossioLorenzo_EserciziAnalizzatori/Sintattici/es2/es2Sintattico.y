%{
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

int yylex(void);
int yyparse(void);

void yyerror(const char *str)
{fprintf(stderr, "errore: %s\n", str);}
int yywrap(){ return 1;}
int main(){ 
   yyparse(); 
   return 0; 
}

/*struttura dati dell'albero sintattico*/

typedef struct nodo {
    char label[64];         // etichetta (al più 64 caratteri), ad esempio "case", "+", "10"...
    int foglia;             // 1 per terminale, 0 per non terminale
    struct nodo *figlio;    // puntatore al primo figlio
    struct nodo *fratello;  // puntatore al fratello a destra
} nodo;

// funzione per creare un nodo foglia (allocato dinamicamente nella heap)
nodo *nuovaFoglia(const char *label){
    nodo *n = (nodo *) malloc(sizeof(nodo));
    strcpy(n->label, label);
    n->foglia = 1;
    n->figlio = NULL;   //un nodo non ha figli
    n->fratello = NULL; // tantomeno fratelli
    return n;
}

// funzione per creare un nodo interno 
nodo *nuovoNodoInterno(const char *label, nodo *figli){   
    nodo *n = nuovaFoglia(label);
    n->foglia = 0;        
    n->figlio = figli;
    return n;
} 

// attacca in fondo alla lista a il nodo (o la lista di nodi) b  
nodo *concatena(nodo *a, nodo *b){ 
    nodo *p; 
    if(a == NULL) return b;
    for(p=a; p->fratello != NULL; p=p->fratello); // scorro la lista a fino in fondo
    p->fratello = b;
    return a;
}

// stampa l'albero in forma testuale
// se un nodo è foglia (terminale) lo stampo, altrimenti procedo ricorsivamente 
void stampa(nodo *n){
    nodo *c;
    if (n->foglia){ 
        printf("%s", n->label); 
        return;
    }
    printf("(%s", n->label);
    for (c = n->figlio; c != NULL; c = c->fratello) {
        printf(" ");
        stampa(c);
    }
    printf(")");
}

%}

%union {
    char str[64];
    struct nodo *n;
}

%token IF ELSE WHILE EQ PLUSEQ
%token <str> NUMBER
%token <str> ID

%type <n> expr comando comandi comandoCompleto comandoIncompleto

/* priorità degli operatori: le righe più in basso legano di più */
%left EQ 
%left '<' '>'
%left '+' '-'
%left '*' '/'

%%

input:  /* vuoto */
        | input comando        { stampa($2); printf("\n");}
        ;

/* esattamente 1 comando*/
comando: comandoCompleto        { $$ = $1; }
        | comandoIncompleto     { $$ = $1; }
        ;

comandoCompleto: ID '=' expr ';'                                { $$ = nuovoNodoInterno("=", concatena(nuovaFoglia($1), $3));}
        | ID PLUSEQ expr ';'                                    { $$ = nuovoNodoInterno("+=", concatena(nuovaFoglia($1), $3));}
        | IF '(' expr ')' comandoCompleto ELSE comandoCompleto  { $$ = nuovoNodoInterno("if", concatena($3, concatena($5, $7)));}
        | WHILE '(' expr ')' comandoCompleto                    { $$ = nuovoNodoInterno("while", concatena($3, $5));}
        | '{' comandi '}'                                       { $$ = nuovoNodoInterno("block", $2);}
        ;

comandoIncompleto: IF '(' expr ')' comando                        { $$ = nuovoNodoInterno("if", concatena($3, $5));}
        | IF '(' expr ')' comandoCompleto ELSE comandoIncompleto  { $$ = nuovoNodoInterno("if", concatena($3, concatena($5, $7)));}
        | WHILE '(' expr ')' comandoIncompleto                    { $$ = nuovoNodoInterno("while", concatena($3, $5));}
        ;        

/* >= 0 comandi */
comandi:  /* vuoto */         { $$ = NULL;}
        | comandi comando        { $$ = concatena($1, $2);}
        ;

expr:   ID           { $$ = nuovaFoglia($1);}
        | NUMBER     { $$ = nuovaFoglia($1);}
        | expr '+' expr     { $$ = nuovoNodoInterno("+", concatena($1, $3));}
        | expr '-' expr     { $$ = nuovoNodoInterno("-", concatena($1, $3));}
        | expr '*' expr     { $$ = nuovoNodoInterno("*", concatena($1, $3));}
        | expr '/' expr     { $$ = nuovoNodoInterno("/", concatena($1, $3));}
        | expr '<' expr     { $$ = nuovoNodoInterno("<", concatena($1, $3));}
        | expr '>' expr     { $$ = nuovoNodoInterno(">", concatena($1, $3));}
        | expr EQ expr      { $$ = nuovoNodoInterno("==", concatena($1, $3));}
        | '(' expr ')'      { $$ = $2;}
        ;

