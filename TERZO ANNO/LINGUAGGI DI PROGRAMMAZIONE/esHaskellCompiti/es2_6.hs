--6. Si scriva una funzione rle (run-length encoding) che comprime una lista sostituendo ogni
--   sequenza di elementi consecutivi uguali con la coppia (elemento, numero di ripetizioni):
--    (a) con ricorsione esplicita, usando span;
--    (b) con foldr;
--    (c) componendo group di Data.List con map.
--   Si scriva la funzione inversa unrle con concatMap oppure con una list comprehension.
--
--   rle "aaabccdddd" == [('a',3),('b',1),('c',2),('d',4)]
--   unrle [('a',3),('b',1),('c',2)] == "aaabcc"
import Data.List (group)
-- group: raggruppa gli elementi uguali adiacenti in sottoliste, group "aaab" -> ["aaa", "b"]

rle :: Eq a => [a] -> [(a,Int)]
rle [] = []
rle (x:xs) = funAux xs x 1
  where
    funAux :: Eq a => [a] -> a -> Int -> [(a,Int)]
    funAux [] x z     = [(x,z)]
    funAux (y:ys) x z | x == y    = funAux ys x (z + 1)
                      | otherwise = (x,z) : funAux ys y 1

rle2 xs = foldr funAux [] xs 
  where
    funAux :: Eq a => a -> [(a,Int)] -> [(a,Int)]
    funAux x [] = [(x,1)]
    funAux x ((y,n):ys) | y == x    = ((y,n+1):ys)
                        | otherwise = (x,1):(y,n):ys

--per ogni gruppo di elementi uguali restituisco (elemento, lunghezzaGruppo)
rle3 xs = map (\g -> (head g, length g)) (group xs) 

unrle :: Eq a => [(a,Int)] -> [a]
unrle xs = [fst x | x <- xs, y <- [1..snd x]] 
    
--done
