-- 10. Si scriva una funzione partialSums che calcola la lista delle somme parziali di una lista di numeri:
--   (a) con una list comprehension, take e sum (costo quadratico);
--   (b) per ricorsione, con un parametro di accumulo;
--   (c) ⋆ definendo la lista risultato in termini di sé stessa, con zipWith.
-- Si confronti il risultato con scanl1 (+) e si scriva la funzione inversa deltas, con zipWith.

partialSums :: Num a => [a] -> [a]
partialSums [] = [0]
partialSums x = [sum (take a x) | a<-[1..(length x)]]

partialSums2 x = aux x 0
  where
    aux :: Num a => [a] -> a -> [a]
    aux [] _ = []
    aux (x:xs) z = (x+z) : aux xs (x+z) 

--done
