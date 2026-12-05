--2. Si scriva una funzione compress che elimina da una lista le ripetizioni consecutive di uno
--   stesso elemento:
--     (a) con ricorsione esplicita;
--     (b) con foldr;
--     (c) con group di Data.List.
--   compress "aaabccdddd" == "abcd"

compress :: Eq a => [a] -> [a]
compress [] = []
compress (x:xs) = x : funAux x xs
   where
     funAux :: Eq a => a -> [a] -> [a]
     funAux _ [] = []
     funAux x (y:ys) | x == y    = funAux x ys
                     | otherwise = y : funAux y ys 

compress2 xs = foldr funAux [] xs
  where
    funAux :: Eq a => a -> [a] -> [a]
    funAux x [] = [x]
    funAux x (y:ys) | x==y = (y:ys)
                    | otherwise = x:y:ys

--done


