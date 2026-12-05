-- 4. Si scriva una funzione diagonal che calcola la lista degli elementi sulla diagonale principale
--    di una matrice quadrata, prima con una list comprehension e l’operatore (!!) e poi senza
--    indicizzazione. Tramite essa si definisca la traccia trace.
--
--    diagonal [[1,2],[3,4]] == [1,4]
--    trace [[1,2],[3,4]] == 5
--    
--    (xs !! i) !! j  ---> estrae elemento in posizione (i,j) della matrice xs

diagonal :: Num a => [[a]] -> [a]
diagonal xs = [(xs !! i) !! i | i<-[0..length xs -1]]

diagonal2 []     = []
diagonal2 (x:xs) = head x : diagonal2 (map tail xs)  
-- ad ogni riga successiva tolgo il primo elemento

trace :: Num a => [[a]] -> a
trace xs = sum (diagonal xs)

-- done
    
