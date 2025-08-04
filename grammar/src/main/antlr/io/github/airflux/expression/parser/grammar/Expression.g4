grammar Expression;
rootExpression
    : expression EOF
    ;

expression
    : literal                                                    #LiteralExpression
    | identifier                                                 #IdentifierExpression
    | expression '.' identifier                                  #PropertyExpression
    | expression '[' expression ']'                              #IndexExpression
    | expression '(' (expression (',' expression)*)? ')'         #MethodExpression
    | '(' expression ')'                                         #ParenExpression
    | expression operator expression                             #BinaryExpression
    | '!' expression                                             #NotExpression
    | '-' expression                                             #NegExpression
    | expression '?' expression ':' expression                   #TernaryExpression
    ;

operator
    : '*' | '/' | '%'                                          // Arithmetic
    | '+' | '-'
    | '<=' | '>=' | '<' | '>'                                  // Comparison
    | '==' | '!='
    | '&&' | '||'                                              // Logical
    ;

literal
    : INTEGER                                                  // Numeric literals
    | FLOAT
    | STRING                                                   // String literals
    | BOOLEAN                                                  // Logical literals
    ;

identifier
    : IDENTIFIER
    ;

INTEGER: [0-9]+ ;
FLOAT: [0-9]+ '.' [0-9]* | '.' [0-9]+ ;
BOOLEAN: 'true' | 'false' ;
STRING: '\'' ( ~'\'' | '\'\'' )* '\'' ;
IDENTIFIER: [a-zA-Z_] [a-zA-Z0-9_]* ;

WS: [ \t\r\n]+ -> skip ;
