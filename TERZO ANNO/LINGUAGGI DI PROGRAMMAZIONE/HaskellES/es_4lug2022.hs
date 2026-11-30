justSortedPair :: Ord a => [(a,a)] -> [(a,a)]
justSortedPair [] = []
justSortedPair ((x,y):xs) | x < y = (x,y) : justSortedPair xs
                          | otherwise justSortedPair xs

sortingPairs :: Ord a => [(a,a)] -> [(a,a)]
sortingPairs [] = []
sortingPairs ((x,y):xs) | x <= y = (x,y) : sortingPairs xs
                         | otherwise = (y,x) : sortingPairs xs

sortingList :: Ord a => [(a,a)] -> [(a,a)]
sortingList [] = []
--- ...


justSortedPair2 xs = foldr f xs []
   where f :: Ord a => (a,a) -> [(a,a)] -> [(a,a)]
     f (x,y) acc | x < y = (x,y):acc
                 | otherwise = acc 

sortingPairs2 xs = foldr f xs []
   where 
     f (x,y) acc | x <= y = (x,y):acc
                 | otherwise = (y,x):acc 


