-- 14. Un elemento di una lista è un record se è strettamente maggiore di tutti gli elementi che lo
--     precedono. Si scriva una funzione records che calcola la lista dei record, in tempo lineare:
--       (a) per ricorsione, con il massimo corrente come parametro;
--       (b) con zip e scanl1 max, confrontando ogni elemento con il massimo dei precedenti;
--       (c) ⋆ con foldr, facendogli calcolare una funzione.
--
--       records [3,1,4,1,5,9,2,6] == [3,4,5,9]

records :: Ord a => [a] -> [a]
records [] = []
records (x:xs) = x: funAux xs x
  where
    funAux :: Ord a => [a] -> a -> [a]
    funAux [] _     = []
    funAux (y:ys) x | y > x     = y : funAux ys y
                    | otherwise = funAux ys x

-- versione con foldl
records2 xs = reverse (foldl funAux [] xs)
  where
    funAux :: Ord a => [a] -> a -> [a]
    funAux [] x = [x]
    funAux (z:zs) x | x > z     = x : z : zs
                    | otherwise = z : zs

--foldr costruisce una funzione Ord->[Ord] (prenderà in input il massimo valore trovato, a partire dalla testa della lista)
records3 [] = []
records3 (x:xs) = x : (foldr funAux (\m -> []) xs) x
  where
    funAux y g m
      | y > m     = y : g y  
      | otherwise = g m
-- m è il max degli elementi incontrati a sx di y ( valore corrente)
-- 
-- [3,1,4] -> 3 : (foldr funAux (\m->[]) [1, 4]) 3
--  g0 m = []           caso Base
--
--  g1 m = 4 : (g0 4)   se 4 > m
--       = g0 m         else
--
--  g2 m = 1 : (g1 1)   se 1 > m
--       = g1 m         else
--
--  3 : g2 3 -> 3 : g1 3 -> 3 : 4 g0 4 -> 3 : 4 : [] -> [3,4]

--  done
