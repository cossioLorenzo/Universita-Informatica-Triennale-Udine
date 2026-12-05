-- 1. Si scriva una funzione dims che data una matrice ne calcola le dimensioni (righe, colonne)
--    se la matrice è ben formata, e Nothing altrimenti.
--  dims [[1,2,3],[4,5,6]] == Just (2,3)
--  dims [[1,2],[3]] == Nothing

dims :: [[a]] -> Maybe (Int, Int)
dims [] = Just (0, 0)
dims (r:rs) = funAux rs 1 (length r)
  where 
    funAux [] nr nc = Just (nr,nc)
    funAux (row:rows) nr nc | nc == length row = funAux rows (nr+1) nc
                            | otherwise        = Nothing

-- done
 
