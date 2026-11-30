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

