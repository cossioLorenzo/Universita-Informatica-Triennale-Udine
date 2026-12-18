#!/bin/bash

quadrato(){
    local x=$1
    echo $((x*x))
}

somma(){
    local a=$1
    local b=$2
    echo "$((a+b))"
}
#somma $1 $2
checkfile(){
    local x="$1"
    if [ -f "$x" ]; then
        echo "ho file"
    else
        echo "no file"
    fi
}
#checkfile $1
#numeri >= 20
greaterthan20(){
    local x=$1
    local y=$2
    local z=$((x*y))
    local t=20
    if [ $z -ge $t ]; then
        echo "$1 per $2 è un numero maggiore di 20"
    else
        echo "nada"
    fi
}
#greaterthan20 $1 $2

parita(){
    local x=$1
    local y=$((x % 2))
    if [ $y -eq 0 ]; then
        echo "$1 è pari"
    else
        echo "$1 è dispari"
    fi
}

#parita $1

contaFile(){
    ls -l "$1" | wc -l
}
#contaFile "$1"

stampaInput(){
    echo -e "Nome file $0 \n"
    echo -e "Il numero di argomenti è: $# "
    for NOME in $@; do
        echo -e "Argomento: $NOME "
    done
}

Helper(){
    while getopts "h" var; do
        case $var in
            h) echo "help";;
            ?) echo "errore";;
        esac
    done
}
#Helper -h

FileVerbose(){
    verbose=0
    while getopts "f:v" opt; do
        case "$opt" in
            f) file="$OPTARG";;
            v) verbose=1;;
            ?) echo "error";;
        esac
    done
    echo "Nome file: $file"
    if [ $verbose -eq 1 ]; then
        echo "verbose is operative"
    fi
}
#FileVerbose -f Filino -v

PassUser(){
    local username=""
    local password=""
    while getopts "u:p:" opt; do
        case "$opt" in
            u) username=$OPTARG;;
            p) password=$OPTARG;;
            ?) echo "error"
        esac
    done
    if [ -z $username ] || [ -z $password ]; then
        echo "entrambe devono esserci"
        return 1
    fi
    echo "L'utente $username ha una password: $password "
}
#PassUser -p a -u 

Select(){
    echo "Seleziona scelta" 
    select scelta in start go stop; do
        case $scelta in 
            start) echo "iniziato";;
            go) echo "continua";;
            stop) echo "finito"
               break;;
        esac
        echo "Hai scelto $scelta"
    done
}
#Select $1
DatapwdSelect(){
    echo "Seleziona scelta"
    select x in data pwd esci; do
        case "$x" in 
            data) echo "$(date)";;
            pwd) echo "$(pwd)";;
            esci) echo "finito"
                 break;;
            *) echo "error"
        esac
    done
}
DatapwdSelect $1