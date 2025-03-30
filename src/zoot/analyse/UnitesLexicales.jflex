package zoot.analyse;

import java_cup.runtime.*;
import zoot.exceptions.AnalyseLexicaleException;

%%

%class AnalyseurLexical
%public

%line
%column

%type Symbol
%eofval{
        return symbole(CodesLexicaux.EOF);
%eofval}

%cup

%{
    private StringBuilder chaine = new StringBuilder();

    private Symbol symbole(int type) {
        return new Symbol(type, yyline, yycolumn);
    }

    private Symbol symbole(int type, Object value) {
        return new Symbol(type, yyline, yycolumn, value);
    }
%}

csteE = [0-9]+
finDeLigne = \r|\n|\r\n
espace = {finDeLigne} | [ \t\f]
identifiant = [a-zA-Z_][a-zA-Z0-9_]*

%state CSTCHAINE

%%

/* String literal */

<YYINITIAL> {
  \"                  { yybegin(CSTCHAINE); chaine.setLength(0); }
}

<CSTCHAINE> {
  \"                  { yybegin(YYINITIAL); return symbole(CodesLexicaux.CSTCHAINE, chaine.toString()); }

  [^\r\n\"\\]+        { chaine.append( yytext() ); }
  "\\b"               { chaine.append( '\b' ); }
  "\\t"               { chaine.append( '\t' ); }
  "\\n"               { chaine.append( '\n' ); }
  "\\f"               { chaine.append( '\f' ); }
  "\\r"               { chaine.append( '\r' ); }
  "\\\""              { chaine.append( '\"' ); }
  "\\'"               { chaine.append( '\'' ); }
  "\\\\"              { chaine.append( '\\' ); }

  \\.                 { throw new AnalyseLexicaleException(yyline, yycolumn, "Illegal escape sequence \""+yytext()+"\""); }
  {finDeLigne}        { throw new AnalyseLexicaleException(yyline, yycolumn, "Unterminated string at end of line"); }
}

"//".*                { /* DO NOTHING */ }

/* Keywords */

"debut"               { return symbole(CodesLexicaux.DEBUT); }
"fin"                 { return symbole(CodesLexicaux.FIN); }
"ecrire"              { return symbole(CodesLexicaux.ECRIRE); }
"variables"           { return symbole(CodesLexicaux.VARIABLES); }
"entier"              { return symbole(CodesLexicaux.ENTIER); }
"booleen"             { return symbole(CodesLexicaux.BOOLEEN); }
"vrai"                { return symbole(CodesLexicaux.VRAI); }
"faux"                { return symbole(CodesLexicaux.FAUX); }
"retourne"            { return symbole(CodesLexicaux.RETOURNE); }
"fonctions"           { return symbole(CodesLexicaux.FONCTIONS); }

/* Special symbols */

";"                   { return symbole(CodesLexicaux.POINTVIRGULE); }
"="                   { return symbole(CodesLexicaux.ASSIGN); }
"+"                   { return symbole(CodesLexicaux.PLUS); }
"-"                   { return symbole(CodesLexicaux.MINUS); }
"*"                   { return symbole(CodesLexicaux.MULTIPLY); }
"/"                   { return symbole(CodesLexicaux.DIVIDE); }
"%"                   { return symbole(CodesLexicaux.MODULO); }
"<"                   { return symbole(CodesLexicaux.LESS); }
"<="                  { return symbole(CodesLexicaux.LESSEQUAL); }
">"                   { return symbole(CodesLexicaux.MORE); }
">="                  { return symbole(CodesLexicaux.MOREEQUAL); }
"=="                  { return symbole(CodesLexicaux.EQUAL); }
"!="                  { return symbole(CodesLexicaux.DIFFERENT); }
"et"                  { return symbole(CodesLexicaux.AND); }
"non"                 { return symbole(CodesLexicaux.NOT); }
"ou"                  { return symbole(CodesLexicaux.OR); }
"("                   { return symbole(CodesLexicaux.PARENTHESEOUVRANTE); }
")"                   { return symbole(CodesLexicaux.PARENTHESEFERMANTE); }
","                   { return symbole(CodesLexicaux.VIRGULE); }

/* Conditions */

"si"                  { return symbole(CodesLexicaux.IF); }
"alors"               { return symbole(CodesLexicaux.THEN); }
"sinon"               { return symbole(CodesLexicaux.ELSE); }
"finsi"               { return symbole(CodesLexicaux.ENDIF); }
"repeter"             { return symbole(CodesLexicaux.REPEAT); }
"jusqua"              { return symbole(CodesLexicaux.TO); }
"finrepeter"          { return symbole(CodesLexicaux.ENDREPEAT); }

/* Other tokens */

{csteE}               { return symbole(CodesLexicaux.CSTENTIERE, yytext()); }
{espace}              { }
{identifiant}         { return symbole(CodesLexicaux.IDENTIFIANT, yytext()); }

.                     { throw new AnalyseLexicaleException(yyline, yycolumn, yytext()); }

