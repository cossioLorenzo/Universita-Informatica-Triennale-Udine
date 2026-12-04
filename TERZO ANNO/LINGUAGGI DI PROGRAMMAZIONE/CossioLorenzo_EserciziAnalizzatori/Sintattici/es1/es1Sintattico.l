%{
#include <stdio.h>
#include <string.h>
#include "y.tab.h"
%}

%%

[ \t\n]+            ;

"let"               {return LET;}
"case"              {return CASE;}

[+\-*=()]           { return *yytext;}

[0-9]+              { strcpy(yylval.str, yytext); return NUMBER;}

[a-zA-Z_][a-zA-Z0-9_]* { strcpy(yylval.str, yytext); return ID;}

.                   { printf("Errore lessicale: '%s'\n", yytext);}

%%
