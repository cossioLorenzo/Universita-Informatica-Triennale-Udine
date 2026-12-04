%{
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

int yylex(void);
int yyparse(void);

void yyerror(const char *str) { fprintf(stderr, "errore: %s\n", str);}
int yywrap() { return 1;}
int main() { yyparse(); return 0;}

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

// funzione per creare un nodo interno nodo interno 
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
void stampa(nodo *n){
    nodo *c;
    int spazio=0;  /*se spazio è 1 allora va stampato un " ", altrimenti no (serve per let e case per non avere uno spazio in piu nell'albero)*/
    if(n->foglia){              //se è foglia stampo l'etichetta e basta 
    	printf("%s", n->label); 
    	return;
    }
    printf("(");
    if (n->label[0] != '\0'){  // verifica che l'etichetta non sia ""
    	printf("%s", n->label); 
     	spazio = 1;            // a seguito della stampa di n->label va aggiunto uno spazio
    }
    // si procede ricorsivamente
    for(c = n->figlio; c != NULL; c = c->fratello){
        if(spazio) printf(" ");
        stampa(c);
        spazio = 1;
    }
    printf(")");
}

%}
/* yylval può essere una stringa o puntatore a nodo*/
%union{
    char str[64];
    struct nodo *n;
}

%token LET CASE
%token <str> NUMBER
%token <str> ID

//simboli non terminali sono puntatori a nodo
%type <n> expr exprs assegnamenti clausole sequenza

%%

input: /* vuoto */
        | input expr    { stampa($2); printf("\n"); }
        ;

expr:   ID                   { $$ = nuovaFoglia($1);}
        | NUMBER             { $$ = nuovaFoglia($1);}
        | '(' '+' exprs ')'  { $$ = nuovoNodoInterno("+", $3);}
        | '(' '-' exprs ')'  { $$ = nuovoNodoInterno("-", $3);}
        | '(' '*' exprs ')'  { $$ = nuovoNodoInterno("*", $3);}
        | '(' '=' expr expr ')'                   { $$=nuovoNodoInterno("=", concatena($3, $4));}
        | '(' LET '(' assegnamenti ')' exprs ')'  { $$=nuovoNodoInterno("let", concatena(nuovoNodoInterno("", $4), $6));}
        | '(' CASE expr clausole ')'              { $$=nuovoNodoInterno("case", concatena($3, $4));}
        ;

exprs:  /* vuoto */         {$$=NULL;}
        | exprs expr        {$$=concatena($1, $2);}
        ;

assegnamenti: '(' ID expr ')'               { $$ = nuovoNodoInterno($2, $3);}
            | assegnamenti '(' ID expr ')'  { $$ = concatena($1, nuovoNodoInterno($3, $4));}
            ;

clausole: /* vuoto */        {$$ = NULL;}
        | clausole '(' '(' sequenza ')' exprs ')'  { $$ = concatena($1, nuovoNodoInterno("", concatena(nuovoNodoInterno("", $4), $6)));}
        ;

sequenza: NUMBER            { $$=nuovaFoglia($1);}
        | sequenza NUMBER   { $$=concatena($1, nuovaFoglia($2));}
        ;
