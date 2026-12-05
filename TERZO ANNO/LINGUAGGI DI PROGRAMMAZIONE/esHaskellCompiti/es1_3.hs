--a e b >= 0
mcd :: Int -> Int -> Int
mcd a 0 = a
mcd a b = mcd b (mod a b)

mcm :: Int -> Int -> Int
mcm 0 0 = 0
mcm a b = div (a * b) (mcd a b)


mcd2 :: Int -> Int -> Int
mcd2 a b | a < b = mcd2 b a
mcd2 a 0 = a
mcd2 a b = head [x | x <- [b,b-1..1], (mod a x) == 0, (mod b x) == 0]


--done 
