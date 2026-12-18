COMPILATORE = gcc
listato.txt:
	ls -alrt ${HOME} > listato.txt
conteggio.txt: listato.txt
	wc -l listato.txt > conteggio.txt
mostra: conteggio.txt
	echo -e "\n\nNumero di righe:\n"
	@more conteggio.txt
clean:
	rm -f listato.txt conteggio.txt
miaradice: miaradice.o stampa.o sqrt.o
	$(COMPILATORE) -Wall miaradice.o stampa.o sqrt.o -o miaradice
sqrt.o: sqrt.c
	$(COMPILATORE) -Wall -c sqrt.c
stampa.o: stampa.c
	$(COMPILATORE) -Wall -c stampa.c
miaradice.o: miaradice.c
	$(COMPILATORE) -Wall -c miaradice.c
clean1:
	/bin/rm -f *.o
	/bin/rm -f *~
	/bin/rm -f miaradice
ChiSonoIo.o: ChiSonoIo.c
	$(COMPILATORE) -Wall -c ChiSonoIo.c
ChiSonoIo: ChiSonoIo.o
	$(COMPILATORE) -Wall ChiSonoIo.o -o ChiSonoIo