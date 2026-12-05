//no system print line
//#no persistenza ->database e altre robe interfacce etc
//no getter no resetter, sono scontati
//polimorfismo contratti liskov principio di singola responsabilità...
//si procede top down (?)
//no cazzate procedurali
//vuole vedere contratti mission   
//fare subito il main
//no classi senza metodi con un po di logica
//

/*classe Bibloteca come facciata: 
-ricerca()
-effettuaPrestito()
-estraiPrestiti()

ricerca():  --> Catalogo Libri
-per codice, utente
-per query, utente

classe query (con i campi per cercare i libri) --> IDEA: usiamo un builder

Catalogo Libri:  -->sui codici
-calcola dimensione del catalogo <-- forse inutile
-CRUD dei libri (create, read, update, delete) -->

contiene i libri di proprieta
ATTENZIONE COME GESTISCO DUE LIBRI FISICI UGUALI?
post trovva tutti e i soli i libri che corrispondono alla query e a eventuali prestiti di ciascun libro 
ricerca(query,elencoPrestiti) -->stream<libro>

sui codici:
-codice tipo ISBN
-id univoco dal libro trovo il codice e dal codice trovo il libro


come mettiamo verificaStato del lirbo?
-inPrestito, libero,


In prestito chi lo memorizza? ---> ElencoPrestiti  -->cazzata cancellata poi da brajnik (elenco prestitit rimane)

ElencoPrestiti:
-conosce i libri in prestito(e relativi utenti)
-solo i prestiti correnti

StoricoPrestiti:
-elenco di prestiti completati

Prestito:  -->mutabile perchè cho robe che cambiano anche se brajnik non molto contento NOTA libro e utente e data inizio non possono cambiare
-ha data inizio e data fine, data prevista di fine, stato(perso, in ritardo, terminato), libro, utente



si inizia con il main:

Main:
Bibloteca bin = new Bibloteca();
//popola la bibloteca con libri utenti ecc
try{
Query qry = new Query.QueryBuilder().withTitle("la bibbia")
.withDisponibilita(True).build(); <--si puo mettere sta roba dentro un try catch  si puo mettere eccezione?Boh

}catch(EmptyQueryException e){
 //print //gestione eccezione
}
Utente u1 = new Utente("Gigi", "verdi", ...)
Stream<Libro> = ricerca(qry, utente); -->faccio vedere al brajnik che uso gli stream e sono nel posto giusto
*/
//List of lista dei libri//il contratto dira i lirbi disponibili o posseduti, lista disponibili, disponibili si o no, 
//al posto della lista si puo usare stream o iterator
//factory per i libri e query

//CLASSE BIBLIOTECA-->ha una stuttura dati elencoPrestiti e catalogoLibri
//PRE: q e non null deve avere almeno un parametro  
//POST: restituisce stream vuoto se non ci sono libri che corrispondono-->soddisfano parametri della query
//altrimenti trova libri che hanno quel titolo, autore,... se qualche campo è vuoto non viene considerato
//se viene indicato se il libro cercato è libero/in prestito trova solo i libri con quello stato
//Stream<Libri> ricerca(Query q, Utente u){}--->alla fine si toglie la u 

//sia ricerca sia effettuarePrestiti possiamo passare filtro a riccerca/effettuarePrestito

//builder stream suddividere qualcosa <---> implementazione vera e propria

///siamo al borderline della sufficienza
  