reverseAut :: [a] -> [a]
reverseAut xs = foldl aux [] xs
  where
    aux :: [a] -> a -> [a]
    aux z x = x : z

palindroma :: Eq a => [a] -> Bool
palindroma xs = xs == reverseAut xs

vertPal :: Eq a => [[a]] -> Bool
vertPal [] = True 
vertPal (x:xs) | palindroma x    = vertPal xs
               | otherwise       = False





