raggruppa :: Eq a => [a] -> [[a]]
raggruppa = foldr inserisci []
    where
        inserisci :: Eq a => a -> [[a]] -> [[a]]
        inserisci x [] = [[x]]
        inserisci x ((y:ys):gruppi)
         | x == y    = (x:y:ys) : gruppi
         | otherwise = [x] : (y:ys) : gruppi

comprimi :: Eq a => [a] -> [(Int, a)]
comprimi xs = map trasforma (raggruppa xs)
  where 
    trasforma :: [a] -> (Int,a)
    trasforma (y:ys) = (1 + length ys, y)

--comprimi :: Eq a => [a] -> [(Int, a)]
--comprimi xs = codifica (raggruppa xs)
  --where
    --codifica [] = []
    --codifica ((y:ys):gruppi) = (1 + length ys, y) : codifica gruppi

espandi :: Eq a => [(Int,a)] -> [a]
espandi xs = [x | (n,x) <- xs, _ <- [1..n]]
---
---