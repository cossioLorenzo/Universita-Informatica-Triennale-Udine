-- 5. Una matrice è stocastica se i suoi elementi sono non negativi e la somma di ogni riga è 1.
--    Si scriva il predicato isStochastic.
--      isStochastic [[0.5,0.5],[0.25,0.75]] == True
--      isStochastic [[0.5,0.25],[1,0]] == False

isStochastic :: (Ord a, Num a) => [[a]] -> Bool
isStochastic [] = True
isStochastic (row:rows) = notNegative row && sum row == 1 && isStochastic rows
  where
    notNegative [] = True
    notNegative (x:xs) = x >= 0 && notNegative xs

-- done
