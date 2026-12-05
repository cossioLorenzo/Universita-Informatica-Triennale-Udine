--2. Si scrivano le funzioni scale, che moltiplica una matrice per uno scalare, e addMat, che
--   somma due matrici delle stesse dimensioni, sia con map e zipWith sia con list comprehension.
--   
--     scale 2 [[1,2],[3,4]] == [[2,4],[6,8]]
--     addMat [[1,2],[3,4]] [[10,20],[30,40]] == [[11,22],[33,44]]

scale :: Num a => a -> [[a]] -> [[a]]
scale n xs = [[n*b | b<-a] | a<-xs]

-- il primo map considera come un elemento ogni riga, il secondo map invece ogni elemento di ogni riga
scale2 n xs = map (map (* n)) xs  

--ricorsione esplicita
addMat :: Num a => [[a]] -> [[a]] -> [[a]]
addMat [] [] = []
addMat (x:xs) (y:ys) = addRow x y : addMat xs ys
  where
    addRow :: Num a => [a] -> [a] -> [a]
    addRow [] [] = []
    addRow (a:as) (b:bs) = (a+b) : addRow as bs

-- map (?) 
-- done
