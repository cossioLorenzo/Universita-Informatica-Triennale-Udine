isPrime :: Int -> Bool
isPrime 1 = False
isPrime n = filterPrime n [2..]
  where
    filterPrime n (d:ds) | d*d > n      = True
                         | mod n d == 0 = False
                         | otherwise    = filterPrime n ds

--list comprehension
primes :: [Int]
primes = [p | p <- [2..], isPrime p]

--crivello eratostane
primes2 :: [Int]
primes2 = filterPrime [2..]
  where
    filterPrime (p:xs) = p : filterPrime [x | x <- xs, (mod x p) /= 0]

--done
