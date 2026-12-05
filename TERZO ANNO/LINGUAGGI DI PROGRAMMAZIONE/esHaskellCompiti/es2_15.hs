-- 15. Si scriva una funzione deviations che data una lista di numeri costruisce la lista degli
--     scarti dalla media:
--       (a) in modo diretto, con sum, length e map (tre visite);
--       (b) ⋆ senza visitare gli elementi della lista più di una volta (si sfrutti la laziness).
--
--     deviations [5,4,2,9] == [0,-1,-3,4]

deviations :: Fractional a => [a] -> [a]
deviations [] = []
deviations xs = map (\x -> x - ((sum xs)/fromIntegral (length xs))) xs

deviations2 :: Fractional a => [a] -> [a]
deviations2 [] = []
deviations2 xs = result
  where 
    (_, result) = funAus 0 0 xs

    funAus :: Fractional b => b -> b -> [b] -> (b, [b])
    funAus len total []     = (total / len, [])
    funAus len total (x:xs) = (m, (x - m) : ys)
      where
        (m, ys) = funAus (len + 1) (total + x) xs

--done

